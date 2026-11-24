---
id: "aspose-barcode-for-android-via-java-26-11-release-notes"
slug: "aspose-barcode-for-android-via-java-26-11-release-notes"
linktitle: "Aspose.BarCode for Android via Java 26.11"
title: "Aspose.BarCode for Android via Java 26.11"
weight: 820
description: "Aspose.BarCode for Android via Java 26.11 – the latest updates and fixes."
type: "repository"
layout: "release"
hideChildren: false
toc: false
family_listing_page_title: "Aspose.BarCode for Android via Java 26.11"
menuItemWithNoContent: false
---

{{% alert color="primary" %}} 

This page contains release notes information for [Aspose.BarCode for Android via Java 26.11](https://releases.aspose.com/barcode/androidjava/new-releases/aspose.barcode-for-android-via-java-26.11/).

{{% /alert %}} 
## All Changes

| **Key** | **Summary** | **Category** |
| :--- | :--- | :--- |
| BARCODENET-39644 | Add ISO/IEC 15416 quality calculation for 1D barcodes | Task |

## Public API Changes

### ISO/IEC 15416 Quality Calculation for 1D Barcodes

Aspose.BarCode for Android via Java 26.11 introduces ISO/IEC 15416 quality calculation for 1D barcodes during recognition.

The new functionality enables users to evaluate the quality of recognized linear barcodes according to the ISO/IEC 15416 standard. The evaluation provides an overall quality grade and individual grades for different quality parameters.

To enable quality calculation, call `setCalculateSymbolQuality(true)` on the `BarcodeSettings` object returned by `reader.getBarcodeSettings()`.

The quality evaluation results can be accessed by calling `result.getIsoSymbolQuality()`, followed by `symbolQuality.getOneDimensional()`, which returns an `Iso15416Quality` object.

The overall quality grade is available through `getGrade()` and ranges from 0 (lowest) to 4 (highest).

The following quality parameters are available:

- **Decode** — indicates whether the barcode can be decoded using the reference decode algorithm.
- **Symbol Contrast** — evaluates the difference between maximum and minimum reflectance.
- **Minimum Reflectance** — checks whether the minimum reflectance is sufficiently low relative to the maximum reflectance.
- **Minimum Edge Contrast** — evaluates the smallest reflectance difference between adjacent bars and spaces.
- **Modulation** — evaluates the uniformity of edge contrast throughout the barcode.
- **Defects** — evaluates reflectance irregularities within bars and spaces.
- **Decodability** — evaluates the accuracy of bar and space widths.

Additional quality grades, including symbology-specific checks, are available through `getDetailedGrades()`, which returns a `Map<String, Double>` containing quality check names and their corresponding grades.

#### Example

The following example reads 1D barcodes from `barcodes.png` and prints the available ISO/IEC 15416 quality grades.

```java

@RunWith(AndroidJUnit4.class)
public class Iso15416QualityExample
{
    private static final String TAG = "Iso15416QualityTest";

    @Test
    public void recognizesThreeCode128BarcodesAndCalculatesQuality() throws IOException
    {
        Bitmap image;
        try (InputStream stream = InstrumentationRegistry.getInstrumentation()
                .getContext().getAssets().open("barcodes.png"))
        {
            image = BitmapFactory.decodeStream(stream);
        }
        assertNotNull("Unable to load barcodes.png from androidTest assets", image);

        try
        {
            BarCodeReader reader = new BarCodeReader(image, DecodeType.CODE_128);
            reader.getBarcodeSettings().setCalculateSymbolQuality(true);

            BarCodeResult[] results = reader.readBarCodes();
            assertNotNull("Barcode recognition returned null", results);
            assertEquals("Expected three Code 128 barcodes", 3, results.length);

            Set<String> expected = new HashSet<>(Arrays.asList(
                    "ASPOSE-001", "ASPOSE-002", "ASPOSE-003"));
            Set<String> actual = new HashSet<>();

            for (BarCodeResult result : results)
            {
                String codeText = result.getCodeText();
                Log.i(TAG, "Barcode: " + codeText);
                assertTrue("Unexpected or duplicated barcode: " + codeText,
                        expected.contains(codeText) && actual.add(codeText));

                IsoSymbolQuality symbolQuality = result.getIsoSymbolQuality();
                assertNotNull("ISO symbol quality is unavailable for " + codeText,
                        symbolQuality);

                Iso15416Quality quality = symbolQuality.getOneDimensional();
                assertNotNull("ISO/IEC 15416 quality is unavailable for " + codeText, quality);

                double grade = quality.getGrade();
                assertTrue("Overall grade out of range for " + codeText + ": " + grade, grade >= 0.0 && grade <= 4.0);

                Log.i(TAG, "Overall grade: " + grade);
                Log.i(TAG, "Decode: " + quality.getDecode());
                Log.i(TAG, "Symbol contrast: " + quality.getSymbolContrast());
                Log.i(TAG, "Minimum reflectance: " + quality.getMinimumReflectance());
                Log.i(TAG, "Minimum edge contrast: " + quality.getMinimumEdgeContrast());
                Log.i(TAG, "Modulation: " + quality.getModulation());
                Log.i(TAG, "Defects: " + quality.getDefects());
                Log.i(TAG, "Decodability: " + quality.getDecodability());

                Map<String, Double> detailedGrades = quality.getDetailedGrades();
                assertNotNull("Detailed grades are unavailable for " + codeText,
                        detailedGrades);
                for (Map.Entry<String, Double> entry : detailedGrades.entrySet())
                {
                    Log.i(TAG, entry.getKey() + ": " + entry.getValue());
                }
            }
            assertEquals("Missing expected Code 128 barcode(s)", expected, actual);
        }
        finally
        {
            image.recycle();
        }
    }
}

```

The following APIs have been added to enable the calculation and access its results:

- Added method `com.aspose.barcode.barcoderecognition.BarcodeSettings.setCalculateSymbolQuality(boolean)`
- Added method `com.aspose.barcode.barcoderecognition.BarcodeSettings.getCalculateSymbolQuality()`
- Added method `com.aspose.barcode.barcoderecognition.BarCodeResult.getIsoSymbolQuality()`
- Added class `com.aspose.barcode.barcoderecognition.IsoSymbolQuality`
- Added method `com.aspose.barcode.barcoderecognition.IsoSymbolQuality.getOneDimensional()`

The following APIs have been added to expose the quality grades:

- Added class `com.aspose.barcode.barcoderecognition.Iso15416Quality`
- Added method `com.aspose.barcode.barcoderecognition.Iso15416Quality.getGrade()`
- Added method `com.aspose.barcode.barcoderecognition.Iso15416Quality.getDecode()`
- Added method `com.aspose.barcode.barcoderecognition.Iso15416Quality.getSymbolContrast()`
- Added method `com.aspose.barcode.barcoderecognition.Iso15416Quality.getMinimumReflectance()`
- Added method `com.aspose.barcode.barcoderecognition.Iso15416Quality.getMinimumEdgeContrast()`
- Added method `com.aspose.barcode.barcoderecognition.Iso15416Quality.getModulation()`
- Added method `com.aspose.barcode.barcoderecognition.Iso15416Quality.getDefects()`
- Added method `com.aspose.barcode.barcoderecognition.Iso15416Quality.getDecodability()`
- Added method `com.aspose.barcode.barcoderecognition.Iso15416Quality.getDetailedGrades()`