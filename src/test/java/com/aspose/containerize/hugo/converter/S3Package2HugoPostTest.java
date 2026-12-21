package com.aspose.containerize.hugo.converter;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.net.ConnectException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

import org.eclipse.jgit.api.Git;
import org.eclipse.jgit.diff.DiffEntry;
import org.eclipse.jgit.diff.DiffFormatter;
import org.eclipse.jgit.lib.ObjectId;
import org.eclipse.jgit.lib.Repository;
import org.eclipse.jgit.revwalk.RevCommit;
import org.eclipse.jgit.revwalk.RevWalk;
import org.eclipse.jgit.transport.PushResult;
import org.eclipse.jgit.transport.RefSpec;
import org.eclipse.jgit.treewalk.TreeWalk;
import org.eclipse.jgit.util.io.DisabledOutputStream;
import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

import com.aspose.containerize.hugo.converter.S3Package2HugoPost.Inputs;
import com.aspose.containerize.hugo.converter.S3Package2HugoPost.PageFiles;
import com.aspose.containerize.hugo.converter.S3Package2HugoPost.RedStop;
import com.aspose.containerize.hugo.converter.S3Package2HugoPost.SaveResult;

import software.amazon.awssdk.core.exception.SdkClientException;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.HeadObjectRequest;
import software.amazon.awssdk.services.s3.model.HeadObjectResponse;
import software.amazon.awssdk.services.s3.model.ListObjectsRequest;
import software.amazon.awssdk.services.s3.model.ListObjectsResponse;
import software.amazon.awssdk.services.s3.model.S3Exception;
import software.amazon.awssdk.services.s3.model.S3Object;

/**
 * Tests of the page maker: a stand-in for the storage with a fixed list of files, and bare repositories
 * in a temporary folder in place of the site's repository. No test uses the network.
 */
public class S3Package2HugoPostTest {

    private static final String DATA_FILE = "data/repository/aspose_imaging/26-12.json";
    private static final String RELEASE_PAGE = "content/en/imaging/java/26-12.md";
    private static final String PRODUCT_PAGE = "content/en/imaging/java/_index.md";

    private static final String[] CEPH_SETTINGS = {"JAVA_CEPH_LIVE_ADDRESS", "JAVA_CEPH_LIVE_BUCKET", "JAVA_CEPH_QA_ADDRESS", "JAVA_CEPH_QA_BUCKET"};

    @Rule
    public TemporaryFolder folder = new TemporaryFolder();

    private final PrintStream realOut = System.out;
    private final ByteArrayOutputStream printed = new ByteArrayOutputStream();
    private final PrintStream realErr = System.err;
    private final ByteArrayOutputStream printedAsError = new ByteArrayOutputStream();

    @Before
    public void catchTheLog() throws Exception {
        System.setOut(new PrintStream(printed, true, "UTF-8"));
        System.setErr(new PrintStream(printedAsError, true, "UTF-8"));
    }

    @After
    public void giveTheLogBack() {
        System.setOut(realOut);
        System.setErr(realErr);
    }

    // --- Inputs -----------------------------------------------------------------------------

    @Test
    public void goodNamesAccepted_badNamesRefused() {
        for (String good : new String[] {"26.12.1", "aspose", "ocr-gpu", "a_b", repeat('a', 80)}) {
            assertTrue(good, S3Package2HugoPost.checkName(good));
        }
        for (String bad : new String[] {"26.12;id", "", " ", "a b", "$(id)", "a/b", "26.12\n", repeat('a', 81)}) {
            assertFalse(bad, S3Package2HugoPost.checkName(bad));
        }
    }

    @Test
    public void fourGoodValuesAreTakenAsTheyAre() {
        Inputs in = S3Package2HugoPost.readInputs(new String[] {"aspose", "words", "26.12.1", "main"}, "ceph", "true");
        assertEquals("aspose", in.ventureName);
        assertEquals("words", in.productId);
        assertEquals("26.12.1", in.productVersion);
        assertEquals("main", in.repoBranch);
        assertEquals("ceph", in.storage);
        assertTrue(in.dryRun);
        assertEquals("INPUTS: venture=aspose product=words version=26.12.1 branch=main storage=ceph dryRun=true", log().get(0));
    }

