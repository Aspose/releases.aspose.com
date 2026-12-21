package com.aspose.containerize.hugo.converter;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URI;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.function.Supplier;
import java.util.regex.Pattern;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.eclipse.jgit.api.Git;
import org.eclipse.jgit.api.PushCommand;
import org.eclipse.jgit.api.errors.GitAPIException;
import org.eclipse.jgit.transport.CredentialsProvider;
import org.eclipse.jgit.transport.PushResult;
import org.eclipse.jgit.transport.RemoteRefUpdate;
import org.eclipse.jgit.transport.UsernamePasswordCredentialsProvider;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import freemarker.template.Version;
import software.amazon.awssdk.auth.credentials.AnonymousCredentialsProvider;
import software.amazon.awssdk.core.exception.SdkServiceException;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.regions.providers.DefaultAwsRegionProviderChain;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.S3Configuration;
import software.amazon.awssdk.services.s3.model.HeadObjectRequest;
import software.amazon.awssdk.services.s3.model.ListObjectsRequest;
import software.amazon.awssdk.services.s3.model.ListObjectsResponse;
import software.amazon.awssdk.services.s3.model.S3Object;

public class S3Package2HugoPost {

    // --- This site's own values -------------------------------------------------------------

    static final String AWS_LIVE_BUCKET = "data.repository.aspose.com";
    static final String AWS_QA_BUCKET = "data-qa.repository.aspose.com";
    static final String REMOTE_URL = "https://github.com/Aspose/releases.aspose.com.git";

    // --- The same on every site -------------------------------------------------------------

    static final int SAVE_ATTEMPTS = 3;
    static final long WAIT_BETWEEN_ATTEMPTS_MILLIS = 10000;

    private static final Pattern NAME = Pattern.compile("[A-Za-z0-9._-]{1,80}");
    private static final DateTimeFormatter PAGE_DATE = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss").withZone(ZoneOffset.UTC);


    /** Ends the run red with one clear line instead of a stack trace. */
    static class RedStop extends RuntimeException {
        private static final long serialVersionUID = 1L;

        RedStop(String line) {
            super(line);
        }
    }

    /** The checked inputs of one run. */
    static class Inputs {
        String ventureName;
        String productId;
        String productVersion;
        String repoBranch;
        String storage;
        boolean dryRun;
        String bucket;
        String cephAddress;
    }

    /** The two files made for one version, still outside the site's repository. */
    static class PageFiles {
        String productId;
        String id;
        Path dataFile;
        Path pageFile;
    }

    enum SaveResult { NO_CHANGE, DRY_RUN, SAVED, PUSH_REFUSED }


    public static void main(String[] args) throws IOException, TemplateException, GitAPIException {

        try {
            makePage(args, System.getenv());
        } catch (RedStop stop) {
            System.out.println(stop.getMessage());
            // The same line as an annotation, so it shows on the run's own page without opening the log.
            System.out.println("::error::" + stop.getMessage());
            System.exit(1);
        }

        System.exit(0);
    }


    static void makePage(String[] args, Map<String, String> env) throws IOException, TemplateException, GitAPIException {

        Inputs in = readInputs(args, env.get("IN_STORAGE"), env.get("IN_DRY_RUN"));

        // Printed before anything is read, so every log, a refused or empty one included, says where the run looked.
        System.out.println(chooseStorage(in, env));

        String productName = "aspose-" + in.productId;

        // Side packages (for example aspose-css-harfbuzz) sit in the same bucket and start a run too, but have
        // no page of their own. That is normal, so the run says so and ends green.
        if (!pageTemplateExists(in.ventureName, productName)) {
            reportNoPage("NO PAGE: no page template " + pageTemplateName(productName), env.get("GITHUB_STEP_SUMMARY"));
            return;
        }

        pushWithRetry(in, storageClient(in), REMOTE_URL,
                new UsernamePasswordCredentialsProvider("aspose-repo", System.getenv("ASPOSE_REPO_CI")), S3Package2HugoPost::waitBeforeNextAttempt);
    }


