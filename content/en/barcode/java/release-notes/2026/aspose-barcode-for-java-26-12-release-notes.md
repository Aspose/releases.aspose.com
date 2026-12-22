---
id: "aspose-barcode-for-java-26-12-release-notes"
slug: "aspose-barcode-for-java-26-12-release-notes"
linktitle: "Aspose.BarCode for Java 26.12 Release Notes"
title: "Aspose.BarCode for Java 26.12 Release Notes"
weight: 8000
description: "Aspose.BarCode for Java 26.12 Release Notes – the latest updates and fixes."
type: "repository"
layout: "release"
hideChildren: false
toc: false
family_listing_page_title: "Aspose.BarCode for Java 26.12 Release Notes"
menuItemWithNoContent: false
---

{{% alert color="primary" %}}

This page contains release notes information
for [Aspose.BarCode for Java 26.12](https://releases.aspose.com/barcode/java/26-12/).

{{% /alert %}}
### All Changes

| Key              | Summary                                                                         | Category    |
|------------------|---------------------------------------------------------------------------------|-------------|
| BARCODENET-39667 | Implement ISO/IEC 15415 quality calculation for QR Code                         | Task        |
| BARCODEJAVA-2501 | Remove com.aspose.barcode.generation.StringAlignment from public API            | Enhancement |
| BARCODEJAVA-2526 | Migrate ECIEncodings to Native Java Enum                                        | Enhancement |
| BARCODEJAVA-2527 | Migrate HIBCPASDataLocation to Native Java Enum                                 | Enhancement |
| BARCODEJAVA-2528 | Migrate HIBCPASDataType to Native Java Enum                                     | Enhancement |
| BARCODEJAVA-2538 | Remove Redundant Porter-Generated Rename_Namesake Suffixes from Public Java API | Enhancement |
| BARCODEJAVA-2539 | Fix Mailmark Class Property Naming in Public Java API                           | Enhancement |
| BARCODEJAVA-2555 | Customize public API and remove redundant members                               | Enhancement |
| BARCODEJAVA-2570 | Replace public fields with getters/setters in Iso15415Quality                   | Enhancement |

### Public API changes

#### ISO/IEC 15415 quality calculation for QR Code

Aspose.BarCode for Java 26.12 adds ISO/IEC 15415 quality calculation for QR Code during recognition. The results include an overall quality grade and individual grades for evaluating symbol quality.

Set `BarcodeSettings.setCalculateSymbolQuality(true)` to enable the calculation. Access the results through `BarCodeResult.getIsoSymbolQuality().getTwoDimensional()`, which returns an `Iso15415Quality` object.

The `getGrade()` method provides the overall quality grade from 0 (lowest) to 4 (highest). Individual grades are available through `getDecode()`, `getSymbolContrast()`, `getModulation()`, `getFixedPatternDamage()`, `getGridNonuniformity()`, `getAxialNonuniformity()`, `getUnusedErrorCorrection()`, `getPrintGrowthX()`, and `getPrintGrowthY()`. The `getDetailedGrades()` method returns a `Map<String, Double>` containing additional check names and their grades, including symbology-specific checks.

All new APIs belong to the `com.aspose.barcode.barcoderecognition` package.

**Example**

The following example reads QR Codes from qr-codes.png and prints the available ISO/IEC 15415 quality grades.

```java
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
```

The following APIs have been added to expose the ISO/IEC 15415 quality results:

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

#### ECIEncodings migrated to a native Java enum

`com.aspose.barcode.generation.ECIEncodings` is now a native Java enum. All methods that accepted an ECI encoding as `int` now accept an `ECIEncodings` value, and the corresponding getters return `ECIEncodings`. To convert an integer value to an enum constant, use `ECIEncodings.fromValue(int)`. To get the integer value, use `getValue()`.

The following APIs have been added:

- Added method com.aspose.barcode.generation.ECIEncodings.values()
- Added method com.aspose.barcode.generation.ECIEncodings.valueOf(String)
- Added method com.aspose.barcode.generation.ECIEncodings.getValue()
- Added method com.aspose.barcode.generation.ECIEncodings.fromValue(int)

The following APIs have been changed:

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

#### HIBCPASDataLocation and HIBCPASDataType migrated to native Java enums

`com.aspose.barcode.complexbarcode.HIBCPASDataLocation` and `com.aspose.barcode.complexbarcode.HIBCPASDataType` are now native Java enums. Methods that accepted these values as `int` now accept the corresponding enum, and the corresponding getters return the enum. To convert an integer value to an enum constant, use `fromValue(int)`. To get the integer value, use `getValue()`.

The following APIs have been added:

- Added method com.aspose.barcode.complexbarcode.HIBCPASDataLocation.values()
- Added method com.aspose.barcode.complexbarcode.HIBCPASDataLocation.valueOf(String)
- Added method com.aspose.barcode.complexbarcode.HIBCPASDataLocation.getValue()
- Added method com.aspose.barcode.complexbarcode.HIBCPASDataLocation.fromValue(int)
- Added method com.aspose.barcode.complexbarcode.HIBCPASDataType.values()
- Added method com.aspose.barcode.complexbarcode.HIBCPASDataType.valueOf(String)
- Added method com.aspose.barcode.complexbarcode.HIBCPASDataType.getValue()
- Added method com.aspose.barcode.complexbarcode.HIBCPASDataType.fromValue(int)

The following APIs have been changed:

- Changed method com.aspose.barcode.complexbarcode.HIBCPASCodetext.setDataLocation(int) to setDataLocation(HIBCPASDataLocation)
- Changed method com.aspose.barcode.complexbarcode.HIBCPASCodetext.addRecord(int, String) to addRecord(HIBCPASDataType, String)
- Changed constructor com.aspose.barcode.complexbarcode.HIBCPASRecord(int, String) to HIBCPASRecord(HIBCPASDataType, String)
- Changed method com.aspose.barcode.complexbarcode.HIBCPASRecord.setDataType(int) to setDataType(HIBCPASDataType)
- Changed return type of method com.aspose.barcode.complexbarcode.HIBCPASCodetext.getDataLocation() from int to HIBCPASDataLocation
- Changed return type of method com.aspose.barcode.complexbarcode.HIBCPASRecord.getDataType() from int to HIBCPASDataType

#### Mailmark class property naming

The mail class property of Mailmark codetext classes is now available through `getMailClass()` and `setMailClass(String)`. The previous accessors are marked as deprecated. Use the new methods instead.

The following APIs have been added:

- Added method com.aspose.barcode.complexbarcode.MailmarkCodetext.getMailClass()
- Added method com.aspose.barcode.complexbarcode.MailmarkCodetext.setMailClass(String)
- Added method com.aspose.barcode.complexbarcode.Mailmark2DCodetext.getMailClass()
- Added method com.aspose.barcode.complexbarcode.Mailmark2DCodetext.setMailClass(String)

The following APIs have been deprecated:

- Deprecated method com.aspose.barcode.complexbarcode.MailmarkCodetext.getClass_(), use `getMailClass()` instead
- Deprecated method com.aspose.barcode.complexbarcode.MailmarkCodetext.setClass(String), use `setMailClass(String)` instead
- Deprecated method com.aspose.barcode.complexbarcode.Mailmark2DCodetext.getclass(), use `getMailClass()` instead
- Deprecated method com.aspose.barcode.complexbarcode.Mailmark2DCodetext.setclass(String), use `setMailClass(String)` instead

#### Removed redundant members from the public API

The following redundant members have been removed from the public API:

- Removed enum com.aspose.barcode.generation.StringAlignment
- Removed method com.aspose.barcode.complexbarcode.GS1Codetext.getBarcodeType_Rename_Namesake() (use `getBarcodeType()` instead)
- Removed method com.aspose.barcode.complexbarcode.GS1DigitalLink.getBarcodeType_Rename_Namesake() (use `getBarcodeType()` instead)
- Removed constructor com.aspose.barcode.barcoderecognition.IsoSymbolQuality()
- Removed method com.aspose.barcode.barcoderecognition.Quadrangle.clone()