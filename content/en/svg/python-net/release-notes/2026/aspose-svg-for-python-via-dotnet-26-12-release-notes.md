---
id: "aspose-svg-for-python-via-dotnet-26-12-release-notes"
slug: "aspose-svg-for-python-via-dotnet-26-12-release-notes"
linktitle: "Aspose.SVG for Python via .NET 26.12 Release Notes"
title: "Aspose.SVG for Python via .NET 26.12 Release Notes"
weight: 39
description: "In this release, a page whose size is set in pixels is rendered at exactly that size instead of being enlarged by the resolution, and metered licensing can be started with a saved access token while the licensing service is unavailable."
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

In this release, when `page_setup` sets the page size in pixels, the output image has exactly that size, as in Aspose.SVG for .NET. Before, the resolution enlarged such a page once more, so the image came out several times larger than requested and `render_to` could appear to hang. Metered licensing can now be started with a saved access token while the licensing service is unavailable.

**Package references**<br>
Aspose.SVG for Python via .NET 26.12.0 [PyPI](https://pypi.org/project/aspose-svg-net/26.12.0/)<br>

## **Improvements and Changes**

| **Key** | **Summary** | **Category** |
| ---------- | ---------------------------------------------------------------------------------------- | ------------ |
| SVGNET-542 | Rendering hangs when the page size in `page_setup` is set in pixels | Bug |

### Changed Behavior

#### Page size in pixels

When `page_setup` sets the page size in pixels, the output image now has exactly that size in pixels at any resolution, as in Aspose.SVG for .NET. Previously the page was also scaled by the resolution: at 300 dpi a 300 × 200 px page produced a 937 × 625 px image. If your code made the page smaller to compensate, remove that correction. A page size in other units, such as inches or millimeters, is still scaled by the resolution, and `SizingType.FIT_CONTENT` works as before.

```python
from aspose.svg import SVGDocument
from aspose.svg.drawing import Margin, Page, Resolution, Size, Unit
from aspose.svg.rendering.image import ImageDevice, ImageFormat, ImageRenderingOptions

options = ImageRenderingOptions(ImageFormat.JPEG)
options.horizontal_resolution = Resolution.from_dots_per_inch(300.0)
options.vertical_resolution = Resolution.from_dots_per_inch(300.0)
options.page_setup.any_page = Page(Size(Unit.from_pixels(2480.0), Unit.from_pixels(3508.0)), Margin(0))

with SVGDocument("input.svg") as document:
    with ImageDevice(options, "output.jpg") as device:
        document.render_to(device)

options.PageSetup.AnyPage = new Page(new Size(Unit.FromPixels(2480), Unit.FromPixels(3508)), new Margin(0));

// The image is 2480 × 3508 pixels in both Aspose.SVG and Aspose.SVG.Drawing.SkiaSharp.
```
