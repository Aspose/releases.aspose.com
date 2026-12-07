---
id: "aspose-words-for-net-26-12-release-notes"
slug: "aspose-words-for-net-26-12-release-notes"
linktitle: "Aspose.Words for .NET 26.12 Release Notes"
title: "Aspose.Words for .NET 26.12 Release Notes"
weight: 10
description: "Aspose.Words for .NET 26.12 Release Notes – New Features, Improvements, and Fixes from November 2026"
type: "repository"
layout: "release"
hideChildren: false
toc: false
family_listing_page_title: "Aspose.Words for .NET 26.12 Release Notes"
menuItemWithNoContent: false
---

{{% alert color="primary" %}}

This page contains release notes for [Aspose.Words for .NET 26.12](https://www.nuget.org/packages/Aspose.Words/26.12.0).

{{% /alert %}}


{{% alert color="primary" %}}

A comprehensive description of all methods and properties, along with code examples, is available on the [API reference pages](https://reference.aspose.com/words/net/).

{{% /alert %}}

## Major Features

There are 57 improvements and fixes in this regular monthly release. The most notable are:

- **Document Inspection & Privacy:** Introduced the `Document.RemoveDocumentInformation()` method and the `RemoveDocumentInformationType` enumeration, the counterpart of the Microsoft Word "Inspect Document" feature, to remove comments, revisions, personal information, document properties, custom XML data, headers and footers, hidden text and hidden shapes in a single call.
- **SVG Export:** Added the `SvgTextOutputMode.UseWebFonts` mode that attaches document fonts to the output SVG via CSS `@font-face` rules, as separate files or embedded in Base64, in WOFF or TTF format, so text looks the same on any machine and stays selectable.
- **PDF Export:** Implemented vector export of path gradient fills using PDF shading patterns.
- **Text Layout & Rendering:** Imitated Microsoft Word logic for full justification of paragraphs and for tab stop positions, and fixed text wrapping, underline position, numbering and font selection issues during rendering.
- **HTML Import:** Extended MsoHtml import with section borders and improved import of lists to match Microsoft Word.
- **ODT Import:** Fixed loading of encrypted and digitally signed ODT documents.

## Full List of Issues Covering all Changes in this Release

<details>
<summary>Expand to view the full list of issues.</summary>

|Key|Summary|Category|
| :- | :- | :- |
|WORDSNET-29677|Improve ValidateFormatCode method to handle general format code in different languages.|New Feature
|WORDSNET-29539|Implementing the import section borders in MsoHtml|New Feature
|WORDSNET-29178|Incorrect line wrapping in a justified paragraph|New Feature
|WORDSNET-29176|Tab stop position is incorrect after rendering.|New Feature
|WORDSNET-16506|Implement path gradient fill export in vector form using shading pattern in PDF|New Feature
|WORDSNET-2557|Consider adding RemovePersonalInformation method.|New Feature
|WORDSNET-29837|GdiRenderer: text antialiasing depends on text drawn earlier in the process (GDI+ font cache shared between scaled and unscaled text)|Bug
|WORDSNET-29826|KeyNotFoundException is thrown upon rendering document.|Bug
|WORDSNET-29822|An empty page disappears after conversion to PDF|Bug
|WORDSNET-29815|Text wrapping in SmartArt is incorrect.|Bug
|WORDSNET-29813|Incorrect font is used for rendering roman numbers.|Bug
|WORDSNET-29811|aot_publish.cmd failed with the error EXEC : error Failed to load assembly 'Aspose.Drawing'|Bug
|WORDSNET-29810|aot_publish.cmd doesn't generate native exe file|Bug
|WORDSNET-29808|Text wrapping is incorrect after rendering.|Bug
|WORDSNET-29803|An msub or msubsup followed by an mrow sibling becomes an n-ary operator after inserting MathML|Bug
|WORDSNET-29801|Add net10 support to Aspose.TestBenchmark|Bug
|WORDSNET-29800|Add net10 to words-net-license-tests|Bug
|WORDSNET-29799|Remove unused, update expired lic files in words-net-license-tests|Bug
|WORDSNET-29793|Incorrect font is applied after accepting all revisions.|Bug
|WORDSNET-29789|Add missing "file" to "model" name mappings for built-in table styles|Bug
|WORDSNET-29773|"南" symbol is lost after rendering document.|Bug
|WORDSNET-29771|ArgumentException is thrown upon comparing documents.|Bug
|WORDSNET-29764|Font name with a trailing space skips font substitution and uses the first available font|Bug
|WORDSNET-29761|Investigate whether `CVE-2026-109619` affects Aspose.Words|Bug
|WORDSNET-29756|ResourceLoadingAction.Skip throws when skipping an image referenced from inline SVG|Bug
|WORDSNET-29754|Aspose.Words hangs upon updating fields.|Bug
|WORDSNET-29736|Underline position is incorrect after rendering.|Bug
|WORDSNET-29728|Line of full-width em dashes wraps to a second line in PDF|Bug
|WORDSNET-29717|Automatic numbering detection treats negative numbers as bullets in TXT file|Bug
|WORDSNET-29704|Numbering is changed after rendering document.|Bug
|WORDSNET-29701|Consider warning instead of throwing InvalidOperationException when Timestamping is not supported|Bug
|WORDSNET-29695|NullReferenceException is thrown upon removing SDT.|Bug
|WORDSNET-29667|Data labels appear after converting to PDF when Rotation and Orientation are set to their default values.|Bug
|WORDSNET-29659|FileCorruptedException is thrown upon loading signed ODT document.|Bug
|WORDSNET-29652|Data labels appear after converting to PDF when Position is set to its default value.|Bug
|WORDSNET-29650|InvalidOperationException is thrown upon converting document to MD|Bug
|WORDSNET-29524|HTML to Flat Opc Numbered List issue|Bug
|WORDSNET-29506|Encrypted ODT is loaded as an empty document.|Bug
|WORDSNET-29474|Support font embedding in SVG via @font-face|Bug
|WORDSNET-29458|Formatting of inserted image using DocumentBuilder differs from MS Word's import result.|Bug
|WORDSNET-29175|PDF to DOCX conversion places signature placeholders differently compared to MS Word|Bug
|WORDSNET-29110|Import of MsoHtml list tab stops differs from MS Word's result|Bug
|WORDSNET-29109|Import of MsoHtml list paragraph formatting differs from MS Word's result|Bug
|WORDSNET-29009|Document formatting is changed after open/save RTF document.|Bug
|WORDSNET-28681|Content is mixed in the document after open/save|Bug
|WORDSNET-28223|StackOverflowException is thrown upon loading DOCX document.|Bug
|WORDSNET-27873|HTML import throws FileCorruptedException on valid HTML|Bug
|WORDSNET-27824|StructuredDocumentTagRangeStart.GetChildNodes returns incorrect number of nodes|Bug
|WORDSNET-27630|Document.RemoveBlankPages does not remove blank pages|Bug
|WORDSNET-27437|Numbering is lost after open/save DOC file.|Bug
|WORDSNET-27243|Numbering is lost after open/save DOCX|Bug
|WORDSNET-27224|TOC formatting is incorrect after updating fields.|Bug
|WORDSNET-26409|Bullet symbol is rendered improperly.|Bug
|WORDSNET-25084|Discrepancy in numbering between Word and created PDF files|Bug
|WORDSNET-20303|Incorrect export paragraph just after table into Markdown|Bug
|WORDSNET-19830|NullReferenceException is thrown upon saving to image in Windows Docker container.|Bug
|WORDSNET-18783|TypeInitializationException when using save to rtf in docker container|Bug
</details>

## Public API and Backward Incompatible Changes

This section lists public API changes that were introduced in Aspose.Words 26.12. It includes not only new and obsoleted public methods, but also a description of any changes in the behavior behind the scenes in Aspose.Words which may affect existing code. Any behavior introduced that could be seen as regression and modifies the existing behavior is especially important and is documented here.

### Added feature to embed fonts into SVG output using CSS @font-face rules

Related issue: WORDSNET-29474

Added a new SvgTextOutputMode.UseWebFonts mode that attaches fonts used in the document to the output SVG via CSS @font-face rules, so text looks the same regardless of the fonts installed on the target machine and remains selectable. Fonts can be saved either as separate files or embedded into the SVG in Base64 encoding, in WOFF or TTF format.
{{< highlight csharp >}}
public enum SvgTextOutputMode
{
    /// <summary>
    /// <para>Fonts used in the document are attached to the output SVG via the CSS 3 <c>@font-face</c> at-rule,
    /// so text looks the same regardless of the fonts installed on the target machine.</para>
    ///
    /// <para>Use <see cref="SvgSaveOptions.ExportEmbeddedFonts"/> and <see cref="SvgSaveOptions.FontFormat"/>
    /// to control how the fonts are exported.</para>
    /// </summary>
    UseWebFonts = 3
}

public class SvgSaveOptions
{
    /// <summary>
    /// Specifies whether fonts should be embedded into the SVG document in Base64 encoding.
    /// Default is <see langword="false"/>.
    /// </summary>
    /// <remarks>
    /// <para>Has effect only if <see cref="TextOutputMode"/> is <see cref="SvgTextOutputMode.UseWebFonts"/>.</para>
    ///
    /// <para>By default, fonts are saved as separate files and the <c>@font-face</c> at-rules refer to them.
    /// Use <see cref="ResourcesFolder"/> to specify where the font files are saved. If this option is set
    /// to <see langword="true"/>, fonts are embedded into the <c>@font-face</c> at-rules in Base64 encoding instead.</para>
    /// </remarks>
    public bool ExportEmbeddedFonts { get; set; }

    /// <summary>
    /// Gets or sets <see cref="ExportFontFormat"/> used for font exporting.
    /// Default value is <see cref="ExportFontFormat.Woff"/>.
    /// </summary>
    /// <remarks>
    /// Has effect only if <see cref="TextOutputMode"/> is <see cref="SvgTextOutputMode.UseWebFonts"/>.
    /// </remarks>
    public ExportFontFormat FontFormat { get; set; }
}
{{< /highlight >}}

The existing ResourcesFolder, ResourcesFolderAlias and ResourceSavingCallback properties of SvgSaveOptions now also apply to font files saved in UseWebFonts mode.

This use case explains how to embed fonts into SVG output using CSS @font-face rules:
{{< gist "aspose-words-gists" "9d5c214992b3d914940d54f07c06d166" "use-web-fonts.cs" >}}

### Added new public method Document.RemoveDocumentInformation()

Related issue: WORDSNET-2557

A new RemoveDocumentInformation() public method has been added to Document class:
{{< highlight csharp >}}
/// <summary>
/// Removes the specified kinds of information from the document.
/// </summary>
/// <remarks>
/// <para>This method is the counterpart of the Microsoft Word "Inspect Document" feature and of the
/// Word VBA <c>Document.RemoveDocumentInformation</c> method. It removes the selected kinds of
/// information immediately.</para>
///
/// <para>When <see cref="RemoveDocumentInformationType.RemovePersonalInformation"/> is specified,
/// the <see cref="RemovePersonalInformation"/> flag is set, so that the personal information stays
/// removed on subsequent saves of the document (as Microsoft Word does).</para>
///
/// <para>Not every kind of information that Word can inspect is supported by this edition; see
/// <see cref="RemoveDocumentInformationType"/> for the supported categories.</para>
/// </remarks>
/// <param name="type">Specifies which kinds of information to remove.</param>
public void RemoveDocumentInformation(RemoveDocumentInformationType type)
{{< /highlight >}}

Also a new public enumeration has been added:
{{< highlight csharp >}}
/// <summary>
/// Specifies the kinds of information that can be removed from a document by
/// <see cref="Document.RemoveDocumentInformation(RemoveDocumentInformationType)"/>.
/// </summary>
/// <remarks>
/// <para>This enumeration mirrors a subset of the Word VBA <c>WdRemoveDocInfoType</c> enumeration that
/// corresponds to the "Inspect Document" feature of Microsoft Word.</para>
/// </remarks>
public enum RemoveDocumentInformationType
{
    /// <summary>
    /// Specifies that no information should be removed.
    /// </summary>
    None = 0,

    /// <summary>
    /// Removes all comments, including their replies, from the document.
    /// </summary>
    Comments = 1,

    /// <summary>
    /// Accepts all tracked revisions and turns off revision tracking (as Microsoft Word does).
    /// </summary>
    Revisions = 2,

    /// <summary>
    /// Removes all custom document properties and clears the personal built-in document properties
    /// (author, company, manager, keywords, title, comments, category, content status, hyperlink base,
    /// last saved by) as well as the last printed time.
    /// </summary>
    DocumentProperties = 4,

    /// <summary>
    /// Removes personal information (author, company, manager, last saved by and the e-mail related custom
    /// document properties) and sets the <see cref="Document.RemovePersonalInformation"/> flag, so that the
    /// information stays removed on subsequent saves. The title and the save/create times are left intact.
    /// </summary>
    RemovePersonalInformation = 8,

    /// <summary>
    /// Removes all custom XML data parts from the document.
    /// </summary>
    CustomXmlData = 16,

    /// <summary>
    /// Removes all headers and footers from every section of the document. This also removes
    /// watermarks, because watermarks are stored inside headers and footers.
    /// </summary>
    HeadersFootersAndWatermarks = 32,

    /// <summary>
    /// Removes all runs that are formatted as hidden text (as Microsoft Word does). Hidden paragraph
    /// marks are made visible instead of being removed.
    /// </summary>
    HiddenText = 64,

    /// <summary>
    /// Removes all hidden shapes and group shapes from the document.
    /// </summary>
    HiddenShapes = 128,

    /// <summary>
    /// Removes all supported kinds of information from the document.
    /// </summary>
    All = Comments | Revisions | DocumentProperties | RemovePersonalInformation | CustomXmlData
        | HeadersFootersAndWatermarks | HiddenText | HiddenShapes
}
{{< /highlight >}}

This use case explains how to remove comments, revisions and document properties in a single call:
{{< gist "aspose-words-gists" "9d5c214992b3d914940d54f07c06d166" "remove-document-information.cs" >}}

This use case explains how to remove personal information from the document:
{{< gist "aspose-words-gists" "9d5c214992b3d914940d54f07c06d166" "remove-document-personal-information.cs" >}}

This use case explains how to remove custom XML data, headers, footers and watermarks:
{{< gist "aspose-words-gists" "9d5c214992b3d914940d54f07c06d166" "remove-custom-xml-and-headers-footers.cs" >}}

This use case explains how to remove hidden text and hidden shapes:
{{< gist "aspose-words-gists" "9d5c214992b3d914940d54f07c06d166" "remove-hidden-document-information.cs" >}}

This use case explains how to remove all supported kinds of information from the document:
{{< gist "aspose-words-gists" "9d5c214992b3d914940d54f07c06d166" "remove-all-document-information.cs" >}}