---
id: "aspose-pdf-for-cpp-26-12-release-notes"
slug: "aspose-pdf-for-cpp-26-12-release-notes"
linktitle: "Aspose.PDF for C++ 26.12 Release Notes"
title: "Aspose.PDF for C++ 26.12 Release Notes"
weight: 10
description: "This article decsribes changes and updates in version 26.12 of Aspose.PDF for C++ library"
type: "repository"
layout: "release"
family_listing_page_title: "Aspose.PDF for C++ 26.12 Release Notes"
lastmod: "2026-12-18"
---

{{% alert color="primary" %}}

This page contains release notes information for Aspose.PDF for C++ 26.12.

{{% /alert %}}

## Changes and Improvements

The new version of Aspose.PDF for C++ has a codebase of Aspose.PDF for .Net 26.12.

### Faster Document Processing

Several operations have become significantly faster:

* Concatenating tagged PDF documents that contain IDTree structures is faster.
* Concatenating documents with PdfFileEditor is many times faster when the documents share images and other streams, because duplicate streams are now detected without decoding them.
* Form fields with JavaScript actions reuse one JavaScript engine per document, which roughly halves the time of flattening such forms.
* Converting documents with many inline images to PDF/A is faster and uses less memory.
* Generating documents with many text paragraphs no longer rewrites unchanged page boxes for every paragraph.

### Reduced Memory Usage

Memory is now released properly after PDF to HTML conversion. Enumerating embedded files no longer keeps a full in-memory copy of every attachment: only the beginning of each file is read for the security check. Several memory leaks have been fixed, including leaks caused by cyclic references between documents, pages, text fragments and footnote/endnote links, and by internal text replacement caches that were kept after the document was disposed.

### Improved PDF/A Conversion

* Text drawn with CMYK colors no longer turns white after conversion to PDF/A.
* Symbol characters of symbolic TrueType fonts are no longer lost after conversion to PDF/A-2u.

### Linux Fixes

* XSL-FO to PDF conversion and some other operations no longer fail with KeyNotFoundException on Linux builds made with clang, which was caused by the initialization order of static data.
* When fontconfig substitutes a missing font with another one, the substitute is no longer reported as the requested font family, so Aspose.PDF can choose a proper fallback font.

### Other Fixes

* Extraction of right-to-left text (Hebrew, Arabic, Persian) is now thread-safe.
* Loading page content no longer throws the "Wrong format of page's content" exception for some documents with annotations.
* Japanese vertical text no longer overlaps in PDF to HTML output.
* An endnote link is no longer lost when the note moves to another page.
* Fixed a possible crash when a null string is written to the trace output.

## Public API and Backward Incompatible Changes

### Added API

No public API was added in this release.

### Removed API

No public API was removed in this release.

Complete details of API can be referenced from [Aspose.PDF for C++ API Reference Guide](https://reference.aspose.com/pdf/cpp).