    @Test
    public void wrongBranchRefused_exactBranchAccepted() {
        for (String branch : new String[] {"prod", "Main", "STAGE", "repo"}) {
            assertRefused("branch", new String[] {"aspose", "words", "26.12", branch}, "aws", "false");
        }
        for (String branch : new String[] {"main", "stage", "test"}) {
            assertEquals(branch, S3Package2HugoPost.readInputs(new String[] {"aspose", "words", "26.12", branch}, "aws", "false").repoBranch);
        }
    }

    @Test
    public void anyCountOtherThanFourRefused() {
        assertRefused("5 received", new String[] {"aspose", "words", "26.12", "stage", "more"}, "aws", "false");
        assertRefused("3 received", new String[] {"aspose", "words", "26.12"}, "aws", "false");
        assertRefused("0 received", new String[] {}, "aws", "false");
    }

    @Test
    public void aBadNameInAnyPlaceRefused() {
        assertRefused("venture", new String[] {"as;pose", "words", "26.12", "stage"}, "aws", "false");
        assertRefused("product", new String[] {"aspose", "", "26.12", "stage"}, "aws", "false");
        assertRefused("version", new String[] {"aspose", "words", "26.12;id", "stage"}, "aws", "false");
    }

    @Test
    public void storageAndDryRunNotSentMeansAsToday_wrongWordRefused() {
        String[] good = {"aspose", "words", "26.12", "stage"};
        for (String absent : new String[] {null, ""}) {
            Inputs in = S3Package2HugoPost.readInputs(good, absent, absent);
            assertEquals("aws", in.storage);
            assertFalse(in.dryRun);
        }
        assertFalse(S3Package2HugoPost.readInputs(good, "aws", "false").dryRun);
        for (String wrong : new String[] {"s3", "AWS", "Ceph", " "}) {
            assertRefused("storage", good, wrong, "false");
        }
        for (String wrong : new String[] {"yes", "True", "1", " "}) {
            assertRefused("dryRun", good, "aws", wrong);
        }
    }

    // --- Which storage, bucket and branch ---------------------------------------------------

    @Test
    public void anAwsRunNamesItsBucket_andNeedsNoCephSetting() {
        for (String[] e : new String[][] {{"main", "data.repository.aspose.com"}, {"stage", "data-qa.repository.aspose.com"}, {"test", "data-qa.repository.aspose.com"}}) {
            Inputs in = S3Package2HugoPost.readInputs(new String[] {"aspose", "imaging", "26.12", e[0]}, "aws", "false");
            assertEquals("STORAGE: aws us-west-2 " + e[1], inUsWest2(() -> S3Package2HugoPost.chooseStorage(in, new HashMap<String, String>())));
            assertEquals(e[1], in.bucket);
        }
    }

    @Test
    public void aCephRunTakesItsOwnSidesSettings_andTheLogNamesThemWithoutTheirValues() {
        for (String[] e : new String[][] {{"main", "live", "LIVE"}, {"stage", "QA", "QA"}, {"test", "QA", "QA"}}) {
            Inputs in = S3Package2HugoPost.readInputs(new String[] {"aspose", "imaging", "26.12", e[0]}, "ceph", "false");
            String line = S3Package2HugoPost.chooseStorage(in, settings());
            assertEquals("STORAGE: ceph " + e[1] + " (JAVA_CEPH_" + e[2] + "_ADDRESS, JAVA_CEPH_" + e[2] + "_BUCKET)", line);
            assertEquals("value.of.JAVA_CEPH_" + e[2] + "_ADDRESS", in.cephAddress);
            assertEquals("value.of.JAVA_CEPH_" + e[2] + "_BUCKET", in.bucket);
        }
    }

    @Test
    public void aCephRunWithAMissingOrWrongSettingIsRefused_withoutShowingTheValue() {
        for (String side : new String[] {"LIVE", "QA"}) {
            String branch = side.equals("LIVE") ? "main" : "stage";
            for (String name : CEPH_SETTINGS) {
                for (String wrong : new String[] {null, "", "https://hidden.example", "hidden example", "hidden.example\n"}) {
                    Map<String, String> settings = settings();
                    settings.put(name, wrong);
                    Inputs in = S3Package2HugoPost.readInputs(new String[] {"aspose", "imaging", "26.12", branch}, "ceph", "false");
                    if (!name.startsWith("JAVA_CEPH_" + side)) {
                        S3Package2HugoPost.chooseStorage(in, settings); // the other side's setting does not matter to this run
                        continue;
                    }
                    try {
                        S3Package2HugoPost.chooseStorage(in, settings);
                        fail("must be refused: " + name + "=" + wrong);
                    } catch (RedStop stop) {
                        assertTrue(stop.getMessage(), stop.getMessage().startsWith("REFUSED: the setting " + name + " "));
                        assertFalse(stop.getMessage(), stop.getMessage().contains("hidden"));
                    }
                }
            }
        }
    }

