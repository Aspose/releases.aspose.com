---
date: "2026-12-20"
id: "aspose-barcode-for-net-26-12-release-notes"
slug: "aspose-barcode-for-net-26-12-release-notes"
linktitle: "Aspose.BarCode for .NET 26.12 Release Notes"
title: "Aspose.BarCode for .NET 26.12 Release Notes"
author: "K.Alkhimov"
weight: 157
description: "A summary of recent changes and enhancements in Aspose.BarCode for .NET 26.12.0 (December 2026) release."
type: "repository"
layout: "release"
hideChildren: false
toc: false
family_listing_page_title: "Aspose.BarCode for .NET 26.12 Release Notes"
keywords:
- "2026"
- "December"
- "new"
- "release"
- "changelog"
menuItemWithNoContent: false
---

{{% alert color="primary" %}}

This article contains release notes information for **Aspose.BarCode for .NET 26.12 (December 2026)**.

{{% /alert %}}

## **All Changes**

|**Key**|**Summary**|**Category**|
| :- | :- | :- |
|BARCODENET-39674|Add ISO/IEC 15415 quality grading for Micro QR Code and Rectangular Micro QR Code (rMQR)|Task|
|BARCODENET-39693|Rename `Class` to `MailClass` in both Mailmark codetext classes|Task|
|BARCODENET-39691|Support offline metered licensing with a saved access token|Task|
|BARCODENET-39654|Fix incorrect EAN-13 values returned with `QualitySettings.HighQuality`|Task|

## Public API changes

### Symbol quality for Micro QR Code and rMQR

You can now calculate ISO/IEC 15415 quality grades for Micro QR Code and rMQR symbols during recognition. Set `BarCodeReader.BarcodeSettings.CalculateSymbolQuality` to `true` before calling `ReadBarCodes()`. Each result exposes the grades through `BarCodeResult.IsoSymbolQuality.TwoDimensional`.

The new `Iso15415Quality.DecodeFailureReason` property returns a string describing why the reference decode algorithm failed, or `null` if it succeeded. This lets you investigate a failed reference decode even when the reader returned the barcode text.

#### Example

The following example reads both symbol types from one image and prints the overall grade from 0 (lowest) to 4 (highest), along with any reference decode failure.

```csharp
using System;
using Aspose.BarCode.BarCodeRecognition;

using (BarCodeReader reader = new BarCodeReader(
    "micro-qr-codes.png", DecodeType.MicroQR, DecodeType.RectMicroQR))
{
    reader.BarcodeSettings.CalculateSymbolQuality = true;

    foreach (BarCodeResult result in reader.ReadBarCodes())
    {
        Iso15415Quality quality = result.IsoSymbolQuality?.TwoDimensional;
        if (quality == null)
            continue;

        Console.WriteLine($"{result.CodeTypeName} {result.CodeText} - Grade {quality.Grade}");
        if (quality.DecodeFailureReason != null)
            Console.WriteLine(quality.DecodeFailureReason);
    }
}
```

#### Iso15415Quality properties

In `Aspose.BarCode.BarCodeRecognition.Iso15415Quality`, the following fields are now read-only properties with the same names and types.

- `double` — `Grade`, `Decode`, `SymbolContrast`, `Modulation`, `FixedPatternDamage`, `GridNonuniformity`, `AxialNonuniformity`, `UnusedErrorCorrection`, `PrintGrowthX`, and `PrintGrowthY`
- `Dictionary<string, double>` — `DetailedGrades`

### Mailmark property rename

Both Mailmark codetext classes in the `Aspose.BarCode.ComplexBarcode` namespace now expose the mail item class through `public string MailClass { get; set; }`.

The existing `Class` property still reads and writes the same value as `MailClass`. It is marked `[Obsolete]` and will be removed in an upcoming release. Use `MailClass` instead.

|Obsolete property|Replacement|
| :- | :- |
|`MailmarkCodetext.Class`|`MailmarkCodetext.MailClass`|
|`Mailmark2DCodetext.Class`|`Mailmark2DCodetext.MailClass`|

### Offline access with a metered license

Applications can now start without an internet connection while a previously saved access token is valid. Use the new `Aspose.BarCode.Metered` API in two steps.

1. While online, call `SetMeteredKey(publicKey, privateKey)` as usual. After successful activation, call `GetAccessToken()` and securely store the validated token it returns as a `string`.
2. On subsequent starts, pass both keys and the saved token to the new overload `SetMeteredKey(string publicKey, string privateKey, string accessToken)`. It tries online activation first and uses the token only if the licensing service is unreachable.

When the token expires, repeat the online step to obtain a new token for offline use.

#### Example

Call `ActivateOnline` while connected and store its return value in your application's secret store. On a later start, pass the saved value to `ActivateWithToken` and check the returned license status.

```csharp
using System;
using Aspose.BarCode;

public static class MeteredLicense
{
    public static string ActivateOnline(string publicKey, string privateKey)
    {
        Metered metered = new Metered();
        metered.SetMeteredKey(publicKey, privateKey);
        if (!Metered.IsMeteredLicensed())
            throw new InvalidOperationException("Metered activation failed.");

        return metered.GetAccessToken();
    }

    public static bool ActivateWithToken(string publicKey, string privateKey, string accessToken)
    {
        Metered metered = new Metered();
        metered.SetMeteredKey(publicKey, privateKey, accessToken);
        return Metered.IsMeteredLicensed();
    }
}
```

## Bug fixes

### EAN-13 recognition with HighQuality

Fixed an issue where `QualitySettings.HighQuality` could return incorrect digits for an EAN-13 barcode that `QualitySettings.NormalQuality` read correctly.
