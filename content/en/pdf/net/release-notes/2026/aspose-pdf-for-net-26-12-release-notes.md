---
id: "aspose-pdf-for-net-26-12-release-notes"
slug: "aspose-pdf-for-net-26-12-release-notes"
linktitle: "Aspose.PDF for .NET 26.12"
title: "Aspose.PDF for .NET 26.12"
weight: 120
description: "This page contains new Aspose.PDF for .NET features, enhancements, and bug fixes in 2026, version 26.12."
type: "repository"
layout: "release"
family_listing_page_title: "Aspose.PDF for .NET 26.12"
lastmod: "2026-12-14"
sitemap:
  changefreq: "monthly"
  priority: 0.7
---

{{% alert color="primary" %}}

This page contains release notes information for Aspose.PDF for .NET 26.12.

{{% /alert %}}

## Improvements and Changes

### Features and Enhancements

Aspose.PDF for .NET 26.12 improves the performance of concatenating tagged PDF documents that contain IDTree structures (`PDFNET-63183`). It also improves memory handling during PDF to HTML conversion (`PDFNET-62519`) and resolves a `NotImplementedException` when working with movie annotations (`PDFNET-44275`).

| Issue ID | Summary | Category |
| --- | --- | --- |
| PDFNET-63183 | Improve tagged PDF concatenation performance for documents with IDTree structures | Enhancement |
| PDFNET-62519 | Improve memory handling after PDF to HTML conversion in a web application | Enhancement |
| PDFNET-44275 | Resolve NotImplementedException when working with MovieAnnotation | Enhancement |

### Bug Fixing and Other Changes

| Issue ID | Summary | Category |
| --- | --- | --- |
| PDFNET-63251 | Endnote link is lost when the note moves to another page | Bug |
| PDFNET-63168 | RTL text extraction is not thread-safe | Bug |
| PDFNET-63136 | Loading PDF content throws a "Wrong format of page's content" exception | Bug |
| PDFNET-63104 | Aspose.PDF.Drawing throws a "Not supported image type" exception | Bug |
| PDFNET-63077 | Symbol characters are missing after PDF/A-2u conversion | Bug |
| PDFNET-63058 | BmpDevice.Process throws NullReferenceException for PopupAnnotation | Bug |
| PDFNET-58809 | Japanese characters overlap in PDF to HTML output | Bug |
| PDFNET-45462 | PDF/A file size sometimes increases | Bug |
| PDFNET-45416 | Loading a PDF document hangs | Bug |
| PDFNET-45382 | PDF to image conversion produces incorrect output | Bug |
| PDFNET-45258 | PDF to PPTX conversion adds unnecessary images | Bug |
| PDFNET-45237 | PDF to DOCX conversion misses text | Bug |
| PDFNET-45198 | An extra watermark appears in the output PDF | Bug |
| PDFNET-45094 | HtmlFragment spanning multiple pages is processed incorrectly | Bug |
| PDFNET-45060 | HTML content is split across two lines at a closing bracket | Bug |
| PDFNET-45056 | Adding a GIF with a transparent background produces incorrect output | Bug |
| PDFNET-45055 | Importing comments from an FDF file fails | Bug |
| PDFNET-44922 | A PDF cannot be read correctly in Acrobat after opening and saving | Bug |
| PDFNET-44886 | Text overlaps after replacement | Bug |
| PDFNET-44880 | Table text foreground color is rendered incorrectly | Bug |
| PDFNET-44870 | XFA to AcroForm conversion renders text behind field backgrounds | Bug |
| PDFNET-44866 | FloatingBox height is returned as zero | Bug |
| PDFNET-44852 | PostScript to PDF rendering produces incorrect output | Bug |
| PDFNET-44359 | HTML to PDF conversion renders content incorrectly | Bug |
| PDFNET-44355 | HTML anchor links do not work in the output PDF | Bug |
| PDFNET-44346 | Loading and saving a PDF/A document causes a compliance issue | Bug |
| PDFNET-44308 | IsRowBroken does not work correctly with HtmlFragment content | Bug |
| PDFNET-44285 | SVG to PDF conversion renders lines incorrectly | Bug |
| PDFNET-44160 | The bookmark count is incorrect in the output PDF | Bug |
| PDFNET-44153 | Replacing the first image by name does not work correctly | Bug |
| PDFNET-44150 | PDF to HTML conversion displays text as an image and hides the actual text | Bug |
| PDFNET-40123 | Unable to retrieve hyperlink URIs from a PDF | Bug |

## Public API and Backward Incompatible Changes

No API changes detected between versions.