    @Test
    public void theRunReadsTheBucketItNames_andTheTrueDateOnlyOnCeph() throws Exception {
        String[][] expected = {
                // branch, storage, bucket, date on the page
                {"stage", "aws", "data-qa.repository.aspose.com", "2026-12-10T08:00:00+00:00"},
                {"main", "aws", "data.repository.aspose.com", "2026-12-10T08:00:00+00:00"},
                {"stage", "ceph", "value.of.JAVA_CEPH_QA_BUCKET", "2026-11-09T19:43:29+00:00"},
                {"main", "ceph", "value.of.JAVA_CEPH_LIVE_BUCKET", "2026-11-09T19:43:29+00:00"}};
        for (String[] e : expected) {
            printed.reset();
            Storage storage = new Storage(() -> files("26.12"));
            PageFiles page = S3Package2HugoPost.makePageFiles(inputs(e[0], e[1], false), storage);
            String firstFile = "java/repo/com/aspose/aspose-imaging/26.12/aspose-imaging-26.12-javadoc.jar";
            assertEquals(Collections.singletonList(e[2] + " java/repo/com/aspose/aspose-imaging/26.12/"), storage.listed);
            assertEquals(e[1].equals("ceph") ? Collections.singletonList(e[2] + " " + firstFile) : Collections.emptyList(), storage.headed);
            assertTrue(log().contains("DATES: first file 2026-12-10T08:00:00+00:00, release date " + e[3]));
            assertFalse("the log must not show a setting's value", printed().contains("value.of."));
            assertTrue(new String(Files.readAllBytes(page.dataFile), StandardCharsets.UTF_8).contains("\"" + e[3] + "\""));
            assertTrue(new String(Files.readAllBytes(page.pageFile), StandardCharsets.UTF_8).contains(e[3]));
        }
    }

    @Test
    public void cephThatCannotBeRead_stopsRedWithoutTheLibrarysText() throws Exception {
        // What the library says when nobody answers, with the address as a name and as a number, and when the answer is no.
        String address = "hidden.example/192.0.2.7";
        RuntimeException noAnswer = SdkClientException.create("Connect to " + address, new IOException(address, new ConnectException(address)));
        RuntimeException refused = S3Exception.builder().statusCode(403).message(address).cause(new IOException(address)).build();
        for (String[] side : new String[][] {{"main", "live"}, {"stage", "QA"}, {"test", "QA"}}) {
            for (boolean atTheListing : new boolean[] {true, false}) {
                for (RuntimeException error : new RuntimeException[] {noAnswer, refused}) {
                    try {
                        S3Package2HugoPost.makePageFiles(inputs(side[0], "ceph", false), failing(atTheListing, error));
                        fail("a storage that cannot be read must stop the run");
                    } catch (RedStop stop) {
                        String kind = error == noAnswer ? "ConnectException" : "answer 403";
                        assertEquals("CEPH NOT READ: " + side[1] + ", " + kind + "; release page not made", stop.getMessage());
                        assertNull("the library's error must not travel along", stop.getCause());
                    }
                }
            }
        }
        for (String part : address.split("/")) {
            assertFalse(part, printed().contains(part));
            assertFalse(part, new String(printedAsError.toByteArray(), StandardCharsets.UTF_8).contains(part));
        }
    }

    @Test
    public void anErrorFromAwsStaysAsItIs() throws Exception {
        RuntimeException refused = S3Exception.builder().statusCode(403).message("Access Denied").build();
        try {
            S3Package2HugoPost.makePageFiles(inputs("stage", "aws", false), failing(true, refused));
            fail("a storage that cannot be read must stop the run");
        } catch (S3Exception same) {
            assertSame(refused, same);
        }
    }

