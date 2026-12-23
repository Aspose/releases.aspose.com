---
id: "aspose-barcode-for-node-js-via-java-26-12-release-notes"
slug: "aspose-barcode-for-node-js-via-java-26-12-release-notes"
linktitle: "Aspose.BarCode for Node.js via Java 26.12"
title: "Aspose.BarCode for Node.js via Java 26.12"
weight: 800
description: "Aspose.BarCode for Node.js via Java 26.12 – ISO/IEC 15415 quality calculation for QR Code and Node.js support updates."
type: "repository"
layout: "release"
hideChildren: false
toc: false
family_listing_page_title: "Aspose.BarCode for Node.js via Java 26.12"
menuItemWithNoContent: false
---

{{% alert color="primary" %}}
This page contains release notes information for [Aspose.BarCode for Node.js via Java 26.12](https://releases.aspose.com/barcode/nodejs/new-releases/aspose.barcode-for-node.js-via-java-26.12/).
{{% /alert %}}

### Important Notice: Node.js 20 Is No Longer Supported

Starting with Aspose.BarCode for Node.js via Java 26.12, the minimum supported Node.js version is Node.js 22. Aspose.BarCode for Node.js via Java 26.11 was the last release to support Node.js 20.

This change is driven by security considerations, as Node.js 20 has reached its official end of life. Moving to a supported Node.js runtime helps improve the security, reliability, and maintainability of the product.

Users running Node.js 20 should upgrade to Node.js 22 or later before updating to Aspose.BarCode for Node.js via Java 26.12. Node.js 24 LTS or a newer supported LTS version is recommended for new deployments.

### All Changes

| Key              | Summary                                                                         | Category    |
|------------------|---------------------------------------------------------------------------------|-------------|
| BARCODENET-39667 | Implement ISO/IEC 15415 quality calculation for QR Code                         | Task        |
| BARCODEJAVA-2526 | Migrate ECIEncodings to Native Java Enum                                        | Enhancement |
| BARCODEJAVA-2538 | Remove Redundant Porter-Generated Rename_Namesake Suffixes from Public Java API | Enhancement |
| BARCODEJAVA-2539 | Fix Mailmark Class Property Naming in Public Java API                           | Enhancement |
| BARCODEJAVA-2555 | Customize public API and remove redundant members                               | Enhancement |
| BARCODEJAVA-2570 | Replace public fields with getters/setters in Iso15415Quality                   | Enhancement |
| BARCODEJS-802    | Migrate Aspose.BarCode for Node.js via Java from Node.js 20 to Node.js 22       | Enhancement |
| BARCODEJS-803    | Add HanXinModes enum to public API                                              | Bug         |

### Public API Changes

#### ISO/IEC 15415 Quality Calculation for QR Code

Aspose.BarCode for Node.js via Java 26.12 introduces ISO/IEC 15415 quality calculation for QR Code during recognition.

The new functionality enables users to evaluate the quality of recognized QR Code symbols according to the ISO/IEC 15415 standard. The evaluation provides an overall quality grade and individual grades for different quality parameters.

To enable quality calculation, call `setCalculateSymbolQuality(true)` on the `BarcodeSettings` object returned by `BarCodeReader.getBarcodeSettings()`.

The quality evaluation results can be accessed by calling `BarCodeResult.getIsoSymbolQuality()`, followed by `IsoSymbolQuality.getTwoDimensional()`, which returns an `Iso15415Quality` object.

The overall quality grade is available through `getGrade()` and ranges from 0 (lowest) to 4 (highest).

The following quality parameters are available:

- **Decode** - indicates whether the barcode can be decoded using the reference decode algorithm.
- **Symbol Contrast** - evaluates the difference between maximum and minimum reflectance.
- **Modulation** - evaluates variations in reflectance contrast between barcode modules.
- **Fixed Pattern Damage** - evaluates defects in the fixed patterns of the barcode.
- **Axial Nonuniformity** - evaluates differences in module spacing along the two axes.
- **Grid Nonuniformity** - evaluates deviations of module positions from the ideal grid.
- **Unused Error Correction** - evaluates the remaining error correction capacity.
- **Print Growth X** - evaluates horizontal print growth.
- **Print Growth Y** - evaluates vertical print growth.

Additional quality grades, including symbology-specific checks, are available through `getDetailedGrades()`, which returns a `Map<string, number>`.

**Example**

The following example demonstrates how to enable ISO/IEC 15415 quality calculation and retrieve quality grades for recognized QR Codes.

```javascript
const { asposebarcode } = require("aspose.barcode");
const { BarCodeReader, DecodeType } = asposebarcode.recognition;

function iso15415QualityExample() {
    const reader = new BarCodeReader(
        "qr-codes.png",
        null,
        DecodeType.QR
    );

    reader.getBarcodeSettings().setCalculateSymbolQuality(true);

    const results = reader.readBarCodes();

    for (const result of results) {
        console.log("Barcode:", result.getCodeText());

        const symbolQuality = result.getIsoSymbolQuality();

        if (symbolQuality == null) {
            console.log("No ISO symbol quality result is available.");
            continue;
        }

        const quality = symbolQuality.getTwoDimensional();

        if (quality == null) {
            console.log("No 2D quality result is available.");
            continue;
        }

        console.log("Overall grade:", quality.getGrade());
        console.log("Decode:", quality.getDecode());
        console.log("Symbol contrast:", quality.getSymbolContrast());
        console.log("Modulation:", quality.getModulation());
        console.log("Fixed pattern damage:", quality.getFixedPatternDamage());
        console.log("Axial nonuniformity:", quality.getAxialNonuniformity());
        console.log("Grid nonuniformity:", quality.getGridNonuniformity());
        console.log("Unused error correction:", quality.getUnusedErrorCorrection());
        console.log("Horizontal print growth:", quality.getPrintGrowthX());
        console.log("Vertical print growth:", quality.getPrintGrowthY());
        console.log("Detailed grades:", quality.getDetailedGrades());
    }
}

iso15415QualityExample();
```

#### Added Public APIs

The following APIs have been added to support ISO/IEC 15415 quality evaluation.

**IsoSymbolQuality**

- Added method `IsoSymbolQuality.getTwoDimensional()`

**Iso15415Quality**

- Added class `Iso15415Quality`
- Added method `Iso15415Quality.getGrade()`
- Added method `Iso15415Quality.setGrade(value)`
- Added method `Iso15415Quality.getDecode()`
- Added method `Iso15415Quality.setDecode(value)`
- Added method `Iso15415Quality.getSymbolContrast()`
- Added method `Iso15415Quality.setSymbolContrast(value)`
- Added method `Iso15415Quality.getModulation()`
- Added method `Iso15415Quality.setModulation(value)`
- Added method `Iso15415Quality.getFixedPatternDamage()`
- Added method `Iso15415Quality.setFixedPatternDamage(value)`
- Added method `Iso15415Quality.getAxialNonuniformity()`
- Added method `Iso15415Quality.setAxialNonuniformity(value)`
- Added method `Iso15415Quality.getGridNonuniformity()`
- Added method `Iso15415Quality.setGridNonuniformity(value)`
- Added method `Iso15415Quality.getUnusedErrorCorrection()`
- Added method `Iso15415Quality.setUnusedErrorCorrection(value)`
- Added method `Iso15415Quality.getPrintGrowthX()`
- Added method `Iso15415Quality.setPrintGrowthX(value)`
- Added method `Iso15415Quality.getPrintGrowthY()`
- Added method `Iso15415Quality.setPrintGrowthY(value)`
- Added method `Iso15415Quality.getDetailedGrades()`
- Added method `Iso15415Quality.setDetailedGrades(value)`

#### Mailmark Class Property Naming

The mail class property of the Mailmark codetext classes is now available through `getMailClass()` and `setMailClass(value)`. The previous accessors `getClass_()` and `setClass_(value)` are marked as deprecated. Use the new methods instead.

**MailmarkCodetext**

- Added method `MailmarkCodetext.getMailClass()`
- Added method `MailmarkCodetext.setMailClass(value)`
- Deprecated method `MailmarkCodetext.getClass_()`, use `getMailClass()` instead
- Deprecated method `MailmarkCodetext.setClass_(value)`, use `setMailClass(value)` instead

**Mailmark2DCodetext**

- Added method `Mailmark2DCodetext.getMailClass()`
- Added method `Mailmark2DCodetext.setMailClass(value)`
- Deprecated method `Mailmark2DCodetext.getClass_()`, use `getMailClass()` instead
- Deprecated method `Mailmark2DCodetext.setClass_(value)`, use `setMailClass(value)` instead

#### Rename_Namesake Suffix

The Node.js API is not changed by BARCODEJAVA-2538. The `GS1Codetext` and `GS1DigitalLink` classes provide the `getBarcodeType()` method, as in version 26.11.

#### HanXinModes Enum Added to the Public API

The `HanXinModes` enumeration, which represents the Han Xin Code encoding mode, is now part of the public API in the `asposebarcode.generation` namespace. It is recommended to use `AUTO` with ASCII / Chinese characters or `UNICODE` for Unicode characters.

The `HanXinParameters.setEncodeMode(value)` method still accepts members of the `HanXinEncodeMode` enumeration. The values of the two enumerations differ, so do not pass `HanXinModes` members to this method.

**HanXinModes**

- Added enum `HanXinModes`
- Added enum member `HanXinModes.AUTO` (0)
- Added enum member `HanXinModes.NUMERIC` (1)
- Added enum member `HanXinModes.TEXT` (2)
- Added enum member `HanXinModes.BINARY` (3)
- Added enum member `HanXinModes.COMMON_CHINESE_REGION_ONE` (4)
- Added enum member `HanXinModes.COMMON_CHINESE_REGION_TWO` (5)
- Added enum member `HanXinModes.GB_18030_TWO_BYTE` (6)
- Added enum member `HanXinModes.GB_18030_FOUR_BYTE` (7)
- Added enum member `HanXinModes.ECI` (8)
- Added enum member `HanXinModes.UNICODE` (9)
- Added enum member `HanXinModes.GS_1` (10)
- Added enum member `HanXinModes.URI` (11)

### XML serialization changes (BARCODEJAVA-2526)

`BarcodeGenerator.exportToXml(filePath)` now writes the following ECI encodings by name for QR, Aztec, PDF417, and DotCode barcodes. Version 26.11 wrote them as numbers.

- `29` → `GB2312`
- `31` → `GBK`
- `33` → `UTF16LE`
- `34` → `UTF32BE`
- `35` → `UTF32LE`
- `170` → `INVARIANT`
- `899` → `BINARY`

**Previous XML format**

~~~ xml
<ECIEncoding>31</ECIEncoding>
~~~

**Updated XML format**

~~~ xml
<ECIEncoding>GBK</ECIEncoding>
~~~

The same change applies to the `Pdf417MacroECIEncoding` XML element.

`BarcodeGenerator.importFromXml(filePath)` accepts both formats, so XML files exported by version 26.11 for these barcode types do not require an update. XML files exported by version 26.12 with one of these encodings cannot be imported by version 26.11.

For Han Xin Code barcodes, version 26.11 wrote an empty `ECIEncoding` element for these encodings, and such files cannot be imported. Version 26.12 writes the encoding name and imports it correctly. Export the affected Han Xin Code configurations again with version 26.12.
