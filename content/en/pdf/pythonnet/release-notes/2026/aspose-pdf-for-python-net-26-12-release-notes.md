---
id: "aspose-pdf-for-python-net-26-12-release-notes"
slug: "aspose-pdf-for-python-net-26-12-release-notes"
linktitle: "Aspose PDF for Python via .NET 26.12"
title: "Aspose PDF for Python via .NET 26.12"
weight: 10
description: "This page contains new Aspose PDF for Python via .NET features, enhancement, and bug fixes in 2026, version 26.12."
type: "repository"
layout: "release"
family_listing_page_title: "Aspose PDF for Python via .NET 26.12"
lastmod: "2026-12-23"
sitemap:
  changefreq: "monthly"
  priority: 0.7
---

{{% alert color="primary" %}}

This page contains release notes information for Aspose PDF for Python via .NET 26.12.

{{% /alert %}}

## Improvements and Changes

- [See Aspose.PDF for .NET 26.12](/pdf/net/release-notes/2026/aspose-pdf-for-net-26-12-release-notes/)

## Public API and Backward Incompatible Changes

### Added APIs
* Method: aspose.pdf.facades.Form.set_convert_to(aspose.pdf.PdfFormat) None
* Method: aspose.pdf.facades.FormEditor.set_convert_to(aspose.pdf.PdfFormat) None
* Method: aspose.pdf.facades.IPdfQueryPageSettingsEventHandler.invoke(object, aspose.pdf.printing.PdfQueryPageSettingsEventArgs, aspose.pdf.facades.PdfPrintPageInfo) None
* Method: aspose.pdf.facades.PdfFileEditor.set_convert_to(aspose.pdf.PdfFormat) None
* Method: aspose.pdf.facades.PdfFileEditor.split_to_pages(str) stream[]
* Method: aspose.pdf.facades.PdfFileEditor.split_to_pages(stream) stream[]
* Method: aspose.pdf.facades.PdfFileEditor.ContentsResizeValue.set_percent_value(float) None
* Method: aspose.pdf.facades.PdfFileEditor.ContentsResizeValue.set_unit_value(float) None
* Method: aspose.pdf.facades.PdfFileStamp.set_convert_to(aspose.pdf.PdfFormat) None
* Method: aspose.pdf.forms.Form.set_calculated_fields(list[aspose.pdf.forms.Field]) None
* Property: aspose.pdf.ExportFieldsOptions.field_selector aspose.pdf.ExportFieldsOptions.IFieldSelector
* Property: aspose.pdf.ExportFieldsToJsonOptions.field_selector aspose.pdf.ExportFieldsOptions.IFieldSelector
* Type: aspose.pdf.ExportFieldsOptions.IFieldSelector
* Method: aspose.pdf.ExportFieldsOptions.IFieldSelector.invoke(aspose.pdf.forms.Field) bool
* Method: aspose.pdf.Document.convert_page_to_png_memory_stream(aspose.pdf.Page) stream
* Method: aspose.pdf.Page.convert_to_png_memory_stream() stream
* Method: aspose.pdf.XImage.get_raw_image_data() stream

### Removed APIs

No removings.