---
id: "aspose-font-for-javascript-via-cpp-26-12-release-notes"
slug: "aspose-font-for-javascript-via-cpp-26-12-release-notes"
linktitle: "Aspose.Font for JavaScript via C++ 26.12 Release Notes"
title: "Aspose.Font for JavaScript via C++ 26.12 Release Notes"
description: "Explore 11 new functions in Aspose.Font for JavaScript via C++ 26.12 for measuring text, inspecting glyphs, and editing TrueType name records."
productName: "Aspose.Font for JavaScript via C++"
weight: 40
type: "repository"
layout: "release"
hideChildren: false
toc: true
family_listing_page_title: "Aspose.Font for JavaScript via C++ 26.12 Release Notes"
---

## Improvements and Changes

Aspose.Font for JavaScript via C++ 26.12 adds 11 functions for TrueType fonts. You can now measure a line of text before drawing it, inspect individual glyphs and kerning pairs, and edit localized font names without overwriting the original file.

## Public API Changes

### Text and glyph metrics

| Function | Description |
| --- | --- |
| [AsposeFontMeasureString](https://reference.aspose.com/font/javascript-cpp/glyph/asposefontmeasurestring/) | Measure the width of a Unicode string at a given font size. |
| [AsposeFontGetScaledMetrics](https://reference.aspose.com/font/javascript-cpp/glyph/asposefontgetscaledmetrics/) | Get the ascender, descender, and typographic line metrics at a given font size. |
| [AsposeFontGetGlyphId](https://reference.aspose.com/font/javascript-cpp/glyph/asposefontgetglyphid/) | Map a Unicode code point to a glyph ID in the selected font. |
| [AsposeFontGetGlyphWidth](https://reference.aspose.com/font/javascript-cpp/glyph/asposefontgetglyphwidth/) | Read the horizontal advance of a glyph in font units. |
| [AsposeFontGetGlyphBBox](https://reference.aspose.com/font/javascript-cpp/glyph/asposefontgetglyphbbox/) | Get the bounding box reported for a glyph, with minimum and maximum coordinates on both axes. |
| [AsposeFontGetGlyphPath](https://reference.aspose.com/font/javascript-cpp/glyph/asposefontgetglyphpath/) | Read a glyph outline as move, line, cubic curve, and close commands. |
| [AsposeFontGetKerning](https://reference.aspose.com/font/javascript-cpp/glyph/asposefontgetkerning/) | Get the spacing adjustment for an ordered pair of Unicode code points. |

Use `AsposeFontMeasureString` for text at a specific size and `AsposeFontGetGlyphWidth` for an unscaled glyph advance. The glyph and kerning functions accept Unicode code points, such as `"A".codePointAt(0)`.

### TrueType name records

| Function | Description |
| --- | --- |
| [AsposeFontUpdateName](https://reference.aspose.com/font/javascript-cpp/metadata/asposefontupdatename/) | Replace the text of name records that match a platform, encoding, name ID, and language. |
| [AsposeFontDeleteName](https://reference.aspose.com/font/javascript-cpp/metadata/asposefontdeletename/) | Remove name records that match a platform, encoding, name ID, and language. |
| [AsposeFontUpdateNamesByNameId](https://reference.aspose.com/font/javascript-cpp/metadata/asposefontupdatenamesbynameid/) | Replace the text of all records with the same name ID across platforms and languages. |
| [AsposeFontDeleteNamesByNameId](https://reference.aspose.com/font/javascript-cpp/metadata/asposefontdeletenamesbynameid/) | Remove all records with the specified name ID across platforms and languages. |

Each edit creates a separate TTF file. On success, `fileNameResult` contains the path to the edited copy in the virtual file system. Check `errorCode` before using the result.

## Example

After `AsposeFontforJS.js` initializes, use a file input to measure "AVenue" at size 24 and download a copy of the font with an updated US English full name.

```html
<input type="file" id="font" accept=".ttf">
```

```js
document.getElementById("font").onchange = async event => {
    const file = event.target.files[0];
    if (!file) return;

    const buffer = await file.arrayBuffer();
    const measured = AsposeFontMeasureString(buffer, file.name, "AVenue", 24);
    if (measured.errorCode) return console.error(measured.errorText);
    console.log("Text width", measured.width);

    // Reuse the font already loaded in the virtual file system.
    const edited = AsposeFontUpdateName(
        undefined, file.name, Module.TtfNameTablePlatformId.Microsoft, 1,
        Module.TtfNameTableNameId.FullName, 1033, "Example Regular"
    );
    if (edited.errorCode) return console.error(edited.errorText);
    DownloadFile(edited.fileNameResult, "font/ttf");
};
```
