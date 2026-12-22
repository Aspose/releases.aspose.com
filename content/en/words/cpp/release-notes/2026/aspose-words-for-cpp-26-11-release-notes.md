---
id: "aspose-words-for-cpp-26-11-release-notes"
slug: "aspose-words-for-cpp-26-11-release-notes"
linktitle: "Aspose.Words for C++ 26.11 Release Notes"
title: "Aspose.Words for C++ 26.11 Release Notes"
weight: 20
description: "Aspose.Words for C++ 26.11 Release Notes – the latest updates and fixes."
type: "repository"
layout: "release"
hideChildren: false
toc: false
family_listing_page_title: "Aspose.Words for C++ 26.11 Release Notes"
menuItemWithNoContent: false
---

{{% alert color="primary" %}}

This page contains release notes for [Aspose.Words for C++ 26.11](https://www.nuget.org/packages/Aspose.Words.Cpp/26.11.0).

{{% /alert %}}

{{% alert color="primary" %}}

A comprehensive description of all classes, methods, and properties, along with code examples, is available on the [API reference pages](https://reference.aspose.com/words/cpp/).

{{% /alert %}}

## Major Features

There are most notable improvements and fixes in this regular monthly release:

- **Document Import:** Extended document processing capabilities by introducing robust import support for both WordPerfect (`.wpd`) and Hangul Word Processor (`.hwp`) formats, enabling seamless parsing and conversion of legacy and regional document types.
- **Text & Rendering Engine:** Introduced advanced text mapping to automatically substitute symbolic fonts and glyphs with standard Unicode text, ensuring consistent cross-platform rendering and reliable text extraction.
- **Graphics & Fills:** Exposed new public APIs and properties for precise programmatic control over tiled textured fills, allowing developers to fine-tune complex background patterns and visual effects.
- **Collaboration & Markup:** Enhanced visual fidelity by implementing native comment rendering supporting author-specific accent colors (`"by author"`), improving review workflow transparency.
- **PDF Export & Layout:** Optimized chart rendering pipelines—specifically refining scatter chart precision and plot-area layout calculations during DOCX-to-PDF transformations.
- **Table Layouts:** Upgraded table layout engines to accurately compute measurements and text positioning for cells with vertical text orientation.
- **Security & Digital Signatures:** Added the `Auto` default value to the `PdfDigitalSignatureHashAlgorithm` enum, streamlining signature configuration workflows.

## Full List of Issues Covering all Changes in this Release

<details>

<summary>Expand to view the full list of reported issues.</summary>

1. Comments background color is changed after rendering.
2. Imitate MS Word logic for measuring lines in a cell with vertical text direction
3. Provide methods to set tile scales for shapes
4. Support .hwp Hangul Word Processor (binary format)
5. Add support for loading of fields from MsoHtml documents
6. Compressing the first column of the table when converting to PDF
7. Cell spacing is lost after rendering.
8. Table layout is changed after converting to PDF
9. Table layout is changed after rendering.
10. Table with Downward cell orientation looks differently in DOCX and in rendered document.
11. Cell spacing in nested table is lost after rendering document.
12. Width of table columns is incorrect after rendering HTML document.
13. UnsupportedFileFormatException is thrown upon loading DOC file
14. UnsupportedFileFormatException occurs upon loading Word Perfect
15. Aspose.Words throws UnsupportedFileFormatException upon converting WPD documents
16. Text in table's cell is rendered incorrectly
17. Converting a DOCX to PDF gives different results if file is saved to temp DOCX and reloaded
18. Incorrect table rendering from DOCX to PDF (triangular table with auto-sized cells)
19. Additional empty page when saving as PDF
20. DOCX to PDF conversion issue with table rendering
21. Provide API to change Comment Colors in PDF
22. Support HWP file format
23. Add feature to import HWP document into DOM
24. Support conversions from WPD format - Word Perfect
25. Aspose.Words.UnsupportedFileFormatException occurs upon loading a DOC
26. Table goes outside of page in output Pdf
27. UpdateFields does not calculate the page number in TOC field correctly
28. UnsupportedFileFormatException occurs when loading a WordPerfect 6.x DOC into DOM
29. Exception "Unknown file format." when load Doc file
30. Improve comments rendering
31. Consider supporting Corel Word Perfect
32. Disable font substitution upon converting the documents
33. Created VBA module is not shown when saving document as DOTM
34. Investigation: The document cannot be opened after manipulating the metadata
35. Aspose.Word detect differences upon comparing document with itself.
36. CVE-2026-58641 - Updated SkiaSharp to 4.151.2
37. List used in unused style is cleared after Cleanup operation.
38. Font.LineSpacing for AAT-enabled fonts uses OS/2 sTypo metrics instead of hhea
39. Export to XLSX throws the exception
40. Incorrect rendering of specific vertical and horizontal VML paths (lines stretching to the edge of the page)
41. DOCX to RTF: Converting the document raises exception
42. Format code is specified in Russian in chart templates resource.
43. NullReferenceException is thrown upon building document layout.
44. Footnotes/endnotes differs from MS Word's result
45. Import of MsoHtml differs from MS Word's result
46. Import of MsoHtml HtmlBlocks differs from MS Word's result
47. Import of MsoHtml footnotes/endnotes differs from MS Word's result
48. Import of Html notes differs from MS Word's result
49. Image position is shifted right after isertion.
50. NullReferenceException in XLSX export (VisitShapeStart) for a text box with a nested table
51. Line spacing is incorrect after rendering.
52. Paragraph spacing is imported incorrectly from MsoHtml
53. Table row heights and column widths differ after DOCX to PDF conversion between versions 19.10 and 26.6
54. Charts Are Rendered Incorrectly During DOCX to PDF Conversion
55. Legacy Symbol font characters have incorrect Unicode mapping in PDF output
56. TestJira8720("TestJira8720",".doc") fails on Linux with CantCreateBitmapException
57. Line spacing is changed after open/save RTF.
58. Incorrect value order in a radar chart when "Reverse order" is set for the category axis.
59. Distance between a data point and a data label of the radar chart  is incorrect after converting to PDF
60. Aspose.Words hangs and eats memory infinitely upon rendering document.
61. LibreOffice shows a warning when opening password protected ODT generated by Aspose.Words in evaluation mode.
62. The math minus should be used when rendering "minus" in the math formula.
63. NullReferenceException when getting properties or operating with specific DOCX
64. Track Changes Cell Highlighting produces unreadable results after rendering when RevisionColor.ByAuthor is used.
65. Paragraph formatting is changed after open/save DOCX
66. Converting a particular RTF to DOCX produces a document with broken content
67. Incorrect trimming of horizontal axis labels.
68. DOCX to PDF: Symbols missing on Windows
69. Italic effect lost for text
70. Aspose.Words.UnsupportedFileFormatException upon loading a DOC
71. Debug.Assert while try to render table nested in cell with text rotation
72. Assertion in layout when a table is nested in a cell with rotated text
73. Rich text content controls are lost after document comparison
74. Incorrect paragraph space after for a style in AW document model
75. Content control body is removed after comparison
76. Incorrect rendering of Tamil currency symbol (௰௲) during DOCX to PDF conversion
77. DOCX to PDF: invisible glyph variant selectors
78. Border or conditional style is returned improperly.
79. Regression: BoundsInPoints returns large difference for the shape bounds
80. Inconsistency in shape rendering after creating from code.
81. Document crashes after executing AutoOpen VBA macros
82. "\x0081" and "\x0082" characters are inserted as boxes.
83. AutoColor is incorrect in the transparent shape.
84. Aspose.Words hangs upon opening document.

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
- The current release supports Clang 3.9.1 or higher on Linux and only for the x86_x64 platform.
- The current release supports macOS Monterey or later (12.0+) for the 64-bit Intel Mac platform.
