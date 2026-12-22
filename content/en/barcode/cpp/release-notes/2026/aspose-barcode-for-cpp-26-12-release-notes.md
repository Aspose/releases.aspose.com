---
id: "aspose-barcode-for-cpp-26-12-release-notes"
slug: "aspose-barcode-for-cpp-26-12-release-notes"
linktitle: "Aspose.BarCode for Cpp 26.12 Release Notes"
title: "Aspose.BarCode for Cpp 26.12 Release Notes"
weight: 100
description: "A summary of recent changes, enhancements and bug fixes in Aspose.BarCode for C++ 26.12 release."
type: "repository"
layout: "release"
hideChildren: false
toc: false
family_listing_page_title: "Aspose.BarCode for Cpp 26.12 Release Notes"
keywords:
- "2026"
- "December"

menuItemWithNoContent: false
---

{{% alert color="primary" %}}

This page contains release notes information for [Aspose.BarCode for C++ 26.12](https://releases.aspose.com/barcode/cpp/new-releases/aspose.barcode-for-c++-26.12/).  
Please also check [CodePorting.Native Cs2Cpp 26.12 release notes](https://products.codeporting.com/translator/csharp-to-cpp/release/26.12).

{{% /alert %}}
## **All Changes**

|**Key**|**Summary**|**Category**|
| :- | :- | :- |
|BARCODENET-39674|Add ISO/IEC 15415 quality grading for Micro QR Code and Rectangular Micro QR Code (rMQR)|Task|
|BARCODENET-39693|Rename `Class` to `MailClass` in both Mailmark codetext classes|Task|
|BARCODENET-39654|Fix incorrect EAN-13 values returned with `QualitySettings::get_HighQuality()`|Task|

## Public API changes

### Symbol quality for Micro QR Code and rMQR

You can now calculate ISO/IEC 15415 quality grades for Micro QR Code and rMQR symbols during recognition. Call `reader->get_BarcodeSettings()->set_CalculateSymbolQuality(true)` before `reader->ReadBarCodes()`. For each result, use `BarCodeResult::get_IsoSymbolQuality()` and `IsoSymbolQuality::get_TwoDimensional()` to access the grades.

The new `Iso15415Quality::get_DecodeFailureReason()` method returns a `System::String` describing why the reference decode algorithm failed. It returns a null string if the algorithm succeeded. You can use this method to investigate a failed reference decode even when the reader returned the barcode text.

#### Example

This example reads both symbol types from one image and prints the overall grade from 0 (lowest) to 4 (highest). If the reference decode failed, it also prints the reason.

```cpp
using namespace Aspose::BarCode::BarCodeRecognition;

System::ArrayPtr<System::SharedPtr<BaseDecodeType>> decodeTypes =
    System::MakeArray<System::SharedPtr<BaseDecodeType>>({
        DecodeType::MicroQR,
        DecodeType::RectMicroQR
    });

System::SharedPtr<BarCodeReader> reader =
    System::MakeObject<BarCodeReader>(u"micro-qr-codes.png", decodeTypes);
reader->get_BarcodeSettings()->set_CalculateSymbolQuality(true);

for (System::SharedPtr<BarCodeResult> result : reader->ReadBarCodes())
{
    System::SharedPtr<IsoSymbolQuality> symbolQuality = result->get_IsoSymbolQuality();
    if (symbolQuality == nullptr)
        continue;

    System::SharedPtr<Iso15415Quality> quality = symbolQuality->get_TwoDimensional();
    if (quality == nullptr)
        continue;

    System::Console::WriteLine(u"{0} {1} - Grade {2}",
        result->get_CodeTypeName(), result->get_CodeText(), quality->get_Grade());

    System::String reason = quality->get_DecodeFailureReason();
    if (!reason.IsNull())
        System::Console::WriteLine(reason);
}
```

#### Iso15415Quality properties

The following fields of `Aspose::BarCode::BarCodeRecognition::Iso15415Quality` are now read-only properties. Use their getters to access the same values with the original types.

- `get_Grade()`, `get_Decode()`, `get_SymbolContrast()`, `get_Modulation()`, `get_FixedPatternDamage()`, `get_GridNonuniformity()`, `get_AxialNonuniformity()`, `get_UnusedErrorCorrection()`, `get_PrintGrowthX()`, and `get_PrintGrowthY()` return `double`.
- `get_DetailedGrades()` returns `System::SharedPtr<System::Collections::Generic::Dictionary<System::String, double>>`.

### Mailmark property rename

Both Mailmark codetext classes in `Aspose::BarCode::ComplexBarcode` now expose the mail item class through `get_MailClass()` and `set_MailClass(System::String)`.

The deprecated `get_Class()` and `set_Class()` methods still read and write the same value. They will be removed in an upcoming release. Use the following replacements in your code.

|Class|Deprecated methods|Replacement methods|
| :- | :- | :- |
|`MailmarkCodetext`|`get_Class()`, `set_Class()`|`get_MailClass()`, `set_MailClass()`|
|`Mailmark2DCodetext`|`get_Class()`, `set_Class()`|`get_MailClass()`, `set_MailClass()`|

## Bug fixes

### EAN-13 recognition with HighQuality

Fixed an issue where the `QualitySettings::get_HighQuality()` preset could return incorrect digits for an EAN-13 barcode that `QualitySettings::get_NormalQuality()` read correctly.
