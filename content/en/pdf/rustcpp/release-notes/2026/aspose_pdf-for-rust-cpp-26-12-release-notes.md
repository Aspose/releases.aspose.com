---
id: "aspose_pdf-for-rust-cpp-26-12-release-notes"
slug: "aspose_pdf-for-rust-cpp-26-12-release-notes"
linktitle: "Aspose.PDF for Rust via C++ 26.12 Release Notes"
title: "Aspose.PDF for Rust via C++ 26.12 Release Notes"
weight: 120
description: "This article decsribes changes and updates in version 26.12 of Aspose.PDF for Rust via C++"
type: "repository"
layout: "release"
family_listing_page_title: "Aspose.PDF for Rust via C++ 26.12 Release Notes"
lastmod: "2026-12-22"
---

{{% alert color="primary" %}}

This page contains release notes information for Aspose.PDF for Rust via C++ 26.12

{{% /alert %}}

## Public API and Backward Incompatible Changes

### Added APIs

Core PDF:
* **get_fonts** - Return list fonts' names from a PDF-document

### Removed APIs

No APIs were removed in this release.

### Native library archives

The native libraries in the `lib` folder are now compressed with Zstandard (`.zst`) instead of bzip2 (`.bz2`). This makes the archives smaller and faster to unpack.

* **Installation from GitHub or the Aspose website:** no changes are required, the build script unpacks the library automatically.
* **Installation from crates.io, or with `ASPOSE_PDF_LIB_DIR`:** download the `.zst` and `.zst.sha256` files for your platform from the [`lib` folder of this release](https://github.com/aspose-pdf/aspose-pdf-rust-cpp/tree/v1.26.12/lib). On Windows, also download the updated `.lib` file.
* **When upgrading:** delete the previously unpacked `.dll`, `.so` or `.dylib` from your library folder. Otherwise, the build script will keep using the old version.
* **Version 1.26.11 and earlier** still require `.bz2` archives. Get them from the `lib` folder of the matching tag, for example [v1.26.11](https://github.com/aspose-pdf/aspose-pdf-rust-cpp/tree/v1.26.11/lib).

Complete details of API can be referenced from [Aspose.PDF for Rust via C++ API Reference Guide](https://reference.aspose.com/pdf/rust-cpp/).