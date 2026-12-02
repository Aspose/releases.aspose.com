---
id: aspose-imaging-for-net-26-12-release-notes
slug: aspose-imaging-for-net-26-12-release-notes
linktitle: Aspose.Imaging for .NET 26.12 - Release notes
title: Aspose.Imaging for .NET 26.12 - Release notes
weight: 38
description: Aspose.Imaging for .NET 26.12 - Release notes the latest updates and fixes.
type: repository
layout: release
hideChildren: false
toc: false
family_listing_page_title: Aspose.Imaging for .NET 26.12 - Release notes
menuItemWithNoContent: false
---

## Competitive features:

- **Add deferred operations pipeline class**
- **Support PS blending modes in image blending process**

| **Key**         | **Summary**                                                                                                                                                              | **Category** |
|-----------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------|--------------|
| IMAGINGNET-7926 | Add deferred operations pipeline class                                                                                                                                  | Feature      |
| IMAGINGNET-6833 | Support PS blending modes in image blending process                                                                                                                                  | Feature      |
| IMAGINGNET-8264 | EMF to SVG: Output file is not rendered correctly                                                                                                                                  | Enhancement      |
| IMAGINGNET-8138 | Move Comparers to the Public API                                                                                                                                  | Enhancement      |
| IMAGINGNET-7305 | Fix crop defects on AVIF image export                                                                                                                                  | Enhancement      |
| IMAGINGNET-7303 | Fix oversaturated result on monochrome AVIF images export to other formats                                                                                                                                  | Enhancement      |

## Public API changes:

### Added APIs:

Class    Aspose.Imaging.ImageFilters.FilterOptions.BlendingMode

Class    Aspose.Imaging.ImageFilters.FilterOptions.ImageBlendingFilterOptions

Field/Enum    Aspose.Imaging.ImageFilters.FilterOptions.BlendingMode.Color

Field/Enum    Aspose.Imaging.ImageFilters.FilterOptions.BlendingMode.ColorBurn

Field/Enum    Aspose.Imaging.ImageFilters.FilterOptions.BlendingMode.ColorDodge

Field/Enum    Aspose.Imaging.ImageFilters.FilterOptions.BlendingMode.Darken

Field/Enum    Aspose.Imaging.ImageFilters.FilterOptions.BlendingMode.Difference

Field/Enum    Aspose.Imaging.ImageFilters.FilterOptions.BlendingMode.Exclusion

Field/Enum    Aspose.Imaging.ImageFilters.FilterOptions.BlendingMode.HardLight

Field/Enum    Aspose.Imaging.ImageFilters.FilterOptions.BlendingMode.Hue

Field/Enum    Aspose.Imaging.ImageFilters.FilterOptions.BlendingMode.Lighten

Field/Enum    Aspose.Imaging.ImageFilters.FilterOptions.BlendingMode.Luminosity

Field/Enum    Aspose.Imaging.ImageFilters.FilterOptions.BlendingMode.Multiply

Field/Enum    Aspose.Imaging.ImageFilters.FilterOptions.BlendingMode.Normal

Field/Enum    Aspose.Imaging.ImageFilters.FilterOptions.BlendingMode.Overlay

Field/Enum    Aspose.Imaging.ImageFilters.FilterOptions.BlendingMode.Saturation

Field/Enum    Aspose.Imaging.ImageFilters.FilterOptions.BlendingMode.Screen

Field/Enum    Aspose.Imaging.ImageFilters.FilterOptions.BlendingMode.SoftLight

Method    Aspose.Imaging.Exif.ExifData.#ctor(System.Byte[])

Method    Aspose.Imaging.Exif.ExifData.GetTagValue(Aspose.Imaging.Exif.ExifProperties)

Method    Aspose.Imaging.ImageFilters.FilterOptions.ImageBlendingFilterOptions.#ctor

Property    Aspose.Imaging.Exif.ExifData.XResolution

Property    Aspose.Imaging.Exif.ExifData.YResolution

Property    Aspose.Imaging.ImageFilters.FilterOptions.ConvolutionFilterOptions.BordersProcessing

Property    Aspose.Imaging.ImageFilters.FilterOptions.ConvolutionFilterOptions.IgnoreAlpha

Property    Aspose.Imaging.ImageFilters.FilterOptions.ImageBlendingFilterOptions.BlendingMode

Property    Aspose.Imaging.ImageFilters.FilterOptions.ImageBlendingFilterOptions.Image

Property    Aspose.Imaging.ImageFilters.FilterOptions.ImageBlendingFilterOptions.Opacity

Property    Aspose.Imaging.ImageFilters.FilterOptions.ImageBlendingFilterOptions.Position



### Removed APIs:

## Usage Examples:

**IMAGINGNET-8264 EMF to SVG: Output file is not rendered correctly**