    @Test
    public void theRunSavesToTheBranchItWasAskedFor() throws Exception {
        Path bare = newSite(PRODUCT_PAGE, "packages_refs:\n", "data/repository/aspose_imaging/26-11.json", "{}");
        try (Git git = Git.open(bare.toFile())) {
            git.branchCreate().setName("main").setStartPoint("stage").call();
        }
        ObjectId stage = head(bare);
        assertEquals(SaveResult.SAVED, save(bare, inputs("main", "aws", false), new Storage(() -> files("26.12")), () -> fail("no wait expected")));
        assertEquals(stage, head(bare));
        try (Git git = Git.open(bare.toFile())) {
            assertEquals(stage, git.getRepository().resolve("refs/heads/main^"));
        }
    }

    // --- Page template ----------------------------------------------------------------------

    @Test
    public void realProductHasATemplate_sidePackageHasNone() {
        assertTrue(S3Package2HugoPost.pageTemplateExists("aspose", "aspose-css"));
        assertFalse(S3Package2HugoPost.pageTemplateExists("aspose", "aspose-css-harfbuzz"));
    }

    @Test
    public void sidePackageRunEndsQuietlyWithoutAPage() throws Exception {
        File summary = folder.newFile("summary.md");
        Files.write(summary.toPath(), "earlier line\n".getBytes(StandardCharsets.UTF_8));
        // Ends before the storage or the repository is asked: neither can be reached from a test.
        Map<String, String> env = settings();
        env.put("IN_STORAGE", "ceph");
        env.put("IN_DRY_RUN", "false");
        env.put("GITHUB_STEP_SUMMARY", summary.getPath());
        S3Package2HugoPost.makePage(new String[] {"aspose", "css-harfbuzz", "26.12.1", "stage"}, env);
        assertTrue(log().contains("STORAGE: ceph QA (JAVA_CEPH_QA_ADDRESS, JAVA_CEPH_QA_BUCKET)"));
        String line = "NO PAGE: no page template aspose-css-harfbuzz-version.ftl";
        assertTrue(log().contains(line));
        assertTrue(log().contains("::notice::" + line));
        assertEquals(Arrays.asList("earlier line", line), Files.readAllLines(summary.toPath()));
    }

    // --- Product page -----------------------------------------------------------------------

    @Test
    public void missingProductPageStopsRed_presentOnePasses() throws Exception {
        Path site = folder.newFolder("site").toPath();
        try {
            S3Package2HugoPost.productPageCheck(site, "imaging", "stage");
            fail("a missing product page must stop the run");
        } catch (RedStop stop) {
            assertEquals("MISSING PRODUCT PAGE: content/en/imaging/java/_index.md on stage; release page not made", stop.getMessage());
            assertFalse(stop.getMessage().contains("NO PAGE"));
        }
        write(site, PRODUCT_PAGE, "packages_refs:\n");
        assertEquals(site.resolve(PRODUCT_PAGE), S3Package2HugoPost.productPageCheck(site, "imaging", "stage"));
    }

    @Test
    public void missingProductPageIsNotTriedAgainAndSavesNothing() throws Exception {
        Path bare = newSite("README.md", "no product here\n");
        ObjectId before = head(bare);
        final List<Integer> waits = new ArrayList<Integer>();
        try {
            save(bare, inputs("stage", "aws", false), new Storage(() -> files("26.12")), () -> waits.add(1));
            fail("a missing product page must stop the run");
        } catch (RedStop stop) {
            assertTrue(stop.getMessage().startsWith("MISSING PRODUCT PAGE: "));
        }
        assertEquals(0, waits.size());
        assertEquals(before, head(bare));
    }

    // --- Release date -----------------------------------------------------------------------

    @Test
    public void trueDateUsedWhenThere_ownDateOtherwise() {
        Instant copyDay = Instant.parse("2026-11-26T13:34:38Z");
        assertEquals("2026-11-09T19:43:29+00:00", S3Package2HugoPost.pickReleaseDate(copyDay, "1794253409"));
        assertEquals("2026-11-09T19:43:29+00:00", S3Package2HugoPost.pickReleaseDate(copyDay, "1794253409.987654321"));
        assertEquals("2026-11-26T13:34:38+00:00", S3Package2HugoPost.pickReleaseDate(copyDay, null));
    }

