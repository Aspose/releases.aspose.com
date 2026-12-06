---
id: aspose-imaging-for-python-net-26-12-release-notes
slug: aspose-imaging-for-python-net-26-12-release-notes
linktitle: Aspose.Imaging for Python via .NET 26.12 - Release notes
title: Aspose.Imaging for Python via .NET 26.12 - Release notes
weight: 38
description: Aspose.Imaging for Python via .NET 26.12 - Release notes the latest updates and fixes.
type: repository
layout: release
hideChildren: false
toc: false
family_listing_page_title: Aspose.Imaging for Python via .NET 26.12 - Release notes
menuItemWithNoContent: false
---

## Competitive features:

- **Add deferred operations pipeline class**
- **Support PS blending modes in image blending process**

| **Key**         | **Summary**                                                                                                                                                              | **Category** |
|-----------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------|--------------|
| IMAGINGPYTHONNET-585 | Fix over-saturated result on monochrome AVIF images export to other formats | Enhancement | 
| IMAGINGPYTHONNET-584 | Move comparators to the Public API | Enhancement | 
| IMAGINGPYTHONNET-582 | EMF to SVG: Output file is not rendered correctly | Enhancement | 
| IMAGINGPYTHONNET-581 | Add deferred operations pipeline class | Feature | 
| IMAGINGPYTHONNET-580 | Fix crop defects on AVIF image export | Enhancement | 
| IMAGINGPYTHONNET-579 | Support PS blending modes in image blending process | Feature | 

## Public API changes:


## Usage Examples:

**IMAGINGPYTHONNET-585 Fix over-saturated result on monochrome AVIF images export to other formats**

{{< highlight python >}}

The exported image should have no significant defects.
from aspose.pycore import as_of
from aspose.imaging import Image
from aspose.imaging.fileformats.avif import AvifImage
from aspose.imaging.imageoptions import PngOptions


with as_of(Image.load(inputPath), AvifImage) as image:
    image.save(outputPath, PngOptions())

{{< /highlight >}}

**IMAGINGPYTHONNET-584 Move comparators to the Public API**

{{< highlight python >}}

# image_comparer_examples.py

from aspose.imaging import Image, RasterImage
from aspose.imaging.fileformats.png import PngImage
from aspose.imaging.comparers import IImageComparerResult, PsnrComparerResult, IImageComparerResult, ImageComparer
from aspose.imaging.comparers.options import NccComparerOptions, PsnrComparerOptions, RgbComparerOptions, BinaryComparerOptions
from aspose.imaging import FileFormat
from aspose.pycore import is_assignable, as_of


def compare_files_using_ncc():
	output_path = "output.png"
	reference_path = "reference.png"

	result = ImageComparer.compare(
		output_path,
		reference_path,
		NccComparerOptions()
	)

	print(f"NCC similarity: {result.similarity_percent}%")
	if result.similarity_percent < 94.5:
		raise RuntimeError("Images differ more than allowed.")


def compare_files_using_psnr():
	output_path = "output.png"
	reference_path = "reference.png"

	options = PsnrComparerOptions()
	options.tile_width = 32
	options.tile_height = 32

	result = ImageComparer.compare(output_path, reference_path, options)

	# Result type check - may need to cast explicitly
	if is_assignable(result, PsnrComparerResult):
		psnr_result = as_of(result, PsnrComparerResult)
	else:
		raise TypeError("Expected PsnrComparerResult")

	print(f"PSNR similarity: {psnr_result.similarity_percent}%")
	print(f"PSNR: {psnr_result.decibels} dB")


def compare_raster_images_using_rgb():
	output_path = "output.png"
	reference_path = "reference.png"

	with Image.load(output_path) as output:
		with Image.load(reference_path) as reference:
			if not is_assignable(output, RasterImage) or not is_assignable(reference, RasterImage):
				raise TypeError("Loaded images are not RasterImage")

			options = RgbComparerOptions()
			options.max_channel_difference = 10
			options.max_difference_percent = 5

			result = ImageComparer.compare(output, reference, options)
			print(f"RGB similarity: {result.similarity_percent}%")


def compare_files_using_rgb():
	output_path = "output.png"
	reference_path = "reference.png"

	options = RgbComparerOptions()
	options.max_channel_difference = 5
	options.ignore_alpha = True

	result = ImageComparer.compare(output_path, reference_path, options)
	print(f"RGB similarity (alpha ignored): {result.similarity_percent}%")


def compare_streams_using_ncc():
	output_path = "output.png"
	reference_path = "reference.png"

	with open(output_path, "rb") as output_stream:
		with open(reference_path, "rb") as reference_stream:
			result = ImageComparer.compare(
				output_stream,
				reference_stream,
				NccComparerOptions()
			)
			print(f"NCC similarity from streams: {result.similarity_percent}%")