    // --- Inputs -----------------------------------------------------------------------------

    /**
     * Checks everything the run was started with, before anything is read or written. Nothing is guessed: an
     * unknown branch or a missing value stops the run.
     */
    static Inputs readInputs(String[] args, String storageReceived, String dryRunReceived) {

        if (args.length != 4) {
            throw new RedStop("REFUSED: four values expected (venture, product, version, branch), " + args.length + " received");
        }

        System.out.println("INPUTS: venture=" + printable(args[0]) + " product=" + printable(args[1]) + " version=" + printable(args[2])
                + " branch=" + printable(args[3]) + " storage=" + printable(storageReceived) + " dryRun=" + printable(dryRunReceived));

        String[] names = {"venture", "product", "version", "branch"};
        for (int i = 0; i < names.length; i++) {
            if (!checkName(args[i])) {
                throw new RedStop("REFUSED: the " + names[i] + " must be 1 to 80 letters, digits, dots, underscores or hyphens");
            }
        }

        Inputs in = new Inputs();
        in.ventureName = args[0];
        in.productId = args[1];
        in.productVersion = args[2];
        in.repoBranch = args[3];

        if (!Arrays.asList("main", "stage", "test").contains(in.repoBranch)) {
            throw new RedStop("REFUSED: the branch must be exactly main, stage or test");
        }

        // A workflow that does not know these two choices sends neither, which means AWS and a real run. A wrong
        // word is refused, because guessing here could write a page nobody asked for.
        in.storage = isAbsent(storageReceived) ? "aws" : storageReceived;
        if (!Arrays.asList("aws", "ceph").contains(in.storage)) {
            throw new RedStop("REFUSED: the storage must be exactly aws or ceph");
        }

        String dryRun = isAbsent(dryRunReceived) ? "false" : dryRunReceived;
        if (!Arrays.asList("true", "false").contains(dryRun)) {
            throw new RedStop("REFUSED: dryRun must be exactly true or false");
        }
        in.dryRun = dryRun.equals("true");

        return in;
    }

    static boolean checkName(String value) {
        return NAME.matcher(value).matches();
    }

    private static boolean isAbsent(String value) {
        return value == null || value.isEmpty();
    }

    /** The value as received, for the log only; a line break in it must not start a log line of its own. */
    private static String printable(String value) {
        return value == null ? "(not sent)" : value.replaceAll("\\p{Cntrl}", "?");
    }


    // --- Storage ----------------------------------------------------------------------------

    /**
     * Sets where this run reads the files and gives the line that says so in the log. The branch main shows the
     * live files; every other branch shows the QA files. The Ceph address and bucket come from the repository's
     * settings, and the log names the settings, never their values.
     */
    static String chooseStorage(Inputs in, Map<String, String> env) {

        boolean live = in.repoBranch.equals("main");

        if (in.storage.equals("aws")) {
            in.bucket = live ? AWS_LIVE_BUCKET : AWS_QA_BUCKET;
            // The region comes from the same place the client itself takes it from.
            return "STORAGE: aws " + new DefaultAwsRegionProviderChain().getRegion().id() + " " + in.bucket;
        }

        String addressSetting = live ? "JAVA_CEPH_LIVE_ADDRESS" : "JAVA_CEPH_QA_ADDRESS";
        String bucketSetting = live ? "JAVA_CEPH_LIVE_BUCKET" : "JAVA_CEPH_QA_BUCKET";
        in.cephAddress = setting(env, addressSetting);
        in.bucket = setting(env, bucketSetting);
        return "STORAGE: ceph " + (live ? "live" : "QA") + " (" + addressSetting + ", " + bucketSetting + ")";
    }

    /**
     * One value from the repository's settings. The address is a plain host name, without "https://": GitHub
     * hides only the exact text of a setting, and an error message can show the host name alone.
     */
    private static String setting(Map<String, String> env, String name) {
        String value = env.get(name);
        if (isAbsent(value)) {
            throw new RedStop("REFUSED: the setting " + name + " is missing");
        }
        if (!checkName(value)) {
            throw new RedStop("REFUSED: the setting " + name + " must be a plain name, without https://, spaces or line breaks");
        }
        return value;
    }