    @Test(expected = NumberFormatException.class)
    public void unreadableTrueDateStopsTheRun() {
        S3Package2HugoPost.pickReleaseDate(Instant.parse("2026-11-26T13:34:38Z"), "yesterday");
    }

    // --- A refused save ---------------------------------------------------------------------

    @Test
    public void refusedOnce_secondAttemptLandsOnTopOfTheOtherRun() throws Exception {
        final Path bare = newSite(PRODUCT_PAGE, "packages_refs:\n- \"26-11\"\n", "data/repository/aspose_imaging/26-11.json", "{}");
        final File lock = lockBranch(bare);
        final List<ObjectId> otherRun = new ArrayList<ObjectId>();

        SaveResult saved = save(bare, inputs("stage", "aws", false), new Storage(() -> files("26.12")), () -> {
            // While this run waits, another run saves its own version to the same product page.
            assertTrue(lock.delete());
            otherRun.add(commitTo(bare, PRODUCT_PAGE, "packages_refs:\n- \"26-12-1\"\n- \"26-11\"\n"));
        });

        assertEquals(SaveResult.SAVED, saved);
        assertEquals("one wait, so exactly two attempts", 1, otherRun.size());
        assertEquals("saved on top of the other run, which stays", otherRun.get(0), parentOfHead(bare));
        assertEquals("packages_refs:\n- \"26-12\"\n- \"26-12-1\"\n- \"26-11\"\n", read(bare, PRODUCT_PAGE));
        assertNotNull(read(bare, DATA_FILE));
        assertNotNull(read(bare, RELEASE_PAGE));
    }

    @Test
    public void refusedThreeTimes_endsRed() throws Exception {
        Path bare = newSite(PRODUCT_PAGE, "packages_refs:\n", "data/repository/aspose_imaging/26-11.json", "{}");
        ObjectId before = head(bare);
        lockBranch(bare);
        final List<Integer> waits = new ArrayList<Integer>();
        try {
            save(bare, inputs("stage", "aws", false), new Storage(() -> files("26.12")), () -> waits.add(1));
            fail("three refusals must end the run red");
        } catch (RedStop stop) {
            assertEquals("PUSH REFUSED after 3 attempts", stop.getMessage());
        }
        assertEquals("three attempts have two waits between them", 2, waits.size());
        assertEquals(before, head(bare));
        assertFalse(printed().contains("Push file"));
    }

    @Test
    public void anotherRunSavedInBetween_isSeenAsRefused() throws Exception {
        Path bare = newSite(PRODUCT_PAGE, "packages_refs:\n", "data/repository/aspose_imaging/26-11.json", "{}");
        try (Git clone = cloneOf(bare)) {
            ObjectId other = commitTo(bare, "other.txt", "another run");
            assertEquals(SaveResult.PUSH_REFUSED, S3Package2HugoPost.saveChanges(clone, "stage", null, madePage("26.12"), false));
            assertEquals(other, head(bare));
        }
    }

    @Test
    public void anotherRunSavesAFullerPageMeanwhile_itIsNotShortened() throws Exception {
        final Path bare = newSite(PRODUCT_PAGE, "packages_refs:\n", "data/repository/aspose_imaging/26-11.json", "{}");
        final List<Integer> waits = new ArrayList<Integer>();
        final List<ObjectId> otherRun = new ArrayList<ObjectId>();

        // This run sees only the first file. Right then the rest arrives and another run saves the full page.
        Storage storage = new Storage(() -> {
            if (otherRun.isEmpty()) {
                otherRun.add(null);
                assertEquals(SaveResult.SAVED, save(bare, inputs("stage", "aws", false), new Storage(() -> files("26.12")), () -> fail("no wait expected")));
                otherRun.set(0, head(bare));
                return files("26.12").subList(0, 1);
            }
            return files("26.12");
        });

        SaveResult result = save(bare, inputs("stage", "aws", false), storage, () -> waits.add(1));

        assertEquals("the first save is refused, so there is one wait", 1, waits.size());
        assertEquals("the files are listed again for the second attempt", 2, storage.listed.size());
        assertEquals(SaveResult.NO_CHANGE, result);
        assertEquals("the other run's page stays as it is", otherRun.get(0), head(bare));
        assertTrue(read(bare, DATA_FILE).contains("aspose-imaging-26.12-jdk18.jar"));
    }