def compare_streams_binary():
	output_path = "output.png"
	reference_path = "reference.png"

	with open(output_path, "rb") as output_stream:
		with open(reference_path, "rb") as reference_stream:
			options = BinaryComparerOptions()
			options.max_difference_percent = 0

			result = ImageComparer.compare(output_stream, reference_stream, options)
			print(f"Binary similarity: {result.similarity_percent}%")


def compare_raster_images_using_ncc():
	output_path = "output.png"
	reference_path = "reference.png"

	with Image.load(output_path) as output:
		with Image.load(reference_path) as reference:
			if not is_assignable(output, RasterImage) or not is_assignable(reference, RasterImage):
				raise TypeError("Loaded images are not RasterImage")

			result = ImageComparer.compare(output, reference, NccComparerOptions())
			print(f"NCC similarity: {result.similarity_percent}%")


def save_difference_mask_from_files():
	output_path = "output.png"
	reference_path = "reference.png"
	mask_path = "difference.png"

	with ImageComparer.create_difference_mask(output_path, reference_path) as mask:
		mask.save(mask_path)


def create_difference_mask_from_raster_images():
	output_path = "output.png"
	reference_path = "reference.png"

	with Image.load(output_path) as output:
		with Image.load(reference_path) as reference:
			if not is_assignable(output, RasterImage) or not is_assignable(reference, RasterImage):
				raise TypeError("Loaded images are not RasterImage")

			with ImageComparer.create_difference_mask(output, reference) as mask:
				mask.save("difference.png")


def save_difference_mask_from_streams():
	output_path = "output.png"
	reference_path = "reference.png"

	with open(output_path, "rb") as output_stream:
		with open(reference_path, "rb") as reference_stream:
			with ImageComparer.create_difference_mask(output_stream, reference_stream) as mask:
				mask.save("difference.png")


{{< /highlight >}}

**IMAGINGPYTHONNET-582 EMF to SVG: Output file is not rendered correctly**

{{< highlight python >}}

from os.path import join as path_combine
from aspose.imaging import Image

folder = path_combine("D:", "example")
for i in range(1, 15):
    input = path_combine(folder, f"image{i}.emf")
    output = path_combine(folder, f"image{i}_converted.svg")
    with Image.load(input) as imageVector:
		imageVector.save(output)
		print(f"Converted: {input} -> {output}")

{{< /highlight >}}

**IMAGINGPYTHONNET-581 Add deferred operations pipeline class**

Two blending operations are queued and then applied to the target image.

{{< highlight python >}}

### Example

from aspose.pycore import as_of
from aspose.imaging import Image, RasterImage, ImagePipeline, Point
from aspose.imaging.imagefilters.filteroptions import BlendingMode

backgroundFilePath = "background.png"
firstOverlayFilePath = "overlay-1.png"
secondOverlayFilePath = "overlay-2.png"
outputFilePath = "pipeline-result.png"

with as_of(Image.load(backgroundFilePath), RasterImage) as background, \
        as_of(Image.load(firstOverlayFilePath), RasterImage) as firstOverlay, \
        as_of(Image.load(secondOverlayFilePath), RasterImage) as secondOverlay:
    pipeline = ImagePipeline()
    pipeline.blend(background, firstOverlay, Point(0, 0), 255)
    pipeline.blend(
        background,
        secondOverlay,
        BlendingMode.SCREEN,
        Point(100, 0), 255)

    pipeline.apply_pending_changes()
    background.save(outputFilePath)


{{< /highlight >}}

**IMAGINGPYTHONNET-580 Fix crop defects on AVIF image export**

The exported image should have no significant defects.

{{< highlight python >}}

from aspose.pycore import as_of
from aspose.imaging import Image
from aspose.imaging.fileformats.avif import AvifImage
from aspose.imaging.imageoptions import PngOptions

with as_of(Image.load(backgroundFilePath), AvifImage) as image:
	image.save(outputPath, PngOptions())

{{< /highlight >}}

**IMAGINGPYTHONNET-579 Support PS blending modes in image blending process**

The overlay image is blended with the background using the Multiply mode.

{{< highlight python >}}
### Example

from aspose.pycore import as_of
from aspose.imaging import Image, RasterImage, ImagePipeline, Point
from aspose.imaging.imagefilters.filteroptions import BlendingMode

backgroundFilePath = "background.png"
overlayFilePath = "overlay.png"
outputFilePath = "multiply-result.png"

with as_of(Image.load(backgroundFilePath), RasterImage) as background, \
        as_of(Image.load(overlayFilePath), RasterImage) as overlay:
    pipeline = ImagePipeline()
    pipeline.blend(
        background,
        overlay,
        BlendingMode.MULTIPLY,
        Point(50, 50),
        192)

    pipeline.apply_pending_changes()
    background.save(outputFilePath)


{{< /highlight >}}

