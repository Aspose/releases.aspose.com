---
id: "aspose-page-for-net-26-12-release-notes"
slug: "aspose-page-for-net-26-12-release-notes"
linktitle: "Aspose.Page for .NET 26.12 Release Notes"
title: "Aspose.Page for .NET 26.12 Release Notes"
weight: 89
description: "C# .NET API Solution for developers to manipulate and process PS, EPS, and XPS files. Release Notes of Aspose.Page API solution for .NET | Release 2026.12"
type: "repository"
layout: "release"
hideChildren: false
toc: false
family_listing_page_title: "Aspose.Page for .NET 26.12 Release Notes"
menuItemWithNoContent: false
---

{{% alert color="primary" %}}

## Custom ICC Profile feature

We have added possibility to assign ICC profile for more accurate conversion of CMYK colors to RGB. It can be assigned either by setting from one of the predefined Adobe ICC profiles:
Japan_Color_2001_Coated, Coated_FOGRA39, US_Web_Coated_SWOP_v2, or by providing own one. 

### Usage

Now default parameters for for CMYK -> RGB colors conversion is Adobe Japan_Color_2001_Coated ICC profile
with RelativeColorimetric rendering intent and using Black Point Compensation (BPC). If you need another parameters code like examples below.

Here is an example of assigning Adobe US_Web_Coated_SWOP_v2 ICC profile with Perceptual rendering intent and not using BPC:

```csharp
using Aspose.Page;
using Aspose.Page.EPS.Device;

PsDocument document = new PsDocument("example.ps");
PdfSaveOptions options = new PdfSaveOptions(true);
options.CmykToRgbConversionIccProfile = new CustomIccProfile(CustomIccProfile.Adobe_US_Web_Coated_SWOP_v2_ICC_Profile,
    RenderingIntent.Perceptual, false);
document.SaveAsPdf("example.pdf", options);
```

This is an example of assigning own ICC profile (WebCoatedSWOP2006Grade3.icc in this case) with Saturation rendering intent and using BPC:

```csharp
using Aspose.Page;
using Aspose.Page.EPS.Device;

PsDocument document = new PsDocument("example.ps");
PdfSaveOptions options = new PdfSaveOptions(true);
options.CmykToRgbConversionIccProfile = new CustomIccProfile(inputDir + "WebCoatedSWOP2006Grade3.icc",
    RenderingIntent.Saturation, true);    
document.SaveAsPdf("example.pdf", options);
```

The conversion of PS files to images with using custom ICC profiles is realized by similar way. The only difference is using of ImageSaveOptions instead of PdfSaveOptions.

### Notes
The predefined ICC profiles can be freely distributed according to Adobe "Color profile bundling Agreement" and are embedded into Aspose.Page library.

{{% /alert %}}

## Improvements and Changes

|**Key**|**Summary**|**Category**|
| :- | :- | :- |
|PAGENET-66|EPS to PDF - API is generating blank PDF|Bug|
|PAGENET-78|Exception when trying to convert Adobe Illustrator EPS to PNG|Bug|
|PAGENET-84|Fix rendering of text to image in PAGEJAVA-65-67 testdata files|Bug|
|PAGENET-106|Fix conversion of resulting PDF document to images|Bug|
|PAGENET-743|PS to PDF: "minus" sign is not rendered|Bug|
|PAGENET-739|PS to PDF: not all pages are converted|Bug|
|PAGENET-771|FIPs Compliant Aspose.Page .NET|Bug|
|PAGENET-938|Add possibility to assign ICC profile for CMYK -> RGB colors conversion in API|Feature|

## **Public API and Backwards Incompatible Changes**
 ### **Added APIs**
T:Aspose.Page.CustomIccProfile
F:Aspose.Page.CustomIccProfile.Adobe_Japan_Color_2001_Coated_ICC_Profile
F:Aspose.Page.CustomIccProfile.Adobe_Coated_FOGRA39_ICC_Profile
F:Aspose.Page.CustomIccProfile.Adobe_US_Web_Coated_SWOP_v2_ICC_Profile
M:Aspose.Page.CustomIccProfile.#ctor(System.String)
M:Aspose.Page.CustomIccProfile.#ctor(System.String, Aspose.Page.RenderingIntent)
M:Aspose.Page.CustomIccProfile.#ctor(System.String, Aspose.Page.RenderingIntent, System.Boolean)
P:Aspose.Page.CustomIccProfile.IccProfile
P:Aspose.Page.CustomIccProfile.RenderingIntent
P:Aspose.Page.CustomIccProfile.UseBpc
T:Aspose.Page.RenderingIntent
F:Aspose.Page.RenderingIntent.Perceptual
F:Aspose.Page.RenderingIntent.RelativeColorimetric
F:Aspose.Page.RenderingIntent.Saturation
F:Aspose.Page.RenderingIntent.AbsoluteColorimetric
F:Aspose.Page.RenderingIntent.Undefined
P:Aspose.Page.SaveOptions.CmykToRgbConversionIccProfile

### Got any Query?

In case you have any query or need assistance in getting started with Aspose.Page for .NET, head on to [Aspose.Page forum](https://forum.aspose.com/c/page/39) to technical help from our support team.