    @Test
    public void moreFilesArriveBeforeTheSecondAttempt_thePageHoldsThemAll() throws Exception {
        Path bare = newSite(PRODUCT_PAGE, "packages_refs:\n", "data/repository/aspose_imaging/26-11.json", "{}");
        final File lock = lockBranch(bare);
        final List<S3Object> there = new ArrayList<S3Object>(files("26.12").subList(0, 1));
        SaveResult result = save(bare, inputs("stage", "aws", false), new Storage(() -> there), () -> {
            assertTrue(lock.delete());
            there.clear();
            there.addAll(files("26.12"));
        });
        assertEquals(SaveResult.SAVED, result);
        assertTrue(read(bare, DATA_FILE).contains("aspose-imaging-26.12-jdk18.jar"));
    }

    @Test
    public void anAnswerWithoutAnyUpdateIsNoProofOfASave() {
        assertFalse(S3Package2HugoPost.allLanded(Collections.<PushResult>emptyList()));
    }

    // --- Dry run, real run, the same again --------------------------------------------------

    @Test
    public void dryRunSavesNothing_realRunSavesOnce_repeatSavesNothing() throws Exception {
        Path bare = newSite(PRODUCT_PAGE, "packages_refs:\n- \"26-11\"\n", "data/repository/aspose_imaging/26-11.json", "{}");
        ObjectId start = head(bare);

        assertEquals(SaveResult.DRY_RUN, run(bare, true));
        assertTrue(log().contains("DRY RUN, nothing changed:"));
        assertTrue(log().contains("  would write " + DATA_FILE));
        assertTrue(log().contains("  would write " + RELEASE_PAGE));
        assertTrue(log().contains("  would change " + PRODUCT_PAGE));
        assertTrue(log().contains("  would commit: yes"));
        assertFalse(log().contains("NO CHANGE: page already up to date"));
        assertEquals("a dry run must not move the branch", start, head(bare));

        printed.reset();
        assertEquals(SaveResult.SAVED, run(bare, false));
        ObjectId saved = head(bare);
        assertEquals("exactly one commit", start, parentOfHead(bare));
        assertEquals(Arrays.asList(RELEASE_PAGE, PRODUCT_PAGE, DATA_FILE), filesOfHead(bare));
        assertEquals("packages_refs:\n- \"26-12\"\n- \"26-11\"\n", read(bare, PRODUCT_PAGE));
        assertFalse(printed().contains("DRY RUN"));

        printed.reset();
        assertEquals(SaveResult.NO_CHANGE, run(bare, false));
        assertTrue(log().contains("NO CHANGE: page already up to date"));
        assertEquals("a repeat must not move the branch", saved, head(bare));

        printed.reset();
        assertEquals(SaveResult.NO_CHANGE, run(bare, true));
        assertTrue(log().contains("  would commit: no"));
        assertTrue(log().contains("NO CHANGE: page already up to date"));
        assertEquals(saved, head(bare));
    }

    @Test
    public void aShortPageIsFilledUp_andTheRestLeftAlone() throws Exception {
        Path bare = newSite(PRODUCT_PAGE, "packages_refs:\n", "data/repository/aspose_imaging/26-11.json", "{}");
        save(bare, inputs("stage", "aws", false), new Storage(() -> files("26.12").subList(0, 1)), () -> fail("no wait expected"));
        assertFalse(read(bare, DATA_FILE).contains("aspose-imaging-26.12-jdk18.jar"));

        assertEquals(SaveResult.SAVED, run(bare, false));
        assertTrue(read(bare, DATA_FILE).contains("aspose-imaging-26.12-jdk18.jar"));
        assertEquals("only the data file was short", Collections.singletonList(DATA_FILE), filesOfHead(bare));
    }

    @Test
    public void productPageWithoutVersionList_stopsRedAndSavesNothing() throws Exception {
        String[] productPages = {
                "title: no list\n",
                // A mistyped heading that still has this version's entry below it, as a repeat run would find it.
                "package_refs:\n- \"26-12\"\n- \"26-11\"\n"};
        for (String productPage : productPages) {
            for (boolean dryRun : new boolean[] {false, true}) {
                Path bare = newSite(PRODUCT_PAGE, productPage, "data/repository/aspose_imaging/26-11.json", "{}");
                ObjectId before = head(bare);
                try {
                    run(bare, dryRun);
                    fail("a product page without a version list must stop the run: " + productPage);
                } catch (RedStop stop) {
                    assertEquals("MISSING VERSION LIST: no packages_refs line in " + PRODUCT_PAGE + " on stage; release page not made", stop.getMessage());
                }
                assertEquals(before, head(bare));
            }
        }
    }

