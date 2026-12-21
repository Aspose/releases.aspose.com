---
id: "aspose-barcode-for-python-via-dotnet-26-12-release-notes"
slug: "aspose-barcode-for-python-via-dotnet-26-12-release-notes"
linktitle: "Aspose.BarCode for Python via .NET 26.12"
title: "Aspose.BarCode for Python via .NET 26.12"
weight: 100
description: "Aspose.BarCode for Python via .NET 26.12 – the latest updates and fixes."
type: "repository"
layout: "release"
hideChildren: false
toc: false
family_listing_page_title: "Aspose.BarCode for Python via .NET 26.12"
menuItemWithNoContent: false
---

{{% alert color="primary" %}}

This article contains release notes information for [**Aspose.BarCode for Python via .NET 26.12**](https://releases.aspose.com/barcode/python-net/).

{{% /alert %}}
## **All Changes**

|**Key**|**Summary**|**Category**|
| :- | :- | :- |
|BARCODENET-39674|Add ISO/IEC 15415 quality grading for Micro QR Code and Rectangular Micro QR Code (rMQR)|Task|
|BARCODENET-39693|Rename `klass` to `mail_class` in both Mailmark codetext classes|Task|
|BARCODENET-39691|Support offline metered licensing with a saved access token|Task|
|BARCODENET-39654|Fix incorrect EAN-13 values returned with `QualitySettings.high_quality`|Task|

## Public API changes

### Symbol quality for Micro QR Code and rMQR

You can now calculate ISO/IEC 15415 quality grades for Micro QR Code and rMQR symbols during recognition. Set `reader.barcode_settings.calculate_symbol_quality` to `True` before calling `reader.read_bar_codes()`. Each result provides the grades through `result.iso_symbol_quality.two_dimensional`.

The new `Iso15415Quality.decode_failure_reason` property returns a string explaining why the reference decode algorithm failed, or `None` if it succeeded. This helps you investigate a failed reference decode even when the reader returned the barcode text.

#### Example

This example reads both symbol types from one image and prints the overall grade from 0 (lowest) to 4 (highest). If the reference decode failed, it also prints the reason.

```py
from aspose.barcode.barcoderecognition import BarCodeReader, DecodeType

reader = BarCodeReader(
    "micro-qr-codes.png",
    [DecodeType.MICRO_QR, DecodeType.RECT_MICRO_QR],
)
reader.barcode_settings.calculate_symbol_quality = True

for result in reader.read_bar_codes():
    symbol_quality = result.iso_symbol_quality
    quality = symbol_quality.two_dimensional if symbol_quality is not None else None
    if quality is None:
        continue

    print(f"{result.code_type_name} {result.code_text} - Grade {quality.grade}")
    if quality.decode_failure_reason is not None:
        print(quality.decode_failure_reason)
```

#### Iso15415Quality properties

The following attributes of `aspose.barcode.barcoderecognition.Iso15415Quality` are now read-only properties. They retain their original names and `float` type.

- `grade`, `decode`, `symbol_contrast`, `modulation`, `fixed_pattern_damage`
- `grid_nonuniformity`, `axial_nonuniformity`, `unused_error_correction`, `print_growth_x`, `print_growth_y`

### Mailmark property rename

Both Mailmark codetext classes in `aspose.barcode.complexbarcode` now use the `mail_class` string property to identify the class of a mail item.

The deprecated `klass` property still reads and writes the same value as `mail_class`. It will be removed in an upcoming release. Update your code to use `mail_class`.

|Obsolete property|Replacement|
| :- | :- |
|`MailmarkCodetext.klass`|`MailmarkCodetext.mail_class`|
|`Mailmark2DCodetext.klass`|`Mailmark2DCodetext.mail_class`|

### Offline access with a metered license

Applications can now start offline while a previously saved access token is valid. Use `aspose.barcode.Metered` to obtain and reuse the token.

1. While online, call `metered.set_metered_key(public_key, private_key)`. After successful activation, call `metered.get_access_token()` and securely store the validated token it returns as a string.
2. On subsequent starts, call `metered.set_metered_key(public_key, private_key, access_token)`. The method tries online activation first and uses the saved token only if the licensing service is unreachable.

When the token expires, repeat the online step to obtain a new token.

#### Example

Call `activate_online` while connected and save the returned token in your application's secret store. On a later start, pass the saved token to `activate_with_token` and check the returned license status.

```py
from aspose.barcode import Metered


def activate_online(public_key, private_key):
    metered = Metered()
    metered.set_metered_key(public_key, private_key)
    if not Metered.is_metered_licensed():
        raise RuntimeError("Metered activation failed.")

    return metered.get_access_token()


def activate_with_token(public_key, private_key, access_token):
    metered = Metered()
    metered.set_metered_key(public_key, private_key, access_token)
    return Metered.is_metered_licensed()
```

## Bug fixes

### EAN-13 recognition with the `high_quality` preset

Fixed an issue where `QualitySettings.high_quality` could return incorrect digits for an EAN-13 barcode that `QualitySettings.normal_quality` read correctly.
