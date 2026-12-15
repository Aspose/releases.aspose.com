---
id: "aspose-words-for-nodejs-via-net-26-12-release-notes"
slug: "aspose-words-for-nodejs-via-net-26-12-release-notes"
linktitle: "Aspose.Words for Node.js via .NET 26.12 Release Notes"
title: "Aspose.Words for Node.js via .NET 26.12 Release Notes"
weight: 20
description: "Aspose.Words for Node.js via .NET 26.12 Release Notes – the latest updates and fixes."
type: "repository"
layout: "release"
hideChildren: false
toc: false
family_listing_page_title: "Aspose.Words for Node.js via .NET 26.12 Release Notes"
menuItemWithNoContent: false
---

{{% alert color="primary" %}}

This page contains release notes for [Aspose.Words for Node.js via .NET 26.12](https://www.npmjs.com/package/@aspose/words).

{{% /alert %}}


## Major Features

There are 81 improvements and fixes in this regular monthly release. The most notable are:

- **Document Inspection & Privacy:** Introduced the `document.removeDocumentInformation()` method and the `RemoveDocumentInformationType` enumeration, the counterpart of the Microsoft Word "Inspect Document" feature, to remove comments, revisions, personal information, document properties, custom XML data, headers and footers, hidden text and hidden shapes in a single call.
- **SVG Export:** Added the `SvgTextOutputMode.UseWebFonts` mode that attaches document fonts to the output SVG via CSS `@font-face` rules, as separate files or embedded in Base64, in WOFF or TTF format, so text looks the same on any machine and stays selectable.
- **PDF Export:** Implemented vector export of path gradient fills using PDF shading patterns.
- **Text Layout & Rendering:** Imitated Microsoft Word logic for full justification of paragraphs and for tab stop positions, and fixed text wrapping, underline position, numbering and font selection issues during rendering.
- **HTML Import:** Extended MsoHtml import with section borders and improved import of lists to match Microsoft Word.
- **ODT Import:** Fixed loading of encrypted and digitally signed ODT documents.

<details>
<summary>Expand to view the full list of issues.</summary>

|Summary|Category|
| :- | :- |
|Improve validateFormatCode method to handle general format code in different languages.|New Feature
|Implementing the import section borders in MsoHtml|New Feature
|Incorrect line wrapping in a justified paragraph|New Feature
|Tab stop position is incorrect after rendering.|New Feature
|Implement path gradient fill export in vector form using shading pattern in PDF|New Feature
|Consider adding removePersonalInformation method.|New Feature
|GdiRenderer: text antialiasing depends on text drawn earlier in the process (GDI+ font cache shared between scaled and unscaled text)|Bug
|KeyNotFoundException is thrown upon rendering document.|Bug
|An empty page disappears after conversion to PDF|Bug
|Text wrapping in SmartArt is incorrect.|Bug
|Incorrect font is used for rendering roman numbers.|Bug
|aot_publish.cmd failed with the error EXEC : error Failed to load assembly 'Aspose.Drawing'|Bug
|aot_publish.cmd doesn't generate native exe file|Bug
|Text wrapping is incorrect after rendering.|Bug
|An msub or msubsup followed by an mrow sibling becomes an n-ary operator after inserting MathML|Bug
|Remove unused, update expired lic files in words-net-license-tests|Bug
|Incorrect font is applied after accepting all revisions.|Bug
|Add missing "file" to "model" name mappings for built-in table styles|Bug
|"南" symbol is lost after rendering document.|Bug
|ArgumentException is thrown upon comparing documents.|Bug
|Font name with a trailing space skips font substitution and uses the first available font|Bug
|Investigate whether `CVE-2026-109619` affects Aspose.Words|Bug
|ResourceLoadingAction.Skip throws when skipping an image referenced from inline SVG|Bug
|Aspose.Words hangs upon updating fields.|Bug
|Underline position is incorrect after rendering.|Bug
|Line of full-width em dashes wraps to a second line in PDF|Bug
|Automatic numbering detection treats negative numbers as bullets in TXT file.|Bug
|Numbering is changed after rendering document.|Bug
|Consider warning instead of throwing InvalidOperationException when Timestamping is not supported|Bug
|NullReferenceException is thrown upon removing SDT.|Bug
|Data labels appear after converting to PDF when Rotation and Orientation are set to their default values.|Bug
|FileCorruptedException is thrown upon loading signed ODT document.|Bug
|Data labels appear after converting to PDF when Position is set to its default value.|Bug
|InvalidOperationException is thrown upon converting document to MD|Bug
|HTML to Flat Opc Numbered List issue|Bug
|Encrypted ODT is loaded as an empty document.|Bug
|Support font embedding in SVG via @font-face|Bug
|Formatting of inserted image using DocumentBuilder differs from MS Word's import result.|Bug
|PDF to DOCX conversion places signature placeholders differently compared to MS Word|Bug
|Import of MsoHtml list tab stops differs from MS Word's result|Bug
|Import of MsoHtml list paragraph formatting differs from MS Word's result|Bug
|Document formatting is changed after open/save RTF document.|Bug
|Content is mixed in the document after open/save|Bug
|StackOverflowException is thrown upon loading DOCX document.|Bug
|HTML import throws FileCorruptedException on valid HTML|Bug
|structuredDocumentTagRangeStart.getChildNodes returns incorrect number of nodes|Bug
|document.removeBlankPages does not remove blank pages|Bug
|Numbering is lost after open/save DOC file.|Bug
|Numbering is lost after open/save DOCX|Bug
|TOC formatting is incorrect after updating fields.|Bug
|Bullet symbol is rendered improperly.|Bug
|Discrepancy in numbering between Word and created PDF files|Bug
|Incorrect export paragraph just after table into Markdown|Bug
|NullReferenceException is thrown upon saving to image in Windows Docker container.|Bug
|TypeInitializationException when using save to rtf in docker container|Bug


</details>
