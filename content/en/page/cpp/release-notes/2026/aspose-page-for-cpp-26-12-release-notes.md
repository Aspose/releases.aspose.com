---
id: "aspose-page-for-cpp-26-12-release-notes"
slug: "aspose-page-for-cpp-26-12-release-notes"
linktitle: "Aspose.Page for C++ 26.12 Release Notes"
title: "Aspose.Page for C++ 26.12 Release Notes"
description: C++ APIs to manipulate and process PS, EPS, and XPS files. This page contains new Aspose.Page for C++ features, enhancement, and bug fixes in 2026, version 26.12.
productName: "Aspose.Page for C++"
weight: 1
type: "repository"
layout: "release"
hideChildren: false
toc: true
family_listing_page_title: "Aspose.Page for C++ 26.12 Release Notes"
---

## Improvements and Changes

Aspose.Page for C++ 26.12 based on latest [Aspose.Page for .NET 26.12](https://releases.aspose.com/page/net/release-notes/2026/aspose-page-for-net-26-12-release-notes/)


## Custom ICC Profile feature


We have added possibility to assign ICC profile for more accurate conversion of CMYK colors to RGB. It can be assigned either by setting from one of the predefined Adobe ICC profiles:
Japan_Color_2001_Coated, Coated_FOGRA39, US_Web_Coated_SWOP_v2, or by providing own one. 

### Usage

Now default parameters for for CMYK -> RGB colors conversion is Adobe Japan_Color_2001_Coated ICC profile
with RelativeColorimetric rendering intent and using Black Point Compensation (BPC). If you need another parameters code like examples below.

Here is an example of assigning Adobe US_Web_Coated_SWOP_v2 ICC profile with Perceptual rendering intent and not using BPC:

```c
#include <include/Aspose.Page.Cpp/CustomIccProfile.h>
#include <include/Aspose.Page.Cpp/RenderingIntent.h>


using namespace Aspose::Page;
using namespace Aspose::Page::EPS::Device;

System::SharedPtr<PsDocument> document = System::MakeObject<PsDocument>(u"example.ps");
    
// If you want to convert Postscript file despite of minor errors set this flag
bool suppressErrors = true;
System::SharedPtr<PdfSaveOptions> options = System::MakeObject<PdfSaveOptions>(suppressErrors);

options->set_CmykToRgbConversionIccProfile(System::MakeObject<CustomIccProfile>(CustomIccProfile::Adobe_US_Web_Coated_SWOP_v2_ICC_Profile,
    RenderingIntent::Perceptual, false));

document->SaveAsPdf(u"example.pdf", options);

```

This is an example of assigning own ICC profile (WebCoatedSWOP2006Grade3.icc in this case) with Saturation rendering intent and using BPC:

```c
#include <include/Aspose.Page.Cpp/CustomIccProfile.h>
#include <include/Aspose.Page.Cpp/RenderingIntent.h>


using namespace Aspose::Page;
using namespace Aspose::Page::EPS::Device;

System::SharedPtr<PsDocument> document = System::MakeObject<PsDocument>(u"example.ps");
    
// If you want to convert Postscript file despite of minor errors set this flag
bool suppressErrors = true;
System::SharedPtr<PdfSaveOptions> options = System::MakeObject<PdfSaveOptions>(suppressErrors);

options->set_CmykToRgbConversionIccProfile(System::MakeObject<CustomIccProfile>(inputDir + u"WebCoatedSWOP2006Grade3.icc",
    RenderingIntent::Saturation, true));

document->SaveAsPdf(u"example.pdf", options);

```

The conversion of PS files to images with using custom ICC profiles is realized by similar way. The only difference is using of ImageSaveOptions instead of PdfSaveOptions.


### Notes
The predefined ICC profiles can be freely distributed according to Adobe "Color profile bundling Agreement" and are embedded into Aspose.Page library.


## **Public API and Backwards Incompatible Changes**
### **Added APIs**
class Aspose::Page::CustomIccProfile
field Aspose::Page::CustomIccProfile::Adobe_Japan_Color_2001_Coated_ICC_Profile
field Aspose::Page::CustomIccProfile::Adobe_Coated_FOGRA39_ICC_Profile
field Aspose::Page::CustomIccProfile::Adobe_US_Web_Coated_SWOP_v2_ICC_Profile
method Aspose::Page::CustomIccProfile::#ctor(const System::String& iccProfile)
method M:Aspose::Page::CustomIccProfile::#ctor(const System::String& iccProfile, Aspose::Page::RenderingIntent renderingIntent)
method M:Aspose::Page::CustomIccProfile::#ctor(const System::String& iccProfileFilePath, Aspose::Page::RenderingIntent renderingIntent, bool useBpc)

method Aspose::Page::CustomIccProfile::get_IccProfile()
method Aspose::Page::CustomIccProfile::get_RenderingIntent()
method Aspose::Page::CustomIccProfile::get_UseBpc()

class Aspose::Page::RenderingIntent
field Aspose::Page::RenderingIntent::Perceptual
field Aspose::Page::RenderingIntent::RelativeColorimetric
field Aspose::Page::RenderingIntent::Saturation
field Aspose::Page::RenderingIntent::AbsoluteColorimetric
field Aspose::Page::RenderingIntent::Undefined
method Aspose::Page::SaveOptions::get_CmykToRgbConversionIccProfile
method Aspose::Page::SaveOptions::set_CmykToRgbConversionIccProfile(const System::SharedPtr<CustomIccProfile>&amp; value)


You can consult Aspose.Page for C++ [API Reference](https://apireference.aspose.com/cpp/page/) for documentation.
