---
id: "aspose-svg-for-python-via-dotnet-26-12-release-notes"
slug: "aspose-svg-for-python-via-dotnet-26-12-release-notes"
linktitle: "Aspose.SVG for Python via .NET 26.12 Release Notes"
title: "Aspose.SVG for Python via .NET 26.12 Release Notes"
weight: 39
description: "In this release, Aspose.SVG.Drawing.SkiaSharp renders a page whose size is set in pixels at that size instead of several times larger, and metered licensing can be started with a saved access token while the licensing service is unavailable."
type: "repository"
layout: "release"
hideChildren: false
toc: false
family_listing_page_title: "Aspose.SVG for Python via .NET 26.12 Release Notes"
menuItemWithNoContent: false
---

{{% alert color="primary" %}}
This page contains release notes information for Aspose.SVG for Python via .NET 26.12.
{{% /alert %}}

As per the regular monthly update process of all APIs being offered by Aspose, we are honored to announce the December release of Aspose.SVG for Python via .NET.

### Release Notes

In this release, Aspose.SVG.Drawing.SkiaSharp renders a page whose size is set in pixels at exactly that size, as Aspose.SVG does. Before, the resolution enlarged such a page once more, so the image came out several times larger than requested and `RenderTo` could appear to hang. Metered licensing can now be started with a saved access token while the licensing service is unavailable.

**Package references**<br>
Aspose.SVG for Python via .NET 26.12.0 [NuGet](https://www.nuget.org/packages/Aspose.Svg)<br>
Aspose.SVG.Drawing.SkiaSharp 26.12.0 [NuGet](https://www.nuget.org/packages/Aspose.SVG.Drawing.SkiaSharp)<br>

## **Improvements and Changes**

| **Key** | **Summary** | **Category** |
| ---------- | ---------------------------------------------------------------------------------------- | ------------ |
| SVGNET-542 | Rendering with Aspose.SVG.Drawing.SkiaSharp hangs when PageSetup sets the page size in pixels | Bug |

### Changed Behavior

#### Page size in pixels in Aspose.SVG.Drawing.SkiaSharp

When `PageSetup` sets the page size in pixels, the output image now has exactly that size in pixels at any resolution, as in Aspose.SVG. Previously Aspose.SVG.Drawing.SkiaSharp also scaled such a page by the resolution: at 300 dpi a 300 × 200 px page produced a 937 × 625 px image. If your code made the page smaller to compensate, remove that correction. A page size in other units, such as inches or millimeters, is still scaled by the resolution, and `SizingType.FitContent` works as before.

```csharp
var options = new ImageRenderingOptions(ImageFormat.Jpeg)
{
    HorizontalResolution = 300,
    VerticalResolution = 300
};
options.PageSetup.AnyPage = new Page(new Size(Unit.FromPixels(2480), Unit.FromPixels(3508)), new Margin(0));

// The image is 2480 × 3508 pixels in both Aspose.SVG and Aspose.SVG.Drawing.SkiaSharp.
```