    static S3Client storageClient(Inputs in) {

        if (in.storage.equals("aws")) {
            return S3Client.builder().build();
        }

        // No key is sent. Ceph takes the bucket name in the path, not in the host name.
        return S3Client.builder()
                .endpointOverride(URI.create("https://" + in.cephAddress))
                .region(Region.US_EAST_1)
                .credentialsProvider(AnonymousCredentialsProvider.create())
                .serviceConfiguration(S3Configuration.builder().pathStyleAccessEnabled(true).build())
                .build();
    }

    /**
     * Asks the storage. When Ceph cannot be read, the run stops with a line of its own and nothing of the
     * library's text: that text can show the server's numeric address, which is not a setting, so GitHub
     * does not hide it. The line gives the answer's number, or the kind of error when there was no answer.
     */
    static <T> T askStorage(Inputs in, Supplier<T> question) {
        try {
            return question.get();
        } catch (RuntimeException e) {
            if (!in.storage.equals("ceph")) {
                throw e;
            }
            Throwable cause = e;
            while (cause.getCause() != null) {
                cause = cause.getCause();
            }
            String kind = e instanceof SdkServiceException ? "answer " + ((SdkServiceException) e).statusCode() : cause.getClass().getSimpleName();
            throw new RedStop("CEPH NOT READ: " + (in.repoBranch.equals("main") ? "live" : "QA") + ", " + kind + "; release page not made");
        }
    }

    /**
     * The date shown on the page: the true date kept in the "mtime" field (seconds since 1970, sometimes with
     * a fraction) when there is one, otherwise the file's own date. A field that is there but is not a number
     * stops the run: falling back could put a wrong date on the page.
     */
    static String pickReleaseDate(Instant ownDate, String trueDateSeconds) {
        Instant date = ownDate;
        if (trueDateSeconds != null) {
            date = Instant.ofEpochSecond(new BigDecimal(trueDateSeconds.trim()).setScale(0, RoundingMode.FLOOR).longValueExact());
        }
        return PAGE_DATE.format(date) + "+00:00";
    }


    // --- Page or no page --------------------------------------------------------------------

    static String pageTemplateName(String productName) {
        return productName + "-version.ftl";
    }

    static boolean pageTemplateExists(String ventureName, String productName) {
        return S3Package2HugoPost.class.getResource("/ventures/" + ventureName + "/" + pageTemplateName(productName)) != null;
    }

