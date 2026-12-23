---
id: "aspose-barcode-for-python-via-java-26-12-release-notes"
slug: "aspose-barcode-for-python-via-java-26-12-release-notes"
linktitle: "Aspose.BarCode for Python via Java 26.12"
title: "Aspose.BarCode for Python via Java 26.12"
weight: 800
description: "Aspose.BarCode for Python via Java 26.12 – the latest updates and fixes."
type: "repository"
layout: "release"
hideChildren: false
toc: false
family_listing_page_title: "Aspose.BarCode for Python via Java 26.12"
menuItemWithNoContent: false
---

{{% alert color="primary" %}} 

This page contains release notes information for [Aspose.BarCode for Python via Java 26.12](https://releases.aspose.com/barcode/python-java/new-releases/aspose.barcode-for-python-via-java-26.12/).


{{% /alert %}} 
### All Changes

| Key | Summary | Category |
|---|---|---|
| BARCODENET-39667 | Implement ISO/IEC 15415 quality calculation for QR Code | Task |
| BARCODEJAVA-2538 | Remove Redundant Porter-Generated Rename_Namesake Suffixes from Public Java API | Enhancement |
| BARCODEJAVA-2539 | Fix Mailmark Class Property Naming in Public Java API | Enhancement |
| BARCODEJAVA-2555 | Customize public API and remove redundant members | Enhancement |
| BARCODEJAVA-2570 | Replace public fields with getters/setters in Iso15415Quality | Enhancement |
| BARCODEPYTHON-894 | Add HanXinModes enum to public API | Bug |
| BARCODEPYTHON-902 | Fix BarCodeConfidence Enum Values in Python | Bug |
| BARCODEPYTHON-903 | Fix HanXinVersion Enum Values in Python | Bug |

### Public API Changes

#### ISO/IEC 15415 Quality Calculation for QR Code

Aspose.BarCode for Python via Java 26.12 introduces ISO/IEC 15415 quality calculation for QR Code during recognition.

The new functionality enables users to evaluate the quality of recognized QR Code symbols according to the ISO/IEC 15415 standard. The evaluation provides an overall quality grade and individual grades for different quality parameters.

To enable quality calculation, set the `BarcodeSettings.calculate_symbol_quality` property to `True` on the barcode reader's settings object.

The quality evaluation results can be accessed through `BarCodeResult.iso_symbol_quality`, followed by `IsoSymbolQuality.two_dimensional`, which returns an `Iso15415Quality` object.

The overall quality grade is available through the `Iso15415Quality.grade` property and ranges from 0 (lowest) to 4 (highest).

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

Additional quality grades, including symbology-specific checks, are available through `Iso15415Quality.detailed_grades`.

The new APIs are available in the `aspose.barcode.recognition` module.

**Example**

The following example demonstrates how to enable ISO/IEC 15415 quality calculation and retrieve quality grades for recognized QR Codes.

```python
import aspose.barcode as barcode

reader = barcode.recognition.BarCodeReader(
    "qr-codes.png",
    barcode.recognition.DecodeType.QR
)

reader.barcode_settings.calculate_symbol_quality = True

for result in reader.read_barcodes():
    print("Barcode:", result.code_text())

    symbol_quality = result.iso_symbol_quality
    if symbol_quality is None:
        print("No ISO symbol quality result is available.")
        continue

    quality = symbol_quality.two_dimensional
    if quality is None:
        print("No 2D quality result is available.")
        continue

    print("Overall grade:", quality.grade)
    print("Decode:", quality.decode)
    print("Symbol contrast:", quality.symbol_contrast)
    print("Modulation:", quality.modulation)
    print("Fixed pattern damage:", quality.fixed_pattern_damage)
    print("Axial nonuniformity:", quality.axial_nonuniformity)
    print("Grid nonuniformity:", quality.grid_nonuniformity)
    print("Unused error correction:", quality.unused_error_correction)
    print("Horizontal print growth:", quality.print_growth_x)
    print("Vertical print growth:", quality.print_growth_y)
    print("Detailed grades:", quality.detailed_grades)
```

#### Added Public APIs

The following APIs have been added to support ISO/IEC 15415 quality evaluation.

**IsoSymbolQuality**

- Added property `IsoSymbolQuality.two_dimensional`

**Iso15415Quality**

- Added class `Iso15415Quality`
- Added property `Iso15415Quality.grade`
- Added property `Iso15415Quality.decode`
- Added property `Iso15415Quality.symbol_contrast`
- Added property `Iso15415Quality.modulation`
- Added property `Iso15415Quality.fixed_pattern_damage`
- Added property `Iso15415Quality.axial_nonuniformity`
- Added property `Iso15415Quality.grid_nonuniformity`
- Added property `Iso15415Quality.unused_error_correction`
- Added property `Iso15415Quality.print_growth_x`
- Added property `Iso15415Quality.print_growth_y`
- Added property `Iso15415Quality.detailed_grades`

#### Mailmark Class Property Naming

The mail class property of the Mailmark codetext classes is now available through `mail_class`. The `class_` property is deprecated and raises a `DeprecationWarning`. Use `mail_class` instead.

**MailmarkCodetext**

- Added property `MailmarkCodetext.mail_class`
- Deprecated property `MailmarkCodetext.class_`, use `MailmarkCodetext.mail_class` instead

**Mailmark2DCodetext**

- Added property `Mailmark2DCodetext.mail_class`
- Deprecated property `Mailmark2DCodetext.class_`, use `Mailmark2DCodetext.mail_class` instead

#### Removed Redundant Members from the Public API

The following redundant members have been removed from the public API:

- Removed member `GS1Codetext.barcode_type_rename_namesake`
- Removed member `GS1DigitalLink.barcode_type_rename_namesake`

#### HanXinModes Enum Added to the Public API

The `HanXinModes` enumeration, which represents the Han Xin Code encoding mode, is now part of the public API in the `aspose.barcode.generation` module. It is recommended to use `AUTO` with ASCII / Chinese characters or `UNICODE` for Unicode characters.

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

#### Fixed BarCodeConfidence Enum Values

The members of the `BarCodeConfidence` enumeration were previously defined as strings. They are now defined as integers. If your code compared `BarCodeResult.confidence` with string values, update the comparison to use `BarCodeConfidence` members.

**BarCodeConfidence**

- Changed value of `BarCodeConfidence.NONE` from string to integer `0`
- Changed value of `BarCodeConfidence.MODERATE` from string to integer `80`
- Changed value of `BarCodeConfidence.STRONG` from string to integer `100`

#### Fixed HanXinVersion Enum Values

The `HanXinVersion.AUTO` and `HanXinVersion.VERSION_84` members were defined with a trailing comma, which made their values one-element tuples (`(0,)` and `(84,)`) instead of integers. Their values are now the integers `0` and `84`, consistent with the other members.

### XML configuration compatibility changes (BARCODEJAVA-2526)

**Breaking Change**

Following changes to the ECI encoding serialization format in the underlying Java library, XML configuration files generated by version 26.11 may require an update before they can be imported in version 26.12.

This change affects QR, Aztec, PDF417, and DotCode barcodes using certain ECI encoding values.

Previously, these ECI encoding values were serialized as numeric values. Starting with version 26.12, the corresponding encoding names are expected during XML deserialization.

**Migration instructions**

Applications using previously exported XML configuration files should replace the following numeric values with their corresponding encoding names in the affected `ECIEncoding` and `Pdf417MacroECIEncoding` XML elements:

- `29` → `GB2312`
- `31` → `GBK`
- `33` → `UTF16LE`
- `34` → `UTF32BE`
- `35` → `UTF32LE`
- `170` → `INVARIANT`
- `899` → `BINARY`

Previous XML format:

~~~ xml
<ECIEncoding>31</ECIEncoding>
~~~

Updated XML format:

~~~ xml
<ECIEncoding>GBK</ECIEncoding>
~~~

Alternatively, the affected XML configuration files can be regenerated using version 26.12.

XML configuration files generated by version 26.12 do not require any modifications.