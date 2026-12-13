---
id: "aspose-css-for-net-26-12-0-release-notes"
slug: "aspose-css-for-net-26-12-0-release-notes"
linktitle: "Aspose.CSS for .NET 26.12.0 Release Notes"
title: "Aspose.CSS for .NET 26.12.0 Release Notes"
weight: 10
description: "Aspose.CSS for .NET 26.12.0 is a maintenance release. It gives every failure a plain message with a stable code, converts large documents faster and improves rendering and scripting."
type: "repository"
layout: "release"
---

Aspose.CSS for .NET 26.12.0 is a maintenance release. It gives every failure a plain message with a stable code, converts large documents faster and improves rendering and scripting.

**Package references**<br>
Aspose.CSS for .NET 26.12.0 [NuGet](https://www.nuget.org/packages/Aspose.CSS/)

## Improvements and Changes

- Failure messages are plain English and carry a stable code of the form `CSS-<Kind>-<number>`, for example `CSS-InvalidArgument-0019`. No internal engine text appears in a message.
- A font file added with `AddFontFile` that does not exist fails the conversion with `CSS-InvalidArgument-0019` ("The font file {0} was not found.").
- An exception thrown by your own `IFontProvider` is reported as a `ConversionException` that keeps your exception as its cause.
- `ConversionLimits.TotalMilliseconds` now defaults to 600,000 ms (10 minutes). It was 60,000 ms.
- PDF output embeds only the glyphs that are drawn, so PDF files that use large fonts are smaller.
- The CSS `mask` property that refers to an SVG `mask` element is drawn.
- `overflow` given through `var()` with two keywords no longer stops a conversion.
- `:valid` and `:invalid` match on `input` and `textarea` elements.
- Right-to-left text with `letter-spacing` is painted.
- `text-decoration-color` given as a system colour is honoured.
- Speed: documents with inline SVG repeated on many pages, long decorated lines, large flex layouts, style sheets with very long `url()` values or `data:` web fonts, and tags with many attributes convert faster. The embedded fallback fonts are read once per process.
- JavaScript: numbers, dates and times that page scripts print with `toLocaleString`, `toLocaleDateString` or `toLocaleTimeString`, and strings they compare with `localeCompare`, now follow US English on every machine and in every product, whatever language the machine is set to or the script asks for (for example `1,234.5` and `1/5/2024, 1:07:09 PM`); dates and times still use the machine's time zone. A page script that sorts several thousand strings with `localeCompare` may now reach the script memory limit.
- JavaScript: a canvas fill with a pattern, and a call of `transferToImageBitmap`, no longer end the process.
- JavaScript: page scripts are isolated from the script host's own objects. `document.getElementById` and child inserts from scripts are faster.

## Documentation and Resources

- [Product page](https://products.aspose.com/css/net/)
- [Documentation](https://docs.aspose.com/css/net/)
- [API reference](https://reference.aspose.com/css/net/)
- [Support forum](https://forum.aspose.com/c/css/55)