    /** Says in the log, as a notice and in the job summary that this package has no page. */
    static void reportNoPage(String line, String summaryFile) throws IOException {
        System.out.println(line);
        System.out.println("::notice::" + line);
        // Only a GitHub job has a summary file; a run by hand has none.
        if (!isAbsent(summaryFile)) {
            Files.write(Paths.get(summaryFile), (line + "\n").getBytes(StandardCharsets.UTF_8), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        }
    }

    /**
     * The product's own page, which lists its versions. Only packages with a page template get this far, so
     * they are real products: a missing product page is a fault and stays red, never "no page".
     */
    static Path productPageCheck(Path siteFolder, String productId, String repoBranch) {
        String name = "content/en/" + productId + "/java/_index.md";
        Path productPage = siteFolder.resolve(name);
        if (!Files.isRegularFile(productPage)) {
            throw new RedStop("MISSING PRODUCT PAGE: " + name + " on " + repoBranch + "; release page not made");
        }
        return productPage;
    }


    // --- The page and its data file ---------------------------------------------------------

    /** Lists the version's files as they are now and makes its data file and release page from them. */
    static PageFiles makePageFiles(Inputs in, S3Client client) throws IOException, TemplateException {

        String bucketProductPrefix = "java/repo/com/aspose/aspose-" + in.productId + "/" + in.productVersion + "/";
        System.out.println("bucketProductPrefix :: " + bucketProductPrefix);

        ListObjectsRequest request = ListObjectsRequest.builder().bucket(in.bucket).prefix(bucketProductPrefix).build();
        ListObjectsResponse response = askStorage(in, () -> client.listObjects(request));
        List<S3Object> objects = response.contents();

        // The release date is the date of the first file listed. On Ceph a file's own date can be the day it was
        // put there; its true date is then in the "mtime" metadata field.
        S3Object firstFile = objects.get(0);
        String trueDateSeconds = null;
        if (in.storage.equals("ceph")) {
            HeadObjectRequest dateRequest = HeadObjectRequest.builder().bucket(in.bucket).key(firstFile.key()).build();
            trueDateSeconds = askStorage(in, () -> client.headObject(dateRequest)).metadata().get("mtime");
        }
        String releaseDate = pickReleaseDate(firstFile.lastModified(), trueDateSeconds);
        System.out.println("DATES: first file " + pickReleaseDate(firstFile.lastModified(), null) + ", release date " + releaseDate);

        return writePageFiles(in.ventureName, in.productId, in.productVersion, releaseDate, objects);
    }

    /** Makes the data file and the release page of one version in a temporary folder, from a plain list of files. */
    static PageFiles writePageFiles(String ventureName, String productId, String productVersion, String releaseDate, List<S3Object> objects) throws IOException, TemplateException {

        String outputHugoDataFolder = System.getProperty("java.io.tmpdir") + "/hugo/venture/" + ventureName;

        System.out.println(System.getProperty("java.io.tmpdir"));


    	ArrayList<String> classifierProduct = new ArrayList<String>( Arrays.asList("3d","barcode","cad","cells","diagram","email","font","html","imaging","note","ocr","ocr-gpu","omr","page","pdf","psd","pub","slides","tasks","tex","total","words","gis","css") );

      ArrayList<String> migratedReleaseNotesProduct = new ArrayList<String>( Arrays.asList("3d","barcode","cad","cells","diagram","email","font","html","imaging","note","ocr","ocr-gpu","omr","page","pdf","psd","pub","slides","tasks","tex","total","words","drawing", "zip", "gis", "css") );



    	ArrayList<String> pomProduct = new ArrayList<String>( Arrays.asList("total") );

		String productName = "aspose-" + productId;
		String groupId = "com.aspose";

		String outputHugoDataProdcutPackagePostFolder = outputHugoDataFolder + "\\" + productName + "\\post\\" + productVersion  ;

		Path hugoProductPath = Paths.get(outputHugoDataProdcutPackagePostFolder);
        //if directory exists?
        if (!Files.exists(hugoProductPath)) {
            try {
                Files.createDirectories(hugoProductPath);
            } catch (IOException e) {
                //fail to create directory
                e.printStackTrace();
            }
        }



    	Map<String,Object> productVersionMap = new HashMap<>();


    	String id = productVersion.trim().replaceAll("\\.","-");


    	productVersionMap.put("id", id);
    	productVersionMap.put("groupId", groupId);
    	productVersionMap.put("artifactId",productName);
    	productVersionMap.put("version",productVersion);

    	if(migratedReleaseNotesProduct.contains(productId)) {

    		String notesYear = String.valueOf(java.time.Year.now().getValue());
    		java.util.regex.Matcher yearMatcher = java.util.regex.Pattern.compile("^(\\d{2})\\.").matcher(productVersion.trim());
    		if (yearMatcher.find()) {
    			notesYear = "20" + yearMatcher.group(1);
    		}
    		productVersionMap.put("ReleaseNotes",new String("https://releases.aspose.com/" + productId + "/java/release-notes/" + notesYear + "/aspose-" + productId + "-for-java-" + id + "-release-notes/"));
    	}else {

    		productVersionMap.put("ReleaseNotes",new String("https://docs.aspose.com/" + productId + "/java/aspose-" + productId + "-for-java-" + id + "-release-notes/"));
    	}

    	 if(pomProduct.contains(productId)) {
    		 productVersionMap.put("type","pom");
    	 }


    	System.out.println("java Release Date :: " + releaseDate);


    	productVersionMap.put("releasehDate",releaseDate);


        ListIterator<S3Object> listIterator = objects.listIterator();

        ArrayList<Map> versionFiles = new ArrayList<Map> ();

        while (listIterator.hasNext()) {
            S3Object object = listIterator.next();
//            object.lastModified().toString()
            System.out.println(object.key() + " - " + object.size());
            System.out.println(object.key() + " - " + FileUtils.byteCountToDisplaySize(object.size()));
            System.out.println( object.lastModified().toString() );

            if(object.key().trim().endsWith(".md5"))
            	continue;

            if(object.key().trim().endsWith(".sha1"))
            	continue;

            if(object.key().trim().endsWith(".sha256"))
            	continue;


            Map<String,Object> versionFile = new HashMap<>();
            String verFileName = object.key().trim();
            verFileName = verFileName.substring(verFileName.lastIndexOf('/') +  1);

              System.out.println("verFileName ::" + verFileName);


            versionFile.put("name", verFileName );
			versionFile.put("size", FileUtils.byteCountToDisplaySize(object.size()));


			   if(!verFileName.equalsIgnoreCase(productName + "-" +productVersion + ".jar") && !verFileName.equalsIgnoreCase(productName + "-" +productVersion + ".pom")) {


				   if(verFileName.endsWith(".jar") || verFileName.endsWith(".aar")){

					   System.out.println("verFileName ::" + verFileName);


					   String classifierStr = StringUtils.substringAfter(verFileName, productName + "-" +productVersion + "-");

					   System.out.println("classifierStr ::" + classifierStr);

					   if(StringUtils.isNotEmpty(classifierStr))
						   versionFile.put("classifier", classifierStr.substring(0, classifierStr.length()-4) );
				   }

			   }




			   if(classifierProduct.contains(productId) && verFileName.endsWith("-jdk18.jar")) {

				   productVersionMap.put("classifier", "jdk18");

			   }else if( classifierProduct.contains(productId) && verFileName.endsWith("-jdk17.jar")) {

				   if(!productVersionMap.containsValue("jdk18"))
					   productVersionMap.put("classifier", "jdk17");
			   }else if( productId.equals("slides") && verFileName.endsWith("-jdk8.jar")) {

				   // Aspose.Slides for Java 26.10+ requires Java 8 and publishes the same jar under jdk8 and jdk16; show jdk8.
				   productVersionMap.put("classifier", "jdk8");
			   }else if( classifierProduct.contains(productId) && verFileName.endsWith("-jdk16.jar")) {

				   if(!productVersionMap.containsValue("jdk18") && !productVersionMap.containsValue("jdk17") && !productVersionMap.containsValue("jdk8") )
					   productVersionMap.put("classifier", "jdk16");
			   }
			versionFiles.add(versionFile);


			   for(Map aVersionFile : versionFiles) {

				   if(aVersionFile.containsValue(productName + "-" +productVersion + ".jar")) {
					   productVersionMap.remove("classifier");

				   }
			  }

        }//while

        productVersionMap.put("packageFiles", versionFiles);


 	   ObjectMapper mapper = new ObjectMapper();
 	   String json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(productVersionMap);

 	   System.out.println("Json ::" + json);


 	  String destName=id + ".json";

 	  Path desPath = Paths.get(outputHugoDataProdcutPackagePostFolder + "/" + destName);

 	  Files.write(desPath, json.getBytes(), StandardOpenOption.CREATE , StandardOpenOption.TRUNCATE_EXISTING);



   		Configuration cfg = new Configuration();

   	   	String templFolder = "/ventures/" + ventureName + "/";
   	    // Where do we load the templates from:
   	   	cfg.setClassForTemplateLoading(S3Package2HugoPost.class, templFolder);


        // Some other recommended settings:
        cfg.setIncompatibleImprovements(new Version(2, 3, 20));
        cfg.setDefaultEncoding("UTF-8");
        cfg.setLocale(Locale.US);

        Map<String, Object> freeMarkerInput = new HashMap<String, Object>();


        String templVerName = 	pageTemplateName(productName);


      	Template templateVer = cfg.getTemplate(templVerName);


      	freeMarkerInput.put("productVersion",productVersion);
      	freeMarkerInput.put("publishDate",releaseDate);

      	  String destProductVerMdName=id+ ".md";
       	  	Path desProdVerPath = Paths.get(outputHugoDataProdcutPackagePostFolder + "/" + destProductVerMdName);
            Writer fileProdVerMdWriter = new FileWriter(new File(desProdVerPath.toUri()));
            try {
          	  templateVer.process(freeMarkerInput, fileProdVerMdWriter);
            } finally {
          	  fileProdVerMdWriter.close();
            }


            /*
             *This section is to update _index.md
             *
             *  obsolete for now after merger
             *

            String templNameRoot = 	"rootIndex.ftl";

            Path tempPathRoot = null;


          	Template templateRoot = cfg.getTemplate(templNameRoot);



          	  String destRootMdName="_index.md";
           	  	Path desRootPath = Paths.get(outputHugoDataProdcutPackagePostFolder + "/" + destRootMdName);
                Writer fileRootMdWriter = new FileWriter(new File(desRootPath.toUri()));
                try {
                	templateRoot.process(freeMarkerInput, fileRootMdWriter);
                } finally {
                	fileRootMdWriter.close();
                }

*/

            PageFiles page = new PageFiles();
            page.productId = productId;
            page.id = id;
            page.dataFile = desPath;
            page.pageFile = desProdVerPath;

            return page;

    }//end of writePageFiles


    // --- Saving to the site's repository ----------------------------------------------------

    /**
     * Makes the page and saves it to the site's branch. When the save is refused, usually because another run
     * saved in the meantime, the working copy is thrown away and everything is done again in a fresh one, so
     * nothing of the other run is lost.
     */
    static SaveResult pushWithRetry(Inputs in, S3Client client, String remoteUrl, CredentialsProvider credentials, Runnable waitBeforeNextAttempt) throws IOException, TemplateException, GitAPIException {

        for (int attempt = 1; attempt <= SAVE_ATTEMPTS; attempt++) {

            if (attempt > 1) {
                waitBeforeNextAttempt.run();
            }

            // prepare a new folder for the cloned repository
            File localPath = File.createTempFile("TestGitRepository", "");
            localPath.delete();

            System.out.println("Selected repository repoBranch: " + in.repoBranch + ", attempt " + attempt + " of " + SAVE_ATTEMPTS);

            SaveResult saved;

            // then clone
            try (Git result = Git.cloneRepository()
                      .setURI(remoteUrl)
                      .setCredentialsProvider(credentials)
                      .setDirectory(localPath)
                      .setBranch(in.repoBranch)
                      .call()) {

                System.out.println("Having repository: " + result.getRepository().getDirectory());

                // The files are listed after the clone, and again for every attempt. A page already in the clone
                // was therefore made from an older list than this one and can be replaced; a page another run
                // saves after the clone makes the push refused. Listed earlier, or once for all attempts, this
                // run could put its shorter list over the other run's full one.
                PageFiles page = makePageFiles(in, client);

                saved = saveChanges(result, in.repoBranch, credentials, page, in.dryRun);
            }

            if (saved != SaveResult.PUSH_REFUSED) {
                return saved;
            }

            FileUtils.deleteDirectory(localPath);
        }

        throw new RedStop("PUSH REFUSED after " + SAVE_ATTEMPTS + " attempts");
    }

    private static void waitBeforeNextAttempt() {
        try {
            Thread.sleep(WAIT_BETWEEN_ATTEMPTS_MILLIS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("interrupted while waiting to save again", e);
        }
    }

    /**
     * Puts the page into one working copy of the site and saves it, but only when something really changed: a
     * save starts a build of the site, and the same package often starts more than one run. A dry run does all
     * of it except the save and says what it would have saved.
     */
    static SaveResult saveChanges(Git result, String repoBranch, CredentialsProvider credentials, PageFiles page, boolean dryRun) throws IOException, GitAPIException {

        Path siteFolder = result.getRepository().getWorkTree().toPath();
        List<String> changes = new ArrayList<String>();


        Path productPage = productPageCheck(siteFolder, page.productId, repoBranch);
        String indexContent = new String(Files.readAllBytes(productPage), Charset.defaultCharset());

        System.out.println(indexContent);

        // Without a "packages_refs:" line the version is not listed on the product's page. Saving the rest would
        // end green with a release nobody finds there, so nothing is saved. Asked before looking for the version
        // itself: under a mistyped heading its entry can still be there, but the site does not read it.
        String oldString = "packages_refs:";
        if (!indexContent.contains(oldString)) {
            throw new RedStop("MISSING VERSION LIST: no packages_refs line in " + siteFolder.relativize(productPage) + " on " + repoBranch + "; release page not made");
        }

        if(!indexContent.contains("- \"" + page.id + "\"")) {

            String newString = "packages_refs:\n- \"" + page.id + "\"";

            String newContent = indexContent.replaceFirst(oldString, newString);

            Files.write(productPage, newContent.getBytes(Charset.defaultCharset()));
            changes.add("change " + siteFolder.relativize(productPage));

        }else {

            System.out.println("-------------Ignore _index.md as text found-----------------");
        }


        Path dataCopied = siteFolder.resolve("data/repository/aspose_" + page.productId + "/" + page.id + ".json");
        copyIfDifferent(page.dataFile, dataCopied, siteFolder, changes);

        Path mdCopied = siteFolder.resolve("content/en/" + page.productId + "/java/" + page.id + ".md");
        copyIfDifferent(page.pageFile, mdCopied, siteFolder, changes);


        if (dryRun) {
            System.out.println("DRY RUN, nothing changed:");
            for (String change : changes) {
                System.out.println("  would " + change);
            }
            System.out.println("  would commit: " + (changes.isEmpty() ? "no" : "yes"));
        }

        if (changes.isEmpty()) {
            System.out.println("NO CHANGE: page already up to date");
            return SaveResult.NO_CHANGE;
        }

        if (dryRun) {
            return SaveResult.DRY_RUN;
        }


        // Stage all files in the repo including new files, excluding deleted files
        result.add().addFilepattern(".").call();

        // Stage all changed files, including deleted files, excluding new files
        result.add().addFilepattern(".").setUpdate(true).call();


        result.commit()
                .setAll(true)
                .setMessage("Added post related to " + page.productId + "/" + page.id + ".json")
                .call();

        System.out.println("Committed file " + page.id + ".md to repository at " + result.getRepository().getDirectory());


        // push to remote:
        PushCommand pushCommand = result.push();
        pushCommand.setCredentialsProvider(credentials);

        if (!allLanded(pushCommand.call())) {
            return SaveResult.PUSH_REFUSED;
        }

        System.out.println("Push file " + page.id + ".md to repository at " + result.getRepository().getDirectory());

        return SaveResult.SAVED;
    }

    private static void copyIfDifferent(Path made, Path inSite, Path siteFolder, List<String> changes) throws IOException {
        boolean isNew = !Files.exists(inSite);
        if (isNew || !FileUtils.contentEquals(made.toFile(), inSite.toFile())) {
            Files.copy(made, inSite, StandardCopyOption.REPLACE_EXISTING);
            changes.add((isNew ? "write " : "change ") + siteFolder.relativize(inSite));
        }
    }

    /**
     * True only when the server took every update. A refused update is not an exception: it is only said in the
     * answer. An answer naming no update at all is no proof of a save either.
     */
    static boolean allLanded(Iterable<PushResult> answers) {
        boolean any = false;
        for (PushResult answer : answers) {
            for (RemoteRefUpdate update : answer.getRemoteUpdates()) {
                any = true;
                System.out.println("Push answer: " + update.getRemoteName() + " " + update.getStatus()
                        + (update.getMessage() == null ? "" : " " + update.getMessage()));
                if (update.getStatus() != RemoteRefUpdate.Status.OK && update.getStatus() != RemoteRefUpdate.Status.UP_TO_DATE) {
                    return false;
                }
            }
        }
        return any;
    }




}
