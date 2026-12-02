---
id: "aspose-font-for-net-26-12-release-notes"
slug: "aspose-font-for-net-26-12-release-notes"
linktitle: "Aspose.Font for .NET 26.12 Release Notes"
title: "Aspose.Font for .NET 26.12 Release Notes"
description: This page contains new Aspose.Font for .NET features, enhancement, and bug fixes in 2026, version 26.12.
productName: "Aspose.Font for .NET"
weight: 10
type: "repository"
layout: "release"
hideChildren: false
toc: true
family_listing_page_title: "Aspose.Font for .NET 26.12 Release Notes"
---

{{% alert color="primary" %}}

This page contains release notes information for Aspose.Font for .NET 26.12.

{{% /alert %}}

## Improvements and Changes

### TTF to CFF Font Conversion

Added support for converting TrueType (TTF) fonts to Compact Font Format (CFF). The new conversion API supports both non-CID-keyed and CID-keyed CFF fonts, allows conversion options to be specified, and provides a mapping between source character codes and destination CIDs for CID-keyed CFF fonts.

The `TtfFont.Convert()` overloads also allow the glyph set of the resulting font to be restricted to a specified collection of character codes.

The following code snippets demonstrate how to use the new conversion API.

#### Convert a TTF font to a non-CID-keyed CFF font