{{< highlight csharp >}}

var folder = Path.Combine("D:", "example");
for (var i = 1; i <= 14; i++)
{
    var input = Path.Combine(folder, $"image{i}.emf");
    var output = Path.Combine(folder, $"image{i}_converted.svg");
    using var imageVector = Aspose.Imaging.Image.Load(input);
    imageVector.Save(output);
    Console.WriteLine($"Converted: {input} -> {output}");
}

{

{{< /highlight >}}

**IMAGINGNET-8138 Move Comparers to the Public API**

{{< highlight csharp >}}

PSNR

double result = Aspose.Imaging.ImageComparison.Comparer.Compare(
    "test1.png",
    "test3.png",
    new Aspose.Imaging.ImageComparison.Options.PsnrComparerOptions());

Console.WriteLine($"PSNR: {result}");
Result: 20.8 Db

NCC

double result = Aspose.Imaging.ImageComparison.Comparer.Compare(
    "test1.png",
    "test3.png",
    new Aspose.Imaging.ImageComparison.Options.NccComparerOptions());

Console.WriteLine($"NCC: {result}");
Result: 89%

RGB

double result = Aspose.Imaging.ImageComparison.Comparer.Compare(
    "test1.png",
    "test3.png",
    new Aspose.Imaging.ImageComparison.Options.RgbComparerOptions
    {
        ChaneelTolerance = 10,
        IgnoreAlpha = false,
        Threshold = 0
    });

Console.WriteLine($"RGB similarity: {result}%");
Result: 98.05%

Binary

double result = Aspose.Imaging.ImageComparison.Comparer.BinaryCompare(
    "test1.png",
    "test3.png",
    new Aspose.Imaging.ImageComparison.Options.BinaryComparerOptions
    {
        Threshold = 0,
        CheckLenght = false
    });

Console.WriteLine($"Binary similarity: {result}%");
Result: 0.42%

using (Aspose.Imaging.RasterImage mask = Aspose.Imaging.ImageComparison.Comparer.BuildDifferenceMask(
    "test1.png",
    "test3.png"))
{
    mask.Save(
        "difference-mask.png",
        new Aspose.Imaging.ImageOptions.PngOptions
        {
            ColorType = Aspose.Imaging.FileFormats.Png.PngColorType.TruecolorWithAlpha
        });
}




{

{{< /highlight >}}

**IMAGINGNET-7926 Add deferred operations pipeline class**

{{< highlight csharp >}}

### Example

Two blending operations are queued and then applied to the target image.

string backgroundFilePath = "background.png";
string firstOverlayFilePath = "overlay-1.png";
string secondOverlayFilePath = "overlay-2.png";
string outputFilePath = "pipeline-result.png";

using (RasterImage background = (RasterImage)Image.Load(backgroundFilePath))
using (RasterImage firstOverlay = (RasterImage)Image.Load(firstOverlayFilePath))
using (RasterImage secondOverlay = (RasterImage)Image.Load(secondOverlayFilePath))
{
    ImagePipeline pipeline = new ImagePipeline();

    pipeline.Blend(background, firstOverlay, new Point(0, 0));
    pipeline.Blend(
        background,
        secondOverlay,
        BlendingMode.Screen,
        new Point(100, 0));

    // The target image is not changed before this call.
    pipeline.ApplyPendingChanges();
    background.Save(outputFilePath);
}


{

{{< /highlight >}}

**IMAGINGNET-7305 Fix crop defects on AVIF image export**

{{< highlight csharp >}}

The exported image should have no significant defects.
using (var image = (AvifImage)Image.Load(inputPath))
{
    image.Save(outputPath, new PngOptions());
}

{

{{< /highlight >}}

**IMAGINGNET-7303 Fix oversaturated result on monochrome AVIF images export to other formats**

{{< highlight csharp >}}

The exported image should have no significant defects.
using (var image = (AvifImage)Image.Load(inputPath))
{
    image.Save(outputPath, new PngOptions());
}

{

{{< /highlight >}}

**IMAGINGNET-6833 Support PS blending modes in image blending process**

{{< highlight csharp >}}

### Example

The overlay image is blended with the background using the Multiply mode.

string backgroundFilePath = "background.png";
string overlayFilePath = "overlay.png";
string outputFilePath = "multiply-result.png";

using (RasterImage background = (RasterImage)Image.Load(backgroundFilePath))
using (RasterImage overlay = (RasterImage)Image.Load(overlayFilePath))
{
    ImagePipeline pipeline = new ImagePipeline();

    pipeline.Blend(
        background,
        overlay,
        BlendingMode.Multiply,
        new Point(50, 50),
        192);

    pipeline.ApplyPendingChanges();
    background.Save(outputFilePath);
}


{

{{< /highlight >}}

