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

This page contains release notes information for [Aspose.BarCode for Android via Java 26.12](https://releases.aspose.com/barcode/androidjava/new-releases/aspose.barcode-for-android-via-java-26.12/).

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

This release includes breaking changes. Recompile applications and dependent libraries that use the changed APIs against Aspose.BarCode for Android via Java 26.12. Replacing the AAR alone can cause a `NoSuchMethodError`, for example when calling `QrParameters.setECIEncoding` or `HIBCPASCodetext.getRecords`.

If your code stores ECI or HIBC PAS values as integers, use `fromValue(int)` when calling the new API and `getValue()` when writing an integer. The existing numeric values are unchanged. Use the named constants directly where possible.

### ISO/IEC 15415 quality calculation for QR Code

Aspose.BarCode for Android via Java 26.12 adds ISO/IEC 15415 quality calculation for QR Code during recognition. The results include an overall quality grade and individual grades for evaluating symbol quality.

Set `BarcodeSettings.setCalculateSymbolQuality(true)` to enable the calculation. Access the results through `BarCodeResult.getIsoSymbolQuality().getTwoDimensional()`, which returns an `Iso15415Quality` object.

The `getGrade()` method provides the overall quality grade from 0 (lowest) to 4 (highest). Individual grades are available through `getDecode()`, `getSymbolContrast()`, `getModulation()`, `getFixedPatternDamage()`, `getGridNonuniformity()`, `getAxialNonuniformity()`, `getUnusedErrorCorrection()`, `getPrintGrowthX()`, and `getPrintGrowthY()`. The `getDetailedGrades()` method returns a `Map<String, Double>` containing additional check names and their grades, including symbology-specific checks.

The new QR Code quality APIs are in the `com.aspose.barcode.barcoderecognition` package.

**Example**

The following example reads QR Codes from `qr-codes.png` and prints the available ISO/IEC 15415 quality grades.

~~~ java
import com.aspose.barcode.barcoderecognition.*;
import java.util.Map;

public class Iso15415QualityExample {
    public static void main(String[] args) {
        BarCodeReader reader = new BarCodeReader(
            "qr-codes.png",
            DecodeType.QR
        );

        reader.getBarcodeSettings().setCalculateSymbolQuality(true);

        for (BarCodeResult result : reader.readBarCodes()) {
            System.out.println("Barcode: " + result.getCodeText());

            Iso15415Quality quality =
                result.getIsoSymbolQuality() == null
                    ? null
                    : result.getIsoSymbolQuality().getTwoDimensional();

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

The following methods in `com.aspose.barcode.component` also use `ECIEncodings` instead of `int`.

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

Following the migration of `ECIEncodings` from integer constants to a native Java enum, the XML serialization format for certain ECI encoding values has changed.

XML configuration files generated by Aspose.BarCode for Android via Java 26.11 may require an update before they can be imported using `BarcodeGenerator.importFromXml()` in version 26.12.

The following barcode symbologies are affected:

- QR
- Aztec
- PDF417
- DotCode

The following ECI encoding values are affected:

- `ECIEncodings.GB2312`
- `ECIEncodings.GBK`
- `ECIEncodings.UTF16LE`
- `ECIEncodings.UTF32BE`
- `ECIEncodings.UTF32LE`
- `ECIEncodings.INVARIANT`
- `ECIEncodings.BINARY`

In version 26.11, these ECI encoding values were serialized as numeric values.

Example of the previous XML format:

~~~ xml
<ECIEncoding>31</ECIEncoding>
~~~

Starting with version 26.12, the corresponding enum constant names are expected during XML deserialization.

Importing an existing XML configuration containing these numeric values may result in an `IllegalArgumentException` with a `No enum constant` error.

The same compatibility issue applies to the `Pdf417MacroECIEncoding` parameter.

**Migration instructions**

Applications using previously exported XML configurations should update the affected XML files by replacing numeric ECI encoding values with their corresponding `ECIEncodings` enum constant names.

The corresponding enum constant name can be obtained using the following Java code:

~~~ java
String encodingName = ECIEncodings.fromValue(31).name();
~~~

Alternatively, the affected XML configuration files can be regenerated using Aspose.BarCode for Android via Java 26.12.

XML configuration files generated by version 26.12 are fully compatible with the updated ECI encoding serialization format.

### HIBCPASDataLocation and HIBCPASDataType migrated to native Java enums

`com.aspose.barcode.complexbarcode.HIBCPASDataLocation` and `com.aspose.barcode.complexbarcode.HIBCPASDataType` are now native Java enums. Methods that accepted these values as `int` now accept the corresponding enum, and the corresponding getters return the enum. To convert an integer value to an enum constant, use `fromValue(int)`. To get the integer value, use `getValue()`.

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

The mail class property of Mailmark codetext classes is now available through `getMailClass()` and `setMailClass(String)`. The previous accessors are marked as deprecated. Use the new methods instead.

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