---
id: "aspose-psd-for-java-26-12-release-notes"
slug: "aspose-psd-for-java-26-12-release-notes"
linktitle: "Aspose.PSD for Java 26.12 - Release Notes"
title: "Aspose.PSD for Java 26.12 - Release Notes"
weight: 100
description: "Aspose.PSD for Java 26.12 - Release Notes – the latest updates and fixes."
type: "repository"
layout: "release"
hideChildren: false
toc: false
family_listing_page_title: "Aspose.PSD for Java 26.12 - Release Notes"
menuItemWithNoContent: false
---

{{% alert color="primary" %}} This page contains release notes for [Aspose.PSD for Java 26.12(https://releases.aspose.com/psd/java/26-12/) {{% /alert %}}


| **Key**     | **Summary**                                                                        | **Category** |
|:------------|:-----------------------------------------------------------------------------------|:-------------|
| PSDJAVA-904 | Implement rendering functionality for Emboss smart filter.| Feature      |
| PSDJAVA-905 | Add support for Contour element for Bevel&Emboss effect.| Feature      |
| PSDJAVA-906 | Add support for Texture element for Bevel&Emboss effect.| Feature          |
| PSDJAVA-907 | Add cancellation token support to the Load and Save Options.| Feature          |
| PSDJAVA-908 | The specified combination of color mode and compression method are not supported.| Bug          |

## **Public API Changes**

# **Added APIs:**

- M:com.aspose.psd.ImageOptionsBase.getCancelToken
- M:com.aspose.psd.ImageOptionsBase.setCancelToken(com.aspose.psd.CancelToken)
- M:com.aspose.psd.LoadOptions.getCancelToken
- M:com.aspose.psd.LoadOptions.setCancelToken(com.aspose.psd.CancelToken)
- T:com.aspose.psd.CancelToken 
- M:com.aspose.psd.CancelToken.#ctor 
- M:com.aspose.psd.CancelToken.isCancellationRequested 
- M:com.aspose.psd.CancelToken.cancel 
- M:com.aspose.psd.CancelToken.getCancelEnvironment 
- M:com.aspose.psd.CancelToken.setCancelEnvironment(java.lang.String)
- M:com.aspose.psd.CancelToken.throwIfCancellationRequested 
- T:com.aspose.psd.coreexceptions.CancelRequestedException 
- M:com.aspose.psd.coreexceptions.CancelRequestedException.#ctor(java.lang.String)
- M:com.aspose.psd.coreexceptions.CancelRequestedException.#ctor(java.lang.String,java.lang.RuntimeException)

# **Removed APIs:**

- None

## **Usage examples:**

**PSDJAVA-904. Implement rendering functionality for Emboss smart filter.**

{{< highlight java >}}

    String sourceFile = "src/main/resources/no_filter.psd";
    String outputFile = "src/main/resources/output_no_filter.png";

    PsdLoadOptions psdLoadOptions = new PsdLoadOptions();
    psdLoadOptions.setLoadEffectsResource(true);
    try (var image = (PsdImage) Image.load(sourceFile, psdLoadOptions)) {
        SmartObjectLayer smartObj = (SmartObjectLayer) image.getLayers()[1];

        EmbossSmartFilter emboss = new EmbossSmartFilter();
        emboss.setAngle(45);
        emboss.setHeight(2);
        emboss.setAmount(70);

        emboss.apply(smartObj);
        smartObj.getSmartFilters().updateResourceValues();
        smartObj.updateModifiedContent();


        PngOptions pngOptions = new PngOptions();
        pngOptions.setColorType(PngColorType.TruecolorWithAlpha);
        image.save(outputFile, pngOptions);
    }

{{< /highlight >}}

**PSDJAVA-905. Add support for Contour element for Bevel&Emboss effect.**

{{< highlight java >}}

    String sourceFile = "src/main/resources/file_ringdouble.psd";
    String outputFilePng = "src/main/resources/output_ringdouble.png";

    PsdLoadOptions psdLoadOptions = new PsdLoadOptions();
    psdLoadOptions.setLoadEffectsResource(true);
    try (var psdImage = (PsdImage) Image.load(sourceFile, psdLoadOptions)) {
        PngOptions pngOptions = new PngOptions();
        pngOptions.setColorType(PngColorType.TruecolorWithAlpha);
        psdImage.save(outputFilePng, pngOptions);
    }

{{< /highlight >}}

**PSDJAVA-906. Add support for Texture element for Bevel&Emboss effect.**

{{< highlight java >}}

    String sourceFile = "src/main/resources/file.psd";
    String outputFilePng = "src/main/resources/output.png";

    PsdLoadOptions psdLoadOptions = new PsdLoadOptions();
    psdLoadOptions.setLoadEffectsResource(true);
    try (var psdImage = (PsdImage) Image.load(sourceFile, psdLoadOptions)) {
        PngOptions pngOptions = new PngOptions();
        pngOptions.setColorType(PngColorType.TruecolorWithAlpha);
        psdImage.save(outputFilePng, pngOptions);
    }

{{< /highlight >}}

**PSDJAVA-907. Add cancellation token support to the Load and Save Options.**

{{< highlight java >}}

    public static void loadCancelToken() throws Exception {
        try (TestFiles files = new TestFiles()) {
            Path source = files.extractSource();
            CancelToken token = new CancelToken();
            PsdLoadOptions options = new PsdLoadOptions();
            options.setCancelToken(token);

            assertCancellation(token, 0, "Loading", () -> {
                try (PsdImage image = (PsdImage) Image.load(source.toString(), options)) {
                    // A successful load must fail the test, even if close() also fails.
                    throw new AssertionError("Loading completed without cancellation");
                }
            });
        }
    }

    public static void saveCancelToken() throws Exception {
        try (TestFiles files = new TestFiles()) {
            Path source = files.extractSource();
            Path output = files.dir.resolve("PRUEBA_PSB_COMPRESSED" + "_out.psb");

            // Loading is setup. Its exceptions must never count as a cancelled save.
            try (PsdImage image = (PsdImage) Image.load(source.toString())) {
                CancelToken token = new CancelToken();
                PsdOptions options = new PsdOptions();
                options.setPsdVersion(PsdVersion.Psb);
                options.setCancelToken(token);

                assertCancellation(token, 1000, "Saving/Export",
                        () -> image.save(output.toString(), options));
            }
        }
    }

    @FunctionalInterface
    private interface Operation {
        void run() throws Exception;
    }

    private static void assertCancellation(CancelToken token, long delayMs,
                                           String expectedMessage, Operation operation)
            throws InterruptedException, ExecutionException {
        var scheduler = Executors.newSingleThreadScheduledExecutor();
        try {
            System.out.println("Starting " + expectedMessage);
            var cancellation = scheduler.schedule(() -> {
                System.out.println("Cancelling " + expectedMessage);
                token.cancel();
            }, delayMs, TimeUnit.MILLISECONDS);

            try {
                operation.run();
            } catch (Exception e) {
                CancelRequestedException ex = findCancelRequestedException(e);
                if (ex == null) {
                    throw new AssertionError("Expected CancelRequestedException for " + expectedMessage, e);
                }
                if (ex.getMessage() == null || !ex.getMessage().contains(expectedMessage)) {
                    throw new AssertionError("Expected '" + expectedMessage + "' in: " + ex.getMessage(), e);
                }
                cancellation.get();
                System.out.println("OK: " + ex.getMessage());
                return;
            }
            throw new AssertionError(expectedMessage + " completed without cancellation");
        } finally {
            scheduler.shutdownNow();
        }
    }

    public static CancelRequestedException findCancelRequestedException(Throwable ex) {
        while (ex != null) {
            if (ex instanceof CancelRequestedException) {
                return (CancelRequestedException) ex;
            }
            ex = ex.getCause();
        }
        return null;
    }

    // Only delete files in this test's private directory, never in src/main/resources.
    private static final class TestFiles implements AutoCloseable {
        final Path dir;

        TestFiles() throws IOException {
            dir = Files.createTempDirectory("psb-cancel-");
        }

        Path extractSource() throws IOException {
            extractZip(Path.of("src/main/resources", "PRUEBA_PSB_COMPRESSED" + ".zip"), dir);
            Path source = dir.resolve("PRUEBA_PSB_COMPRESSED" + ".psb");
            if (!Files.isRegularFile(source)) {
                throw new IOException("Missing " + source.getFileName() + " in " + Path.of("src/main/resources", "PRUEBA_PSB_COMPRESSED" + ".zip"));
            }
            return source;
        }

        @Override
        public void close() throws IOException {
            try (var paths = Files.walk(dir)) {
                for (Path path : paths.sorted(Comparator.reverseOrder()).toArray(Path[]::new)) {
                    Files.deleteIfExists(path);
                }
            }
        }
    }

    private static void extractZip(Path zipFile, Path destination) throws IOException {
        try (ZipInputStream zis = new ZipInputStream(Files.newInputStream(zipFile))) {
            ZipEntry entry;
            while ((entry = zis.getNextEntry()) != null) {
                Path target = destination.resolve(entry.getName()).normalize();
                if (!target.startsWith(destination.normalize())) {
                    throw new IOException("Invalid ZIP entry: " + entry.getName());
                }
                if (entry.isDirectory()) {
                    Files.createDirectories(target);
                } else {
                    Files.createDirectories(target.getParent());
                    Files.copy(zis, target, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                }
                zis.closeEntry();
            }
        }
    }

{{< /highlight >}}

**PSDJAVA-908. The specified combination of color mode and compression method are not supported.**

{{< highlight java >}}

    var bits = new short[]
            {
                8,
                16
            };

    for (var bit : bits) {
        String sourceFile = "src/main/resources/0479pr-1Color-" + bit + "bit.psd";
        String outputFile = "src/main/resources/output_PSDNET1899_" + bit + "bit.png";
        String outputFilePsd = "src/main/resources/output_PSDNET1899_" + bit + "bit.psd";

        // Test loading and saving with default options
        try (Image image = Image.load(sourceFile)) {
            PngOptions pngOptions = new PngOptions();
            pngOptions.setColorType(PngColorType.TruecolorWithAlpha);
            // Conversion to Png
            image.save(outputFile, pngOptions);

            PsdOptions psdOptions = new PsdOptions();
            psdOptions.setColorMode(ColorModes.Rgb);
            psdOptions.setChannelBitsCount(bit);
            // Conversion to PSD with RGB mode
            image.save(outputFilePsd, psdOptions);
        }
    }

{{< /highlight >}}
