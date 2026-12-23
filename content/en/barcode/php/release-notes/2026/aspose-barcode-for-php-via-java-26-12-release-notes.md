---
id: "aspose-barcode-for-php-via-java-26-12-release-notes"
slug: "aspose-barcode-for-php-via-java-26-12-release-notes"
linktitle: "Aspose.BarCode for PHP via Java 26.12"
title: "Aspose.BarCode for PHP via Java 26.12"
weight: 800
description: "Aspose.BarCode for PHP via Java 26.12 – the latest updates and fixes."
type: "repository"
layout: "release"
hideChildren: false
toc: false
family_listing_page_title: "Aspose.BarCode for PHP via Java 26.12"
menuItemWithNoContent: false
---

{{% alert color="primary" %}}

This page contains release notes information for [Aspose.BarCode for PHP via Java 26.12](https://releases.aspose.com/barcode/php/new-releases/aspose.barcode-for-php-via-java-26.12/).

{{% /alert %}}

## All Changes

- **BARCODENET-39667** - Implement ISO/IEC 15415 quality calculation for QR Code *(Task)*
- **BARCODEJAVA-2526** - Migrate ECIEncodings to Native Java Enum *(Enhancement)*
- **BARCODEJAVA-2538** - Remove Redundant Porter-Generated Rename_Namesake Suffixes from Public Java API *(Enhancement)*
- **BARCODEJAVA-2539** - Fix Mailmark Class Property Naming in Public Java API *(Enhancement)*
- **BARCODEJAVA-2555** - Customize public API and remove redundant members *(Enhancement)*
- **BARCODEJAVA-2570** - Replace public fields with getters/setters in Iso15415Quality *(Enhancement)*
- **BARCODEPHP-1157** - Add HanXinModes enum to public API *(Bug)*
- **BARCODEPHP-1156** - Migrate Aspose.BarCode for PHP via Java to PHP 8.3 *(Task)*
- **BARCODEPHP-1166** - Migrate DataMatrixEccType Enum Values in PHP *(Enhancement)*

## Public API Changes

### Upgrading from 26.11

**Migration to PHP 8.3**

Starting with Aspose.BarCode for PHP via Java 26.12, the minimum supported PHP version is PHP 8.3. Version 26.11 was the last release to support earlier PHP versions, starting from PHP 7.4.

**ECI encodings**

The PHP API continues to use integer constants from `Aspose\Barcode\Generation\ECIEncodings`. The `HanXinExtCodetextBuilder::addECI(string $text, int $encoding)` method accepts a numeric ECI assignment, such as `ECIEncodings::UTF8`.

XML configuration files exported by version 26.11 can be imported in version 26.12 without changes. See **XML serialization changes (BARCODEJAVA-2526)** below.

**HIBC PAS record list**

The PHP API continues to use integer constants from `HIBCPASDataLocation` and `HIBCPASDataType`.

`HIBCPASCodetext::getRecords()` returns an array of `HIBCPASRecord` objects. Use `$codetext->getRecords()[$index]` to access a record by position.

### ISO/IEC 15415 Quality Calculation for QR Code

Aspose.BarCode for PHP via Java 26.12 introduces ISO/IEC 15415 quality calculation for QR Code during recognition.

The new functionality enables users to evaluate the quality of recognized QR Code symbols according to the ISO/IEC 15415 standard. The evaluation provides an overall quality grade and individual grades for different quality parameters.

To enable quality calculation, call `setCalculateSymbolQuality(true)` on the barcode reader's `BarcodeSettings` object.

The quality evaluation results can be accessed through `BarCodeResult::getIsoSymbolQuality()`, followed by `IsoSymbolQuality::getTwoDimensional()`, which returns an `Iso15415Quality` object.

The overall quality grade is available through the `Iso15415Quality::getGrade()` method and ranges from 0 (lowest) to 4 (highest).

The following quality parameters are available for QR Code symbols.

- **Decode** - indicates whether the barcode can be decoded using the reference decode algorithm.
- **Symbol Contrast** - evaluates the difference between maximum and minimum reflectance.
- **Modulation** - evaluates variations in reflectance contrast between barcode modules.
- **Fixed Pattern Damage** - evaluates defects in the fixed patterns of the barcode.
- **Axial Nonuniformity** - evaluates differences in module spacing along the two axes.
- **Grid Nonuniformity** - evaluates deviations of module positions from the ideal grid.
- **Unused Error Correction** - evaluates the remaining error correction capacity.
- **Print Growth X** - evaluates horizontal print growth.
- **Print Growth Y** - evaluates vertical print growth.

Additional quality grades, including symbology-specific checks, are available through `Iso15415Quality::getDetailedGrades()`. The method returns an associative array of check names and grades or `null`.

The new QR Code quality APIs are available in the `Aspose\Barcode\Recognition` namespace.

**Example**

The following example demonstrates how to enable ISO/IEC 15415 quality calculation and retrieve quality grades for recognized QR Codes.

~~~ php
<?php

use Aspose\Barcode\Recognition\BarCodeReader;
use Aspose\Barcode\Recognition\DecodeType;

require_once __DIR__ . "/vendor/autoload.php";

function iso15415QualityExample(): void
{
    $reader = new BarCodeReader(
        "qr-codes.png",
        null,
        DecodeType::QR
    );

    $reader->getBarcodeSettings()->setCalculateSymbolQuality(true);

    foreach ($reader->readBarCodes() as $result) {
        echo "Barcode: " . $result->getCodeText() . PHP_EOL;

        $symbolQuality = $result->getIsoSymbolQuality();
        if ($symbolQuality === null) {
            echo "No ISO symbol quality result is available." . PHP_EOL;
            continue;
        }

        $quality = $symbolQuality->getTwoDimensional();
        if ($quality === null) {
            echo "No 2D quality result is available." . PHP_EOL;
            continue;
        }

        echo "Overall grade: " . $quality->getGrade() . PHP_EOL;
        echo "Decode: " . $quality->getDecode() . PHP_EOL;
        echo "Symbol contrast: " . $quality->getSymbolContrast() . PHP_EOL;
        echo "Modulation: " . $quality->getModulation() . PHP_EOL;
        echo "Fixed pattern damage: " . $quality->getFixedPatternDamage() . PHP_EOL;
        echo "Axial nonuniformity: " . $quality->getAxialNonuniformity() . PHP_EOL;
        echo "Grid nonuniformity: " . $quality->getGridNonuniformity() . PHP_EOL;
        echo "Unused error correction: " . $quality->getUnusedErrorCorrection() . PHP_EOL;
        echo "Horizontal print growth: " . $quality->getPrintGrowthX() . PHP_EOL;
        echo "Vertical print growth: " . $quality->getPrintGrowthY() . PHP_EOL;
        echo "Detailed grades:" . PHP_EOL;

        foreach ($quality->getDetailedGrades() ?? [] as $name => $grade) {
            echo $name . ": " . $grade . PHP_EOL;
        }
    }
}

iso15415QualityExample();
~~~

### Added Public APIs

The following APIs have been added to support ISO/IEC 15415 quality evaluation.

**IsoSymbolQuality**

- Added method `IsoSymbolQuality::getTwoDimensional()`

**Iso15415Quality**

- Added class `Iso15415Quality`
- Added method `Iso15415Quality::getGrade()`
- Added method `Iso15415Quality::setGrade(float $value)`
- Added method `Iso15415Quality::getDecode()`
- Added method `Iso15415Quality::setDecode(float $value)`
- Added method `Iso15415Quality::getSymbolContrast()`
- Added method `Iso15415Quality::setSymbolContrast(float $value)`
- Added method `Iso15415Quality::getModulation()`
- Added method `Iso15415Quality::setModulation(float $value)`
- Added method `Iso15415Quality::getFixedPatternDamage()`
- Added method `Iso15415Quality::setFixedPatternDamage(float $value)`
- Added method `Iso15415Quality::getAxialNonuniformity()`
- Added method `Iso15415Quality::setAxialNonuniformity(float $value)`
- Added method `Iso15415Quality::getGridNonuniformity()`
- Added method `Iso15415Quality::setGridNonuniformity(float $value)`
- Added method `Iso15415Quality::getUnusedErrorCorrection()`
- Added method `Iso15415Quality::setUnusedErrorCorrection(float $value)`
- Added method `Iso15415Quality::getPrintGrowthX()`
- Added method `Iso15415Quality::setPrintGrowthX(float $value)`
- Added method `Iso15415Quality::getPrintGrowthY()`
- Added method `Iso15415Quality::setPrintGrowthY(float $value)`
- Added method `Iso15415Quality::getDetailedGrades()`
- Added method `Iso15415Quality::setDetailedGrades(?array $value)`

### Mailmark Class Property Naming

The mail class property of the Mailmark codetext classes is now available through `getMailClass()` and `setMailClass(string $value)`. The previous accessors are marked as deprecated. Use the new methods instead.

**MailmarkCodetext**

- Added method `MailmarkCodetext::getMailClass()`
- Added method `MailmarkCodetext::setMailClass(string $value)`
- Deprecated method `MailmarkCodetext::getClass_()`, use `MailmarkCodetext::getMailClass()` instead
- Deprecated method `MailmarkCodetext::setClass_(string $value)`, use `MailmarkCodetext::setMailClass(string $value)` instead

**Mailmark2DCodetext**

- Added method `Mailmark2DCodetext::getMailClass()`
- Added method `Mailmark2DCodetext::setMailClass(string $value)`
- Deprecated method `Mailmark2DCodetext::getClass_()`, use `Mailmark2DCodetext::getMailClass()` instead
- Deprecated method `Mailmark2DCodetext::setClass_(string $value)`, use `Mailmark2DCodetext::setMailClass(string $value)` instead

### Rename_Namesake Suffix

The PHP API is not changed by BARCODEJAVA-2538. `GS1Codetext::getBarcodeType_Rename_Namesake()` remains available as an alias for `GS1Codetext::getBarcodeType()`. Use `getBarcodeType()` in new code.

### HanXinModes Class Added to the Public API

The `HanXinModes` class, which represents the Han Xin Code encoding modes, is now part of the public API in the `Aspose\Barcode\Generation` namespace.

The `HanXinParameters::setEncodeMode(int $value)` method still accepts constants of the `HanXinEncodeMode` class. The values of the two classes differ, so do not pass `HanXinModes` constants to this method.

**HanXinModes**

- Added class `HanXinModes`
- Added constant `HanXinModes::AUTO` (0)
- Added constant `HanXinModes::NUMERIC` (1)
- Added constant `HanXinModes::TEXT` (2)
- Added constant `HanXinModes::BINARY` (3)
- Added constant `HanXinModes::COMMON_CHINESE_REGION_ONE` (4)
- Added constant `HanXinModes::COMMON_CHINESE_REGION_TWO` (5)
- Added constant `HanXinModes::GB_18030_TWO_BYTE` (6)
- Added constant `HanXinModes::GB_18030_FOUR_BYTE` (7)
- Added constant `HanXinModes::ECI` (8)
- Added constant `HanXinModes::UNICODE` (9)
- Added constant `HanXinModes::GS_1` (10)
- Added constant `HanXinModes::URI` (11)

### DataMatrixEccType Values

The constants of the `Aspose\Barcode\Generation\DataMatrixEccType` class are now defined as integers. In version 26.11, they were defined as strings, for example `"6"`. Update the code that strictly compares these constants with strings. Strict comparison with the result of `DataMatrixParameters::getEccType()`, which returns `int`, now works.

**DataMatrixEccType**

- `DataMatrixEccType::ECC_AUTO` (0)
- `DataMatrixEccType::ECC_000` (1)
- `DataMatrixEccType::ECC_050` (2)
- `DataMatrixEccType::ECC_080` (3)
- `DataMatrixEccType::ECC_100` (4)
- `DataMatrixEccType::ECC_140` (5)
- `DataMatrixEccType::ECC_200` (6)

## XML serialization changes (BARCODEJAVA-2526)

`BarcodeGenerator::exportToXml()` now writes the following ECI encodings by name for QR, Aztec, PDF417, and DotCode barcodes. Version 26.11 wrote them as numbers.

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

`BarcodeGenerator::importFromXml($resource)` accepts both formats, so XML files exported by version 26.11 do not require an update. XML files exported by version 26.12 with one of these encodings cannot be imported by version 26.11.
