---
id: "aspose-page-for-java-26-12-release-notes"
slug: "aspose-page-for-java-26-12-release-notes"
linktitle: "Aspose.Page for Java 26.12 Release Notes"
title: "Aspose.Page for Java 26.12 Release Notes"
description: Java APIs to manipulate and process PS, EPS, and XPS files. This page contains new Aspose.Page for Java features, enhancement, and bug fixes in 2026, version 26.12.
productName: "Aspose.Page for Java"
weight: 89
type: "repository"
layout: "release"
hideChildren: false
toc: true
family_listing_page_title: "Aspose.Page for Java 26.12 Release Notes"
---

{{% alert color="primary" %}}

## Custom ICC Profile feature

We have added possibility to assign ICC profile for more accurate conversion of CMYK colors to RGB. It can be assigned either by setting from one of the predefined Adobe ICC profiles:
JAPAN_COLOR_2001_COATED, COATED_FOGRA39, US_WEB_COATED_SWOP_V2, or by providing own one.

### Usage

Now default parameters for for CMYK -> RGB colors conversion is Adobe JAPAN_COLOR_2001_COATED ICC profile
with RelativeColorimetric rendering intent and using Black Point Compensation (BPC). If you need another parameters code like examples below.

Here is an example of assigning Adobe US_Web_Coated_SWOP_v2 ICC profile with Perceptual rendering intent and not using BPC:

```java
import com.aspose.page.*;
import com.aspose.eps.device.*;

PsDocument document = new PsDocument("example.ps");
PdfSaveOptions options = new PdfSaveOptions(true);
options.setCmykToRgbConversionIccProfile(new CustomIccProfile(CustomIccProfile.ADOBE_US_WEB_COATED_SWOP_V2_ICC_PROFILE,
    RenderingIntent.PERCEPTUAL, false));
document.saveAsPdf("example.pdf", options);
```

This is an example of assigning own ICC profile (WebCoatedSWOP2006Grade3.icc in this case) with Saturation rendering intent and using BPC:

```java
import com.aspose.page.*;
import com.aspose.eps.device.*;

PsDocument document = new PsDocument("example.ps");
PdfSaveOptions options = new PdfSaveOptions(true);
options.setCmykToRgbConversionIccProfile(new CustomIccProfile(inputDir + "WebCoatedSWOP2006Grade3.icc",
    RenderingIntent.SATURATION, true));
document.saveAsPdf("example.pdf", options);
```

The conversion of PS files to images with using custom ICC profiles is realized by similar way. The only difference is using of ImageSaveOptions instead of PdfSaveOptions.

### Notes
The predefined ICC profiles can be freely distributed according to Adobe "Color profile bundling Agreement" and are embedded into Aspose.Page library.

{{% /alert %}}
## **Improvements and Changes**

|**Key**|**Summary**|**Category**|
| :- | :- | :- |
|PAGEJAVA-279|How to set custom size on Png while conversion of Xps document to Png|Enhancement|
|PAGEJAVA-283|EPS images converted to PNG are distorted|Bug|

## **Public API and Backwards Incompatible Changes**
 ### **Added APIs**
T:com.aspose.page.CustomIccProfile
F:com.aspose.page.CustomIccProfile.ADOBE_JAPAN_COLOR_2001_COATED_ICC_PROFILE
F:com.aspose.page.CustomIccProfile.ADOBE_COATED_FOGRA39_ICC_PROFILE
F:com.aspose.page.CustomIccProfile.ADOBE_US_WEB_COATED_SWOP_V2_ICC_PROFILE
M:com.aspose.page.CustomIccProfile.#ctor(java.lang.String)
M:com.aspose.page.CustomIccProfile.#ctor(java.lang.String, com.aspose.page.RenderingIntent)
M:com.aspose.page.CustomIccProfile.#ctor(java.lang.String, com.aspose.page.RenderingIntent, java.lang.Boolean)
M:com.aspose.page.CustomIccProfile.setIccProfile(java.lang.String)
M:com.aspose.page.CustomIccProfile.getIccProfile()
P:com.aspose.page.CustomIccProfile.setRenderingIntent(com.aspose.page.RenderingIntent)
P:com.aspose.page.CustomIccProfile.getRenderingIntent()
P:com.aspose.page.CustomIccProfile.setUseBpc(java.lang.Boolean)
P:com.aspose.page.CustomIccProfile.getUseBpc()
T:Aspose.Page.RenderingIntent
F:Aspose.Page.RenderingIntent.PERCEPTUAL
F:Aspose.Page.RenderingIntent.RELATIVE_COLORIMETRIC
F:Aspose.Page.RenderingIntent.SATURATION
F:Aspose.Page.RenderingIntent.ABSOLUTE_COLORIMETRIC
F:Aspose.Page.RenderingIntent.UNDEFINED
M:com.aspose.page.SaveOptions.setCmykToRgbConversionIccProfile(com.aspose.page.CustomIccProfile)
M:com.aspose.page.SaveOptions.getCmykToRgbConversionIccProfile()

It includes all changes from the equivalent .NET version and further improves the overall stability of the API in terms of functionality.

### **Got any Query?**
If you have any query related to Aspose.Page for Java API, please feel free to write to reach us on [Aspose.Font forum](https://forum.aspose.com/c/page/). We'll be glad to assist you with your inquiries.
