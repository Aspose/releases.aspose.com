---
id: "aspose-barcode-for-android-via-java-26-12-release-notes"
slug: "aspose-barcode-for-android-via-java-26-12-release-notes"
linktitle: "Aspose.BarCode for Android via Java 26.12"
title: "Aspose.BarCode for Android via Java 26.12"
weight: 800
description: "Aspose.BarCode for Android via Java 26.12 – the latest updates and fixes."
type: "repository"
layout: "release"
hideChildren: false
toc: false
family_listing_page_title: "Aspose.BarCode for Android via Java 26.12"
menuItemWithNoContent: false
---

{{% alert color="primary" %}} 

This page lists the changes in [Aspose.BarCode for Android via Java 26.12](https://releases.aspose.com/barcode/androidjava/new-releases/aspose.barcode-for-android-via-java-26.12/).

{{% /alert %}} 
## All Changes

- **BARCODENET-39667** - Implement ISO/IEC 15415 quality calculation for QR Code *(Task)*
- **BARCODEJAVA-2501** - Remove com.aspose.barcode.generation.StringAlignment from public API *(Enhancement)*
- **BARCODEJAVA-2526** - Migrate ECIEncodings to Native Java Enum *(Enhancement)*
- **BARCODEJAVA-2527** - Migrate HIBCPASDataLocation to Native Java Enum *(Enhancement)*
- **BARCODEJAVA-2528** - Migrate HIBCPASDataType to Native Java Enum *(Enhancement)*
- **BARCODEJAVA-2538** - Remove Redundant Porter-Generated Rename_Namesake Suffixes from Public Java API *(Enhancement)*
- **BARCODEJAVA-2539** - Fix Mailmark Class Property Naming in Public Java API *(Enhancement)*
- **BARCODEJAVA-2555** - Customize public API and remove redundant members *(Enhancement)*
- **BARCODEJAVA-2570** - Replace public fields with getters/setters in Iso15415Quality *(Enhancement)*

## Public API changes

### Upgrading from 26.11

Recompile applications and dependent libraries that use the changed APIs against Aspose.BarCode for Android via Java 26.12. Replacing the AAR alone can cause a `NoSuchMethodError` when calling methods such as `QrParameters.setECIEncoding` or `HIBCPASCodetext.getRecords`. The Android AAR now exposes `com.aspose.barcode.generation.CMYKColor` under its documented name. This changes the binary signatures of the getters and setters for `CMYKBarColor`, `CMYKBackColor`, `CMYKCodetextColor`, `CMYKCaptionAboveColor`, and `CMYKCaptionBelowColor` in `PdfParameters`.

If your code stores ECI or HIBC PAS values as integers, use `fromValue(int)` to convert them to enum constants and `getValue()` to convert them back. The numeric values are unchanged. Use `getValue()` instead of `ordinal()` when saving these values.

### ISO/IEC 15415 quality calculation for QR Code

Aspose.BarCode for Android via Java 26.12 can calculate ISO/IEC 15415 quality grades for QR Codes during recognition. The results include an overall grade and grades for individual quality checks.

Call `reader.getBarcodeSettings().setCalculateSymbolQuality(true)` before reading barcodes. For each `BarCodeResult`, check whether `getIsoSymbolQuality()` returns a non-null result. Its `getTwoDimensional()` method returns an `Iso15415Quality` object when a 2D quality assessment is available.

The `getGrade()` method provides the overall quality grade from 0 (lowest) to 4 (highest). Individual grades are available through `getDecode()`, `getSymbolContrast()`, `getModulation()`, `getFixedPatternDamage()`, `getGridNonuniformity()`, `getAxialNonuniformity()`, `getUnusedErrorCorrection()`, `getPrintGrowthX()`, and `getPrintGrowthY()`. The `getDetailedGrades()` method returns a `Map<String, Double>` containing additional check names and their grades, including symbology-specific checks.

The new QR Code quality APIs are in the `com.aspose.barcode.barcoderecognition` package.

**Example**

The following example reads QR Codes and prints their ISO/IEC 15415 quality grades. Pass the path to an image file that your Android app can read, such as `qr-codes.png`, to `printGrades`.

~~~ java
import com.aspose.barcode.barcoderecognition.*;
import java.util.Map;

public class Iso15415QualityExample {
    public static void printGrades(String imagePath) {
        BarCodeReader reader = new BarCodeReader(imagePath, DecodeType.QR);
        try {
            reader.getBarcodeSettings().setCalculateSymbolQuality(true);

            for (BarCodeResult result : reader.readBarCodes()) {
                System.out.println("Barcode: " + result.getCodeText());

                IsoSymbolQuality symbolQuality = result.getIsoSymbolQuality();
                Iso15415Quality quality = symbolQuality == null
                        ? null
                        : symbolQuality.getTwoDimensional();

                if (quality == null) {
                    System.out.println("No 2D quality result is available.");
                    continue;
                }

                System.out.println("Overall grade: " + quality.getGrade());
                System.out.println("Decode: " + quality.getDecode());
                System.out.println("Symbol contrast: " + quality.getSymbolContrast());
                System.out.println("Modulation: " + quality.getModulation());
                System.out.println("Fixed pattern damage: " + quality.getFixedPatternDamage());
                System.out.println("Grid nonuniformity: " + quality.getGridNonuniformity());
                System.out.println("Axial nonuniformity: " + quality.getAxialNonuniformity());
                System.out.println("Unused error correction: " + quality.getUnusedErrorCorrection());
                System.out.println("Horizontal print growth: " + quality.getPrintGrowthX());
                System.out.println("Vertical print growth: " + quality.getPrintGrowthY());

                for (Map.Entry<String, Double> grade : quality.getDetailedGrades().entrySet()) {
                    System.out.println(grade.getKey() + ": " + grade.getValue());
                }
            }
        } finally {
            reader.dispose();
        }
    }
}
~~~

**New quality APIs**

- Added method com.aspose.barcode.barcoderecognition.IsoSymbolQuality.getTwoDimensional()
- Added class com.aspose.barcode.barcoderecognition.Iso15415Quality
- Added method com.aspose.barcode.barcoderecognition.Iso15415Quality.getGrade()
- Added method com.aspose.barcode.barcoderecognition.Iso15415Quality.setGrade(double)
- Added method com.aspose.barcode.barcoderecognition.Iso15415Quality.getDecode()
- Added method com.aspose.barcode.barcoderecognition.Iso15415Quality.setDecode(double)
- Added method com.aspose.barcode.barcoderecognition.Iso15415Quality.getSymbolContrast()
- Added method com.aspose.barcode.barcoderecognition.Iso15415Quality.setSymbolContrast(double)
- Added method com.aspose.barcode.barcoderecognition.Iso15415Quality.getModulation()
- Added method com.aspose.barcode.barcoderecognition.Iso15415Quality.setModulation(double)
- Added method com.aspose.barcode.barcoderecognition.Iso15415Quality.getFixedPatternDamage()
- Added method com.aspose.barcode.barcoderecognition.Iso15415Quality.setFixedPatternDamage(double)
- Added method com.aspose.barcode.barcoderecognition.Iso15415Quality.getAxialNonuniformity()
- Added method com.aspose.barcode.barcoderecognition.Iso15415Quality.setAxialNonuniformity(double)
- Added method com.aspose.barcode.barcoderecognition.Iso15415Quality.getGridNonuniformity()
- Added method com.aspose.barcode.barcoderecognition.Iso15415Quality.setGridNonuniformity(double)
- Added method com.aspose.barcode.barcoderecognition.Iso15415Quality.getUnusedErrorCorrection()
- Added method com.aspose.barcode.barcoderecognition.Iso15415Quality.setUnusedErrorCorrection(double)
- Added method com.aspose.barcode.barcoderecognition.Iso15415Quality.getPrintGrowthX()
- Added method com.aspose.barcode.barcoderecognition.Iso15415Quality.setPrintGrowthX(double)
- Added method com.aspose.barcode.barcoderecognition.Iso15415Quality.getPrintGrowthY()
- Added method com.aspose.barcode.barcoderecognition.Iso15415Quality.setPrintGrowthY(double)
- Added method com.aspose.barcode.barcoderecognition.Iso15415Quality.getDetailedGrades()
- Removed method com.aspose.barcode.complexbarcode.GS1DigitalLink.getBarcodeType_Rename_Namesake() (use getBarcodeType() instead).

### ECIEncodings migrated to a native Java enum

`com.aspose.barcode.generation.ECIEncodings` is now a native Java enum. The methods listed below now use `ECIEncodings` in place of `int`. The signature of `HanXinExtCodetextBuilder.addECI(String, int)` is unchanged. It still accepts a numeric ECI assignment, such as `ECIEncodings.UTF8.getValue()`. To convert an integer value to an enum constant, use `ECIEncodings.fromValue(int)`. To get the integer value, use `getValue()`.

**Added methods**

- Added method com.aspose.barcode.generation.ECIEncodings.values()
- Added method com.aspose.barcode.generation.ECIEncodings.valueOf(String)
- Added method com.aspose.barcode.generation.ECIEncodings.getValue()
- Added method com.aspose.barcode.generation.ECIEncodings.fromValue(int)

**Changed signatures**

- Changed method com.aspose.barcode.complexbarcode.MaxiCodeCodetext.setECIEncoding(int) to setECIEncoding(ECIEncodings)
- Changed method com.aspose.barcode.generation.AztecParameters.setECIEncoding(int) to setECIEncoding(ECIEncodings)
- Changed method com.aspose.barcode.generation.DataMatrixParameters.setECIEncoding(int) to setECIEncoding(ECIEncodings)
- Changed method com.aspose.barcode.generation.DotCodeParameters.setECIEncoding(int) to setECIEncoding(ECIEncodings)
- Changed method com.aspose.barcode.generation.HanXinParameters.setECIEncoding(int) to setECIEncoding(ECIEncodings)
- Changed method com.aspose.barcode.generation.MaxiCodeParameters.setECIEncoding(int) to setECIEncoding(ECIEncodings)
- Changed method com.aspose.barcode.generation.Pdf417Parameters.setECIEncoding(int) to setECIEncoding(ECIEncodings)
- Changed method com.aspose.barcode.generation.Pdf417Parameters.setMacroPdf417ECIEncoding(int) to setMacroPdf417ECIEncoding(ECIEncodings)
- Changed method com.aspose.barcode.generation.QrParameters.setECIEncoding(int) to setECIEncoding(ECIEncodings)
- Changed method com.aspose.barcode.generation.ExtCodetextBuilder.addECICodetext(int, String) to addECICodetext(ECIEncodings, String)
- Changed method com.aspose.barcode.generation.DataMatrixExtCodetextBuilder.addECICodetextWithEncodeMode(int, DataMatrixEncodeMode, String) to addECICodetextWithEncodeMode(ECIEncodings, DataMatrixEncodeMode, String)
- Changed return type of method com.aspose.barcode.complexbarcode.MaxiCodeCodetext.getECIEncoding() from int to ECIEncodings
- Changed return type of method com.aspose.barcode.generation.AztecParameters.getECIEncoding() from int to ECIEncodings
- Changed return type of method com.aspose.barcode.generation.DataMatrixParameters.getECIEncoding() from int to ECIEncodings
- Changed return type of method com.aspose.barcode.generation.DotCodeParameters.getECIEncoding() from int to ECIEncodings
- Changed return type of method com.aspose.barcode.generation.HanXinParameters.getECIEncoding() from int to ECIEncodings
- Changed return type of method com.aspose.barcode.generation.MaxiCodeParameters.getECIEncoding() from int to ECIEncodings
- Changed return type of method com.aspose.barcode.generation.Pdf417Parameters.getECIEncoding() from int to ECIEncodings
- Changed return type of method com.aspose.barcode.generation.Pdf417Parameters.getMacroPdf417ECIEncoding() from int to ECIEncodings
- Changed return type of method com.aspose.barcode.generation.QrParameters.getECIEncoding() from int to ECIEncodings

The following UI methods in `com.aspose.barcode.component` now use `ECIEncodings` instead of `int`. The two `HanXinParametersUI` entries describe the Java source signatures. If the obfuscated Android AAR does not expose this class under its documented name, use `com.aspose.barcode.generation.HanXinParameters` to configure Han Xin encoding.

- Changed method com.aspose.barcode.component.AztecParametersUI.setECIEncoding(int) to setECIEncoding(ECIEncodings)
- Changed method com.aspose.barcode.component.DataMatrixParametersUI.setECIEncoding(int) to setECIEncoding(ECIEncodings)
- Changed method com.aspose.barcode.component.HanXinParametersUI.setECIEncoding(int) to setECIEncoding(ECIEncodings)
- Changed method com.aspose.barcode.component.Pdf417ParametersUI.setECIEncoding(int) to setECIEncoding(ECIEncodings)
- Changed method com.aspose.barcode.component.QrParametersUI.setECIEncoding(int) to setECIEncoding(ECIEncodings)
- Changed method com.aspose.barcode.component.Pdf417ParametersUI.setMacroPdf417ECIEncoding(int) to setMacroPdf417ECIEncoding(ECIEncodings)
- Changed return type of method com.aspose.barcode.component.AztecParametersUI.getECIEncoding() from int to ECIEncodings
- Changed return type of method com.aspose.barcode.component.DataMatrixParametersUI.getECIEncoding() from int to ECIEncodings
- Changed return type of method com.aspose.barcode.component.HanXinParametersUI.getECIEncoding() from int to ECIEncodings
- Changed return type of method com.aspose.barcode.component.Pdf417ParametersUI.getECIEncoding() from int to ECIEncodings
- Changed return type of method com.aspose.barcode.component.QrParametersUI.getECIEncoding() from int to ECIEncodings
- Changed return type of method com.aspose.barcode.component.Pdf417ParametersUI.getMacroPdf417ECIEncoding() from int to ECIEncodings

### XML serialization compatibility changes (BARCODEJAVA-2526)

**Breaking Change**

With the migration of `ECIEncodings` to a native Java enum, XML import now requires the exact enum constant name for each ECI encoding.

Before importing an XML configuration from version 26.11 with `BarcodeGenerator.importFromXml(String)` or `BarcodeGenerator.importFromXml(InputStream)` in 26.12, check the ECI values in the file.

In version 26.11, the following barcode symbologies could use numeric ECI values in exported XML.

- QR
- Aztec
- PDF417
- DotCode

Replace each of the following numeric values with the corresponding enum name, preserving capitalization.

- `29` → `GB2312`
- `31` → `GBK`
- `33` → `UTF16LE`
- `34` → `UTF32BE`
- `35` → `UTF32LE`
- `170` → `INVARIANT`
- `899` → `BINARY`

Use only the constant name in XML. Omit the `ECIEncodings.` prefix.

For example, a configuration exported by version 26.11 may contain the following element.

~~~ xml
<ECIEncoding>31</ECIEncoding>
~~~

In version 26.12, use `<ECIEncoding>GBK</ECIEncoding>` for this value.

Importing the numeric value `31` can cause an `IllegalArgumentException` with a `No enum constant` message.

The same rule applies to `Pdf417MacroECIEncoding`. The Data Matrix and Han Xin importers also require an exact enum name when an `ECIEncoding` element is present.

**Migration instructions**

Check `ECIEncoding` and `Pdf417MacroECIEncoding` elements in existing files. Replace numeric values using the list above. If a value is empty, recover the intended encoding from the original barcode settings.

Use `fromValue(int)` to look up the name for a known ECI number. The following expression returns `GBK`.

~~~ java
String encodingName = com.aspose.barcode.generation.ECIEncodings.fromValue(31).name();
~~~

Alternatively, recreate the barcode settings in Aspose.BarCode for Android via Java 26.12 and export them to a new XML file.

After importing the updated file, verify that the barcode settings use the intended ECI encoding.

### HIBCPASDataLocation and HIBCPASDataType migrated to native Java enums

`com.aspose.barcode.complexbarcode.HIBCPASDataLocation` and `com.aspose.barcode.complexbarcode.HIBCPASDataType` are now native Java enums. The methods and constructor listed below use the corresponding enum in place of `int`. Use `fromValue(int)` to look up an enum constant and `getValue()` to retrieve its numeric value.

**Added methods**

- Added method com.aspose.barcode.complexbarcode.HIBCPASDataLocation.values()
- Added method com.aspose.barcode.complexbarcode.HIBCPASDataLocation.valueOf(String)
- Added method com.aspose.barcode.complexbarcode.HIBCPASDataLocation.getValue()
- Added method com.aspose.barcode.complexbarcode.HIBCPASDataLocation.fromValue(int)
- Added method com.aspose.barcode.complexbarcode.HIBCPASDataType.values()
- Added method com.aspose.barcode.complexbarcode.HIBCPASDataType.valueOf(String)
- Added method com.aspose.barcode.complexbarcode.HIBCPASDataType.getValue()
- Added method com.aspose.barcode.complexbarcode.HIBCPASDataType.fromValue(int)

**Changed signatures**

- Changed method com.aspose.barcode.complexbarcode.HIBCPASCodetext.setDataLocation(int) to setDataLocation(HIBCPASDataLocation)
- Changed method com.aspose.barcode.complexbarcode.HIBCPASCodetext.addRecord(int, String) to addRecord(HIBCPASDataType, String)
- Changed constructor com.aspose.barcode.complexbarcode.HIBCPASRecord(int, String) to HIBCPASRecord(HIBCPASDataType, String)
- Changed method com.aspose.barcode.complexbarcode.HIBCPASRecord.setDataType(int) to setDataType(HIBCPASDataType)
- Changed return type of method com.aspose.barcode.complexbarcode.HIBCPASCodetext.getDataLocation() from int to HIBCPASDataLocation
- Changed return type of method com.aspose.barcode.complexbarcode.HIBCPASRecord.getDataType() from int to HIBCPASDataType

### HIBC PAS record list

`HIBCPASCodetext.getRecords()` now returns a standard Java list. Use `get(index)` to access a record by position.

- Changed return type of method com.aspose.barcode.complexbarcode.HIBCPASCodetext.getRecords() from the internal list type to `java.util.List<HIBCPASRecord>`

### Mailmark class property naming

Use `getMailClass()` and `setMailClass(String)` to read and set the mail class in `MailmarkCodetext` and `Mailmark2DCodetext`. The previous accessors are deprecated.

**Added methods**

- Added method com.aspose.barcode.complexbarcode.MailmarkCodetext.getMailClass()
- Added method com.aspose.barcode.complexbarcode.MailmarkCodetext.setMailClass(String)
- Added method com.aspose.barcode.complexbarcode.Mailmark2DCodetext.getMailClass()
- Added method com.aspose.barcode.complexbarcode.Mailmark2DCodetext.setMailClass(String)

**Deprecated methods**

- Deprecated method com.aspose.barcode.complexbarcode.MailmarkCodetext.getClass_(), use `getMailClass()` instead
- Deprecated method com.aspose.barcode.complexbarcode.MailmarkCodetext.setClass(String), use `setMailClass(String)` instead
- Deprecated method com.aspose.barcode.complexbarcode.Mailmark2DCodetext.getclass(), use `getMailClass()` instead
- Deprecated method com.aspose.barcode.complexbarcode.Mailmark2DCodetext.setclass(String), use `setMailClass(String)` instead

### Removed public API members

- Removed enum com.aspose.barcode.generation.StringAlignment. Use `TextAlignment` for caption and code text alignment.
- Removed method com.aspose.barcode.complexbarcode.GS1Codetext.getBarcodeType_Rename_Namesake() (use `getBarcodeType()` instead)
- Removed method com.aspose.barcode.barcoderecognition.Quadrangle.clone()