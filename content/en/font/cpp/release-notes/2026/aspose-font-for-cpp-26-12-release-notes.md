---
id: "aspose-font-for-cpp-26-12-release-notes"
slug: "aspose-font-for-cpp-26-12-release-notes"
linktitle: "Aspose.Font for C++ 26.12 Release Notes"
title: "Aspose.Font for C++ 26.12 Release Notes"
description: C++ APIs to manipulate and font files. This page contains new Aspose.Font for C++ features, enhancement, and bug fixes in 2026, version 26.12.
productName: "Aspose.Font for C++"
weight: 1
type: "repository"
layout: "release"
hideChildren: false
toc: true
family_listing_page_title: "Aspose.Font for C++ 26.12 Release Notes"
---

## Major Features

### TTF to CFF Font Conversion

Added support for converting TrueType (TTF) fonts to Compact Font Format (CFF). The new conversion API supports both non-CID-keyed and CID-keyed CFF fonts, allows conversion options to be specified, and provides a mapping between source character codes and destination CIDs for CID-keyed CFF fonts.

The `TtfFont.Convert()` overloads also allow the glyph set of the resulting font to be restricted to a specified collection of character codes.


## Public API and Backwards Incompatible Changes
### Added APIs
* Class [**Aspose.Font.Conversion.ConversionOptions**](https://reference.aspose.com/font/cpp/aspose.font.conversion/conversionoptions/)

* Class [**Aspose.Font.Conversion.FontConversionResult**](https://reference.aspose.com/font/cpp/aspose.font.conversion/fontconversionresult/)
* Property [Aspose.Font.Conversion.FontConversionResult.get_Font](https://reference.aspose.com/font/cpp/aspose.font.conversion/fontconversionresult/get_font/)
* Class [**Aspose.Font.Conversion.TtfToCffConversionOptions**](https://reference.aspose.com/font/cpp/aspose.font.conversion/ttftocffconversionoptions/)
* Constructor [Aspose.Font.Conversion.TtfToCffConversionOptions](https://reference.aspose.com/font/cpp/aspose.font.conversion/ttftocffconversionoptions/ttftocffconversionoptions/#constructor)
* Property [Aspose.Font.Conversion.TtfToCffConversionOptions.get_CffFontName](https://reference.aspose.com/font/cpp/aspose.font.conversion/ttftocffconversionoptions/get_cfffontname/)
* Property [Aspose.Font.Conversion.TtfToCffConversionOptions.set_CffFontName](https://reference.aspose.com/font/cpp/aspose.font.conversion/ttftocffconversionoptions/set_cfffontname/)
* Property [Aspose.Font.Conversion.TtfToCffConversionOptions.get_UpdateStringsStrategy](https://reference.aspose.com/font/cpp/aspose.font.conversion/ttftocffconversionoptions/get_updatestringsstrategy/)
* Property [Aspose.Font.Conversion.TtfToCffConversionOptions.set_UpdateStringsStrategy](https://reference.aspose.com/font/cpp/aspose.font.conversion/ttftocffconversionoptions/set_updatestringsstrategy/)
* Property [Aspose.Font.Conversion.TtfToCffConversionOptions.get_GenerateCIDKeyedFont](https://reference.aspose.com/font/cpp/aspose.font.conversion/ttftocffconversionoptions/get_generatecidkeyedfont/)
* Property [Aspose.Font.Conversion.TtfToCffConversionOptions.set_GenerateCIDKeyedFont](https://reference.aspose.com/font/cpp/aspose.font.conversion/ttftocffconversionoptions/set_generatecidkeyedfont/)
* Property [Aspose.Font.Conversion.TtfToCffConversionOptions.get_Registry](https://reference.aspose.com/font/cpp/aspose.font.conversion/ttftocffconversionoptions/get_registry/)
* Property [Aspose.Font.Conversion.TtfToCffConversionOptions.set_Registry](https://reference.aspose.com/font/cpp/aspose.font.conversion/ttftocffconversionoptions/set_registry/)
* Property [Aspose.Font.Conversion.TtfToCffConversionOptions.get_Ordering](https://reference.aspose.com/font/cpp/aspose.font.conversion/ttftocffconversionoptions/get_ordering/)
* Property [Aspose.Font.Conversion.TtfToCffConversionOptions.set_Ordering](https://reference.aspose.com/font/cpp/aspose.font.conversion/ttftocffconversionoptions/set_ordering/)
* Property [Aspose.Font.Conversion.TtfToCffConversionOptions.get_Supplement](https://reference.aspose.com/font/cpp/aspose.font.conversion/ttftocffconversionoptions/get_supplement/)
* Property [Aspose.Font.Conversion.TtfToCffConversionOptions.set_Supplement](https://reference.aspose.com/font/cpp/aspose.font.conversion/ttftocffconversionoptions/set_supplement/)
* Class [**Aspose.Font.Conversion.TtfToCffConversionResult**](https://reference.aspose.com/font/cpp/aspose.font.conversion/ttftocffconversionresult/)
* Property [Aspose.Font.Conversion.TtfToCffConversionResult.get_CodeToCidMap](https://reference.aspose.com/font/cpp/aspose.font.conversion/ttftocffconversionresult/get_codetocidmap/)
* Method [Aspose.Font.Font.Convert(Aspose.Font.FontType,Aspose.Font.Conversion.ConversionOptions)](https://reference.aspose.com/font/cpp/aspose.font/font/convert/#convert)
* Method [Aspose.Font.Ttf.TtfFont.Convert(Aspose.Font.FontType,System.Collections.Generic.ICollection<System.UInt32>)](https://reference.aspose.com/font/cpp/aspose.font.ttf/ttffont/convert/#convert_3)
* Method [Aspose.Font.Ttf.TtfFont.Convert(Aspose.Font.FontType,System.Collections.Generic.ICollection<System.UInt32>,Aspose.Font.Conversion.ConversionOptions)](https://reference.aspose.com/font/cpp/aspose.font.ttf/ttffont/convert/#convert_1)

## Got Queries?
If you have any query related to Aspose::Font for C++ API, please feel free to write to reach us on [Aspose.Font forum](https://forum.aspose.com/c/font/). We'll be glad to assist you with your inquiries.