    @Test
    public void anEmptyVersionListIsAList() throws Exception {
        Path bare = newSite(PRODUCT_PAGE, "title: new product\npackages_refs:\n", "data/repository/aspose_imaging/26-11.json", "{}");
        assertEquals(SaveResult.SAVED, run(bare, false));
        assertEquals("title: new product\npackages_refs:\n- \"26-12\"\n", read(bare, PRODUCT_PAGE));
    }

    // --- Helpers ----------------------------------------------------------------------------

    private static SaveResult run(Path bare, boolean dryRun) throws Exception {
        return save(bare, inputs("stage", "aws", dryRun), new Storage(() -> files("26.12")), () -> fail("no wait expected"));
    }

    /** Unchecked, so one run's save can be used inside another run. */
    private static SaveResult save(Path bare, Inputs in, S3Client storage, Runnable wait) {
        try {
            return S3Package2HugoPost.pushWithRetry(in, storage, bare.toUri().toString(), null, wait);
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    private static Inputs inputs(String branch, String storage, boolean dryRun) {
        Inputs in = S3Package2HugoPost.readInputs(new String[] {"aspose", "imaging", "26.12", branch}, storage, String.valueOf(dryRun));
        inUsWest2(() -> S3Package2HugoPost.chooseStorage(in, settings()));
        return in;
    }

    private static Map<String, String> settings() {
        Map<String, String> settings = new HashMap<String, String>();
        for (String name : CEPH_SETTINGS) {
            settings.put(name, "value.of." + name);
        }
        return settings;
    }

    /** The job sets the AWS region; a test must not depend on the machine it runs on. */
    private static String inUsWest2(Supplier<String> work) {
        String before = System.getProperty("aws.region");
        System.setProperty("aws.region", "us-west-2");
        try {
            return work.get();
        } finally {
            if (before == null) {
                System.clearProperty("aws.region");
            } else {
                System.setProperty("aws.region", before);
            }
        }
    }

    /** Stands in for the storage: gives the list it is told to give and remembers what was asked of it. */
    private static class Storage implements S3Client {
        final List<String> listed = new ArrayList<String>();
        final List<String> headed = new ArrayList<String>();
        private final Supplier<List<S3Object>> files;

        Storage(Supplier<List<S3Object>> files) {
            this.files = files;
        }

        @Override
        public ListObjectsResponse listObjects(ListObjectsRequest request) {
            listed.add(request.bucket() + " " + request.prefix());
            return ListObjectsResponse.builder().contents(files.get()).build();
        }

        @Override
        public HeadObjectResponse headObject(HeadObjectRequest request) {
            headed.add(request.bucket() + " " + request.key());
            return HeadObjectResponse.builder().metadata(Collections.singletonMap("mtime", "1794253409")).build();
        }

        @Override
        public String serviceName() {
            return "stand-in";
        }

        @Override
        public void close() {
        }
    }

    /** A storage that fails, either at the listing or only when asked for the first file's true date. */
    private static Storage failing(boolean atTheListing, RuntimeException error) {
        return new Storage(() -> {
            if (atTheListing) {
                throw error;
            }
            return files("26.12");
        }) {
            @Override
            public HeadObjectResponse headObject(HeadObjectRequest request) {
                throw error;
            }
        };
    }

    private static PageFiles madePage(String version) throws Exception {
        return S3Package2HugoPost.writePageFiles("aspose", "imaging", version, "2026-12-10T08:00:00+00:00", files(version));
    }

    private static List<S3Object> files(String version) {
        List<S3Object> list = new ArrayList<S3Object>();
        for (String end : new String[] {"-javadoc.jar", "-jdk18.jar", "-jdk18.jar.md5", ".pom"}) {
            list.add(S3Object.builder().key("java/repo/com/aspose/aspose-imaging/" + version + "/aspose-imaging-" + version + end)
                    .size(2048L).lastModified(Instant.parse("2026-12-10T08:00:00Z")).build());
        }
        return list;
    }

    private static void assertRefused(String because, String[] args, String storage, String dryRun) {
        try {
            S3Package2HugoPost.readInputs(args, storage, dryRun);
        } catch (RedStop stop) {
            assertTrue(stop.getMessage(), stop.getMessage().startsWith("REFUSED: ") && stop.getMessage().contains(because));
            return;
        }
        fail("must be refused: " + Arrays.toString(args) + " storage=" + storage + " dryRun=" + dryRun);
    }

    private String printed() {
        return new String(printed.toByteArray(), StandardCharsets.UTF_8);
    }

    private List<String> log() {
        return Arrays.asList(printed().split("\r?\n"));
    }

    private static String repeat(char c, int times) {
        char[] all = new char[times];
        Arrays.fill(all, c);
        return new String(all);
    }

    /** A bare repository standing in for the site, with a branch "stage" holding the given files. */
    private Path newSite(String... pathsAndTexts) throws Exception {
        File bare = folder.newFolder();
        Git.init().setBare(true).setInitialBranch("stage").setDirectory(bare).call().close();
        File work = folder.newFolder();
        try (Git git = Git.init().setInitialBranch("stage").setDirectory(work).call()) {
            for (int i = 0; i < pathsAndTexts.length; i += 2) {
                write(work.toPath(), pathsAndTexts[i], pathsAndTexts[i + 1]);
            }
            commitAndPush(git, bare.toPath());
        }
        return bare.toPath();
    }

    private Git cloneOf(Path bare) throws Exception {
        return Git.cloneRepository().setURI(bare.toUri().toString()).setBranch("stage").setDirectory(folder.newFolder()).call();
    }

    /** Another run's save; unchecked, so it can be used inside the wait between two attempts. */
    private ObjectId commitTo(Path bare, String path, String text) {
        try (Git git = cloneOf(bare)) {
            write(git.getRepository().getWorkTree().toPath(), path, text);
            commitAndPush(git, bare);
            return head(bare);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    private static void commitAndPush(Git git, Path bare) throws Exception {
        git.add().addFilepattern(".").call();
        git.commit().setMessage("test").call();
        assertTrue(S3Package2HugoPost.allLanded(git.push().setRemote(bare.toUri().toString()).setRefSpecs(new RefSpec("stage:stage")).call()));
    }

    /** What the server does while another save is running: the branch is locked and every push to it is refused. */
    private static File lockBranch(Path bare) throws IOException {
        File lock = bare.resolve("refs/heads/stage.lock").toFile();
        assertTrue(lock.createNewFile());
        return lock;
    }

    private static void write(Path root, String path, String text) throws IOException {
        Files.createDirectories(root.resolve(path).getParent());
        Files.write(root.resolve(path), text.getBytes(StandardCharsets.UTF_8));
    }

    private static ObjectId head(Path bare) {
        try (Git git = Git.open(bare.toFile())) {
            return git.getRepository().resolve("refs/heads/stage");
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    private static ObjectId parentOfHead(Path bare) throws IOException {
        try (Git git = Git.open(bare.toFile())) {
            return git.getRepository().resolve("refs/heads/stage^");
        }
    }

    private static List<String> filesOfHead(Path bare) throws IOException {
        List<String> names = new ArrayList<String>();
        try (Git git = Git.open(bare.toFile()); DiffFormatter diff = new DiffFormatter(DisabledOutputStream.INSTANCE)) {
            diff.setRepository(git.getRepository());
            for (DiffEntry entry : diff.scan(git.getRepository().resolve("refs/heads/stage^"), git.getRepository().resolve("refs/heads/stage"))) {
                names.add(entry.getNewPath());
            }
        }
        return names;
    }

    private static String read(Path bare, String path) throws IOException {
        try (Git git = Git.open(bare.toFile()); RevWalk walk = new RevWalk(git.getRepository())) {
            Repository repository = git.getRepository();
            RevCommit commit = walk.parseCommit(repository.resolve("refs/heads/stage"));
            try (TreeWalk tree = TreeWalk.forPath(repository, path, commit.getTree())) {
                assertNotNull(path + " is not in the branch", tree);
                return new String(repository.open(tree.getObjectId(0)).getBytes(), StandardCharsets.UTF_8);
            }
        }
    }
}
