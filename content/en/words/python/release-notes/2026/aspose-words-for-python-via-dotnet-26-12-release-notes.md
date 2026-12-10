---
id: "aspose-words-for-python-via-dotnet-26-12-release-notes"
slug: "aspose-words-for-python-via-dotnet-26-12-release-notes"
linktitle: "Aspose.Words for Python via .NET 26.12 Release Notes"
title: "Aspose.Words for Python via .NET 26.12 Release Notes"
weight: 10
description: "Aspose.Words for Python via .NET 26.12 Release Notes – the latest updates and fixes."
type: "repository"
layout: "release"
hideChildren: false
toc: false
family_listing_page_title: "Aspose.Words for Python via .NET 26.12 Release Notes"
menuItemWithNoContent: false
---

{{% alert color="primary" %}}

This page contains release notes for [Aspose.Words for Python via .NET 26.12](https://pypi.org/project/aspose-words/26.12.0/).

{{% /alert %}}


{{% alert color="primary" %}}

A comprehensive description of all methods and properties, along with code examples, is available on the [API reference pages](https://reference.aspose.com/words/python-net/).

{{% /alert %}}

## Major Features

There are 57 improvements and fixes in this regular monthly release. The most notable are:

- **Document Inspection & Privacy:** Introduced the `Document.remove_document_information()` method and the `RemoveDocumentInformationType` enumeration, the counterpart of the Microsoft Word "Inspect Document" feature, to remove comments, revisions, personal information, document properties, custom XML data, headers and footers, hidden text and hidden shapes in a single call.
- **SVG Export:** Added the `SvgTextOutputMode.UseWebFonts` mode that attaches document fonts to the output SVG via CSS `@font-face` rules, as separate files or embedded in Base64, in WOFF or TTF format, so text looks the same on any machine and stays selectable.
- **PDF Export:** Implemented vector export of path gradient fills using PDF shading patterns.
- **Text Layout & Rendering:** Imitated Microsoft Word logic for full justification of paragraphs and for tab stop positions, and fixed text wrapping, underline position, numbering and font selection issues during rendering.
- **HTML Import:** Extended MsoHtml import with section borders and improved import of lists to match Microsoft Word.
- **ODT Import:** Fixed loading of encrypted and digitally signed ODT documents.

## Full List of Issues Covering all Changes in this Release

1. <details><summary>Improve ValidateFormatCode method to handle general format code in different languages.</summary></details>
2. <details><summary>Implementing the import section borders in MsoHtml</summary></details>
3. <details><summary>Incorrect line wrapping in a justified paragraph</summary></details>
4. <details><summary>Tab stop position is incorrect after rendering.</summary></details>
5. <details><summary>Implement path gradient fill export in vector form using shading pattern in PDF</summary></details>
6. <details><summary>Consider adding RemovePersonalInformation method.</summary></details>
7. <details><summary>GdiRenderer: text antialiasing depends on text drawn earlier in the process (GDI+ font cache shared between scaled and unscaled text)</summary></details>
8. <details><summary>KeyNotFoundException is thrown upon rendering document.</summary></details>
9. <details><summary>An empty page disappears after conversion to PDF</summary></details>
10. <details><summary>Text wrapping in SmartArt is incorrect.</summary></details>
11. <details><summary>Incorrect font is used for rendering roman numbers.</summary></details>
12. <details><summary>aot_publish.cmd failed with the error EXEC : error Failed to load assembly 'Aspose.Drawing'</summary></details>
13. <details><summary>aot_publish.cmd doesn't generate native exe file</summary></details>
14. <details><summary>Text wrapping is incorrect after rendering.</summary></details>
15. <details><summary>An msub or msubsup followed by an mrow sibling becomes an n-ary operator after inserting MathML</summary></details>
16. <details><summary>Add net10 support to Aspose.TestBenchmark</summary></details>
17. <details><summary>Add net10 to words-net-license-tests</summary></details>
18. <details><summary>Remove unused, update expired lic files in words-net-license-tests</summary></details>
19. <details><summary>Incorrect font is applied after accepting all revisions.</summary></details>
20. <details><summary>Add missing "file" to "model" name mappings for built-in table styles</summary></details>
21. <details><summary>"南" symbol is lost after rendering document.</summary></details>
22. <details><summary>ArgumentException is thrown upon comparing documents.</summary></details>
23. <details><summary>Font name with a trailing space skips font substitution and uses the first available font</summary></details>
24. <details><summary>Investigate whether `CVE-2026-109619` affects Aspose.Words</summary></details>
25. <details><summary>ResourceLoadingAction.Skip throws when skipping an image referenced from inline SVG</summary></details>
26. <details><summary>Aspose.Words hangs upon updating fields.</summary></details>
27. <details><summary>Underline position is incorrect after rendering.</summary></details>
28. <details><summary>Line of full-width em dashes wraps to a second line in PDF</summary></details>
29. <details><summary>Automatic numbering detection treats negative numbers as bullets in TXT file</summary></details>
30. <details><summary>Numbering is changed after rendering document.</summary></details>
31. <details><summary>Consider warning instead of throwing InvalidOperationException when Timestamping is not supported</summary></details>
32. <details><summary>NullReferenceException is thrown upon removing SDT.</summary></details>
33. <details><summary>Data labels appear after converting to PDF when Rotation and Orientation are set to their default values.</summary></details>
34. <details><summary>FileCorruptedException is thrown upon loading signed ODT document.</summary></details>
35. <details><summary>Data labels appear after converting to PDF when Position is set to its default value.</summary></details>
36. <details><summary>InvalidOperationException is thrown upon converting document to MD</summary></details>
37. <details><summary>HTML to Flat Opc Numbered List issue</summary></details>
38. <details><summary>Encrypted ODT is loaded as an empty document.</summary></details>
39. <details><summary>Support font embedding in SVG via @font-face</summary></details>
40. <details><summary>Formatting of inserted image using DocumentBuilder differs from MS Word's import result.</summary></details>
41. <details><summary>PDF to DOCX conversion places signature placeholders differently compared to MS Word</summary></details>
42. <details><summary>Import of MsoHtml list tab stops differs from MS Word's result</summary></details>
43. <details><summary>Import of MsoHtml list paragraph formatting differs from MS Word's result</summary></details>
44. <details><summary>Document formatting is changed after open/save RTF document.</summary></details>
45. <details><summary>Content is mixed in the document after open/save</summary></details>
46. <details><summary>StackOverflowException is thrown upon loading DOCX document.</summary></details>
47. <details><summary>HTML import throws FileCorruptedException on valid HTML</summary></details>
48. <details><summary>StructuredDocumentTagRangeStart.GetChildNodes returns incorrect number of nodes</summary></details>
49. <details><summary>Document.RemoveBlankPages does not remove blank pages</summary></details>
50. <details><summary>Numbering is lost after open/save DOC file.</summary></details>
51. <details><summary>Numbering is lost after open/save DOCX</summary></details>
52. <details><summary>TOC formatting is incorrect after updating fields.</summary></details>
53. <details><summary>Bullet symbol is rendered improperly.</summary></details>
54. <details><summary>Discrepancy in numbering between Word and created PDF files</summary></details>
55. <details><summary>Incorrect export paragraph just after table into Markdown</summary></details>
56. <details><summary>NullReferenceException is thrown upon saving to image in Windows Docker container.</summary></details>
57. <details><summary>TypeInitializationException when using save to rtf in docker container</summary></details>

## Public API and Backward Incompatible Changes

This section lists public API changes that were introduced in Aspose.Words for Python via .NET 26.12. It includes not only new and obsoleted public methods, but also a description of any changes in the behavior behind the scenes in Aspose.Words which may affect existing code. Any behavior introduced that could be seen as regression and modifies the existing behavior is especially important and is documented here.

### Added feature to embed fonts into SVG output using CSS @font-face rules

Added a new **use_web_fonts** mode that attaches fonts used in the document to the output SVG via CSS @font-face rules, so text looks the same regardless of the fonts installed on the target machine and remains selectable. Fonts can be saved either as separate files or embedded into the SVG in Base64 encoding, in WOFF or TTF format.

- New **use_web_fonts** public property has been added to **SvgTextOutputMode** class.
- New **export_embedded_fonts** public property has been added to **SvgSaveOptions** class.
- New **font_format** public property has been added to **SvgSaveOptions** class.



### Added new public method Document.remove_document_information()

A new **remove_document_information()** public method has been added to **Document** class.

Also a new public enumeration has been added:

- **RemoveDocumentInformationType** class

  - `None = 0`
    Specifies that no information should be removed.

  - `Comments = 1`
    Removes all comments, including their replies, from the document.

  - `Revisions = 2`
    Accepts all tracked revisions and turns off revision tracking (as Microsoft Word does).

  - `DocumentProperties = 4`
    Removes all custom document properties and clears the personal built-in document properties (author, company, manager, keywords, title, comments, category, content status, last printed time).

  - `RemovePersonalInformation = 8`
    Removes personal information (author, company, manager, last saved by and the e-mail related custom document properties) and sets the **remove_personal_information** flag, so that the information stays removed on subsequent saves. The title and the save/create times are left intact.

  - `CustomXmlData = 16`
    Removes all custom XML data parts from the document.

  - `HeadersFootersAndWatermarks = 32`
    Removes all headers and footers from every section of the document. This also removes watermarks, because watermarks are stored inside headers and footers.

  - `HiddenText = 64`
    Removes all runs that are formatted as hidden text (as Microsoft Word does). Hidden paragraph marks are made visible instead of being removed.

  - `HiddenShapes = 128`
    Removes all hidden shapes and group shapes from the document.

  - `All = Comments | Revisions | DocumentProperties | RemovePersonalInformation | CustomXmlData | HeadersFootersAndWatermarks | HiddenText | HiddenShapes`
    Removes all supported kinds of information from the document.
