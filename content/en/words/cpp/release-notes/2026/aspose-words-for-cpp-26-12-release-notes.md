---
id: "aspose-words-for-cpp-26-12-release-notes"
slug: "aspose-words-for-cpp-26-12-release-notes"
linktitle: "Aspose.Words for C++ 26.12 Release Notes"
title: "Aspose.Words for C++ 26.12 Release Notes"
weight: 10
description: "Aspose.Words for C++ 26.12 Release Notes – the latest updates and fixes."
type: "repository"
layout: "release"
hideChildren: false
toc: false
family_listing_page_title: "Aspose.Words for C++ 26.12 Release Notes"
menuItemWithNoContent: false
---

{{% alert color="primary" %}}

This page contains release notes for [Aspose.Words for C++ 26.12](https://www.nuget.org/packages/Aspose.Words.Cpp/26.12.0).

{{% /alert %}}

{{% alert color="primary" %}}

A comprehensive description of all classes, methods, and properties, along with code examples, is available on the [API reference pages](https://reference.aspose.com/words/cpp/).

{{% /alert %}}

## Major Features

There are most notable improvements and fixes in this regular monthly release:

- **Document Inspection & Privacy:** Introduced the `Document.RemoveDocumentInformation()` method and the `RemoveDocumentInformationType` enumeration, the counterpart of the Microsoft Word "Inspect Document" feature, to remove comments, revisions, personal information, document properties, custom XML data, headers and footers, hidden text and hidden shapes in a single call.
- **SVG Export:** Added the `SvgTextOutputMode.UseWebFonts` mode that attaches document fonts to the output SVG via CSS `@font-face` rules, as separate files or embedded in Base64, in WOFF or TTF format, so text looks the same on any machine and stays selectable.
- **PDF Export:** Implemented vector export of path gradient fills using PDF shading patterns.
- **Text Layout & Rendering:** Imitated Microsoft Word logic for full justification of paragraphs and for tab stop positions, and fixed text wrapping, underline position, numbering and font selection issues during rendering.
- **HTML Import:** Extended MsoHtml import with section borders and improved import of lists to match Microsoft Word.
- **ODT Import:** Fixed loading of encrypted and digitally signed ODT documents.

## Full List of Issues Covering all Changes in this Release

<details>

<summary>Expand to view the full list of reported issues.</summary>

1. Improve ValidateFormatCode method to handle general format code in different languages.
2. Implementing the import section borders in MsoHtml
3. Incorrect line wrapping in a justified paragraph
4. Tab stop position is incorrect after rendering.
5. Implement path gradient fill export in vector form using shading pattern in PDF
6. Consider adding RemovePersonalInformation method.
7. GdiRenderer: text antialiasing depends on text drawn earlier in the process (GDI+ font cache shared between scaled and unscaled text)
8. An empty page disappears after conversion to PDF
9. Text wrapping in SmartArt is incorrect.
10. Incorrect font is used for rendering roman numbers.
11. Text wrapping is incorrect after rendering.
12. An msub or msubsup followed by an mrow sibling becomes an n-ary operator after inserting MathML
13. Incorrect font is applied after accepting all revisions.
14. Add missing \"file\" to \"model\" name mappings for built-in table styles
15. "\u5357" symbol is lost after rendering document.
16. Font name with a trailing space skips font substitution and uses the first available font
17. Investigate whether `CVE-2026-109619` affects Aspose.Words
18. ResourceLoadingAction.Skip throws when skipping an image referenced from inline SVG
19. Aspose.Words hangs upon updating fields.
20. Underline position is incorrect after rendering.
21. Line of full-width em dashes wraps to a second line in PDF
22. Automatic numbering detection treats negative numbers as bullets in TXT file
23. Numbering is changed after rendering document.
24. Consider warning instead of throwing InvalidOperationException when Timestamping is not supported
25. NullReferenceException is thrown upon removing SDT.
26. Data labels appear after converting to PDF when Rotation and Orientation are set to their default values.
27. FileCorruptedException is thrown upon loading signed ODT document.
28. Data labels appear after converting to PDF when Position is set to its default value.
29. InvalidOperationException is thrown upon converting document to MD
30. HTML to Flat Opc Numbered List issue
31. Encrypted ODT is loaded as an empty document.
32. Support font embedding in SVG via @font-face
33. Formatting of inserted image using DocumentBuilder differs from MS Word's import result.
34. Import of MsoHtml list tab stops differs from MS Word's result
35. Import of MsoHtml list paragraph formatting differs from MS Word's result
36. Document formatting is changed after open/save RTF document.
37. Content is mixed in the document after open/save
38. StackOverflowException is thrown upon loading DOCX document.
39. HTML import throws FileCorruptedException on valid HTML
40. StructuredDocumentTagRangeStart.GetChildNodes returns incorrect number of nodes
41. Document.RemoveBlankPages does not remove blank pages
42. Numbering is lost after open/save DOC file.
43. Numbering is lost after open/save DOCX
44. TOC formatting is incorrect after updating fields.
45. Bullet symbol is rendered improperly.
46. Discrepancy in numbering between Word and created PDF files
47. Incorrect export paragraph just after table into Markdown
48. NullReferenceException is thrown upon saving to image in Windows Docker container.
49. TypeInitializationException when using save to rtf in docker container

</details>

## Limitations and API Differences

Aspose.Words for C++ has some differences as compared to its equivalent .NET version of the API. This section contains information about all such functionality that is not available in the current release. The missing features will be added in future releases.

- The current release does not support Metered license.
- The current release does not support LINQ and Reporting features.
- The current release does not support Aspose.LLM integration or related LLaMA-based features.
- The current release does not support OpenGL 3D Shapes rendering.
- The current release does not support loading PDF documents.
- The current release does not support printing.
- The current release has limited support for database features. C++ doesn't have a common API for DB like .NET System.Data.
- The current release supports Microsoft Visual C++ version 2019 or higher.
- The current release supports Clang 3.9.1 or higher on Linux and only for the x86_64 platform.
- The current release supports macOS Monterey or later (12.0+) on 64-bit Intel (x86_64) and Apple Silicon (ARM64) Macs.