Use [TtfToCffConversionOptions](https://reference.aspose.com/font/net/aspose.font.conversion/ttftocffconversionoptions/) to specify the type and name of the resulting CFF font.

```csharp
using Aspose.Font;
using Aspose.Font.Conversion;

// 1. Open a TrueType font from a file
Font font = Font.Open(FontType.TTF, "MyFont.ttf");

// 2. Configure the conversion options
TtfToCffConversionOptions options = new TtfToCffConversionOptions
{
    GenerateCIDKeyedFont = false,
    CffFontName = "MyFont-CFF"
};

// 3. Convert the font to non-CID-keyed CFF format
FontConversionResult result = font.Convert(FontType.CFF, options);

// 4. Save the converted font
result.Font.Save("MyFont.cff");
```

#### Convert a TTF font to a CID-keyed CFF font and retrieve the character code to CID mapping

For CID-keyed CFF conversion, the `Registry`, `Ordering`, and `Supplement` properties specify the ROS (Registry, Ordering, Supplement) values. The [CodeToCidMap](https://reference.aspose.com/font/net/aspose.font.conversion/ttftocffconversionresult/codetocidmap/) property of `TtfToCffConversionResult` provides the mapping from source character codes to CIDs in the converted font.

```csharp
using Aspose.Font;
using Aspose.Font.Conversion;
using System;
using System.Collections.Generic;

// 1. Open a TrueType font from a file
Font font = Font.Open(FontType.TTF, "MyFont.ttf");

// 2. Configure CID-keyed CFF conversion
TtfToCffConversionOptions options = new TtfToCffConversionOptions
{
    GenerateCIDKeyedFont = true,
    CffFontName = "MyFont-CID",
    Registry = "Adobe",
    Ordering = "Identity",
    Supplement = 0
};

// 3. Convert the font and obtain the conversion-specific result
TtfToCffConversionResult result =
    (TtfToCffConversionResult)font.Convert(FontType.CFF, options);

// 4. Retrieve the read-only character code to CID mapping
IDictionary<uint, uint> codeToCidMap = result.CodeToCidMap;

// 5. Look up the CID corresponding to the character 'A'
uint cid;
if (codeToCidMap.TryGetValue('A', out cid))
{
    Console.WriteLine($"Character 'A': CID {cid}");
}

// 6. Save the converted font
result.Font.Save("MyFont-CID.cff");
```

#### Convert only a specified set of characters

The [TtfFont.Convert](https://reference.aspose.com/font/net/aspose.font.ttf/ttffont/convert/#convert_3) overload that accepts a collection of character codes allows the glyph set of the resulting font to be restricted. This example requests the glyphs corresponding to the characters A, B, and C.

```csharp
using Aspose.Font;
using Aspose.Font.Ttf;
using System.Collections.Generic;

// 1. Open a TrueType font
TtfFont font = (TtfFont)Font.Open(FontType.TTF, "MyFont.ttf");

// 2. Specify the character codes to include in the converted font
ICollection<uint> limitingCharacterSet = new uint[] { 'A', 'B', 'C' };

// 3. Convert the selected character set to CFF format
Font convertedFont = font.Convert(FontType.CFF, limitingCharacterSet);

// 4. Save the converted font
convertedFont.Save("MyFont-Subset.cff");
```

#### Convert a specified set of characters to CID-keyed CFF with custom options

The [TtfFont.Convert](https://reference.aspose.com/font/net/aspose.font.ttf/ttffont/convert/#convert_1) overload that accepts both a character set and conversion options combines glyph set restriction with CID-keyed CFF conversion and access to the resulting character code to CID mapping.

```csharp
using Aspose.Font;
using Aspose.Font.Ttf;
using Aspose.Font.Conversion;
using System;
using System.Collections.Generic;

// 1. Open a TrueType font
TtfFont font = (TtfFont)Font.Open(FontType.TTF, "MyFont.ttf");

// 2. Specify the character codes and conversion options
ICollection<uint> limitingCharacterSet = new uint[] { 'A', 'B', 'C' };
TtfToCffConversionOptions options = new TtfToCffConversionOptions
{
    GenerateCIDKeyedFont = true,
    CffFontName = "MyFont-Subset-CID"
};

// 3. Convert the selected character set to CID-keyed CFF
TtfToCffConversionResult result = (TtfToCffConversionResult)font.Convert(
    FontType.CFF, limitingCharacterSet, options);

// 4. Display the mapping between character codes and CIDs
foreach (KeyValuePair<uint, uint> entry in result.CodeToCidMap)
{
    Console.WriteLine($"Character code U+{entry.Key:X4}: CID {entry.Value}");
}

// 5. Save the converted font
result.Font.Save("MyFont-Subset-CID.cff");
```

### Brotli Decoding Security

Addressed CVE-2026-111497 in Brotli decoding.

# List of Issues Covering all Changes in this Release
| Key | Summary | Category |
|---|---|---|
| FONTNET-841 | Add support for TTF to CFF conversion. | Feature |
| FONTNET-936 | Address CVE-2026-111497 in Brotli decoding. | Bug |

## Public API and Backwards Incompatible Changes
### Added APIs
* Class [**Aspose.Font.Conversion.ConversionOptions**](https://reference.aspose.com/font/net/aspose.font.conversion/conversionoptions/)
* Constructor [Aspose.Font.Conversion.ConversionOptions](https://reference.aspose.com/font/net/aspose.font.conversion/conversionoptions/conversionoptions/#constructor)
* Class [**Aspose.Font.Conversion.FontConversionResult**](https://reference.aspose.com/font/net/aspose.font.conversion/fontconversionresult/)
* Property [Aspose.Font.Conversion.FontConversionResult.Font](https://reference.aspose.com/font/net/aspose.font.conversion/fontconversionresult/font/)
* Class [**Aspose.Font.Conversion.TtfToCffConversionOptions**](https://reference.aspose.com/font/net/aspose.font.conversion/ttftocffconversionoptions/)
* Constructor [Aspose.Font.Conversion.TtfToCffConversionOptions](https://reference.aspose.com/font/net/aspose.font.conversion/ttftocffconversionoptions/ttftocffconversionoptions/#constructor)
* Property [Aspose.Font.Conversion.TtfToCffConversionOptions.CffFontName](https://reference.aspose.com/font/net/aspose.font.conversion/ttftocffconversionoptions/cfffontname/)
* Property [Aspose.Font.Conversion.TtfToCffConversionOptions.UpdateStringsStrategy](https://reference.aspose.com/font/net/aspose.font.conversion/ttftocffconversionoptions/updatestringsstrategy/)
* Property [Aspose.Font.Conversion.TtfToCffConversionOptions.GenerateCIDKeyedFont](https://reference.aspose.com/font/net/aspose.font.conversion/ttftocffconversionoptions/generatecidkeyedfont/)
* Property [Aspose.Font.Conversion.TtfToCffConversionOptions.Registry](https://reference.aspose.com/font/net/aspose.font.conversion/ttftocffconversionoptions/registry/)
* Property [Aspose.Font.Conversion.TtfToCffConversionOptions.Ordering](https://reference.aspose.com/font/net/aspose.font.conversion/ttftocffconversionoptions/ordering/)
* Property [Aspose.Font.Conversion.TtfToCffConversionOptions.Supplement](https://reference.aspose.com/font/net/aspose.font.conversion/ttftocffconversionoptions/supplement/)
* Class [**Aspose.Font.Conversion.TtfToCffConversionResult**](https://reference.aspose.com/font/net/aspose.font.conversion/ttftocffconversionresult/)
* Property [Aspose.Font.Conversion.TtfToCffConversionResult.CodeToCidMap](https://reference.aspose.com/font/net/aspose.font.conversion/ttftocffconversionresult/codetocidmap/)
* Method [Aspose.Font.Font.Convert(Aspose.Font.FontType,Aspose.Font.Conversion.ConversionOptions)](https://reference.aspose.com/font/net/aspose.font/font/convert/#convert)
* Method [Aspose.Font.Ttf.TtfFont.Convert(Aspose.Font.FontType,System.Collections.Generic.ICollection<System.UInt32>)](https://reference.aspose.com/font/net/aspose.font.ttf/ttffont/convert/#convert_3)
* Method [Aspose.Font.Ttf.TtfFont.Convert(Aspose.Font.FontType,System.Collections.Generic.ICollection<System.UInt32>,Aspose.Font.Conversion.ConversionOptions)](https://reference.aspose.com/font/net/aspose.font.ttf/ttffont/convert/#convert_1)

## Got Queries?
If you have any query related to Aspose.Font for .NET API, please feel free to write to reach us on [Aspose.Font forum](https://forum.aspose.com/c/font/). We'll be glad to assist you with your inquiries.
