---
id: "aspose-psd-for-python-via-net-26-12-release-notes"
slug: "aspose-psd-for-python-via-net-26-12-release-notes"
linktitle: "Aspose.PSD for Python via .NET 26.12 - Release Notes"
title: "Aspose.PSD for Python via .NET 26.12 - Release Notes"
weight: 10
description: "Aspose.PSD for Python via .NET 26.12 - Release Notes – the latest updates and fixes."
type: "repository"
layout: "release"
hideChildren: false
toc: false
family_listing_page_title: "Aspose.PSD for Python via .NET 26.12 - Release Notes"
menuItemWithNoContent: false
---

{{% alert color="primary" %}}

This page contains release notes for [Aspose.PSD for Python via .NET 26.12](https://pypi.org/project/aspose-psd/)

{{% /alert %}}

| **Key**       | **Summary**                                                                     | **Category** |
|:--------------|:--------------------------------------------------------------------------------|:-------------|
| PSDPYTHON-359 | Implement rendering functionality for Emboss smart filter.                    | Feature      |
| PSDPYTHON-360 | Add support for Contour element for Bevel&Emboss effect.                        | Feature      |
| PSDPYTHON-361 | Add support for Texture element for Bevel&Emboss effect.                        | Feature      |
| PSDPYTHON-362 | The specified combination of color mode and compression method are not supported. | Bug          |
| PSDPYTHON-363 | Add cancellation token support to the Load and Save Options.                    | Feature      |

## **Public API Changes**

# **Added APIs:**
- T:Aspose.PSD.CancelToken
- M:Aspose.PSD.CancelToken.#ctor
- P:Aspose.PSD.CancelToken.IsCancellationRequested
- M:Aspose.PSD.CancelToken.Cancel
- M:Aspose.PSD.CancelToken.ThrowIfCancellationRequested
- P:Aspose.PSD.ImageOptionsBase.CancelToken
- P:Aspose.PSD.LoadOptions.CancelToken
- T:Aspose.PSD.CoreExceptions.CancelRequestedException
- M:Aspose.PSD.CoreExceptions.CancelRequestedException.#ctor(System.String)
- M:Aspose.PSD.CoreExceptions.CancelRequestedException.#ctor(System.String,System.Exception)

# **Removed APIs:**
- None

## **Usage examples:**

**PSDPYTHON-359. Implement rendering functionality for Emboss smart filter.**
{{< highlight python >}}
source_file = "no_filter.psd"
output_file = "output_no_filter.png"

load_opt = PsdLoadOptions()
load_opt.load_effects_resource = True

with PsdImage.load(source_file, load_opt) as img:
    psd_image = cast(PsdImage, img)
    smart_obj = cast(SmartObjectLayer, psd_image.layers[1])

    emboss = EmbossSmartFilter()
    emboss.angle = 45
    emboss.height = 2
    emboss.amount = 70

    emboss.apply(smart_obj)
    smart_obj.smart_filters.update_resource_values()
    smart_obj.update_modified_content()

    png_opt = PngOptions()
    png_opt.color_type = PngColorType.TRUECOLOR_WITH_ALPHA
    psd_image.save(output_file, png_opt)
{{< /highlight >}}

**PSDPYTHON-360. Add support for Contour element for Bevel&Emboss effect.**
{{< highlight python >}}
source_file = "file_ringdouble.psd"
output_file = "output_ringdouble.png"

load_opt = PsdLoadOptions()
load_opt.load_effects_resource = True

png_opt = PngOptions()
png_opt.color_type = PngColorType.TRUECOLOR_WITH_ALPHA

with PsdImage.load(source_file, load_opt) as img:
    psd_image = cast(PsdImage, img)
    psd_image.save(output_file, png_opt)
{{< /highlight >}}

**PSDPYTHON-361. Add support for Texture element for Bevel&Emboss effect.**
{{< highlight python >}}
source_file = "file.psd"
output_file = "output.png"

load_opt = PsdLoadOptions()
load_opt.load_effects_resource = True

png_opt = PngOptions()
png_opt.color_type = PngColorType.TRUECOLOR_WITH_ALPHA

with PsdImage.load(source_file, load_opt) as img:
    psd_image = cast(PsdImage, img)
    psd_image.save(output_file, png_opt)
{{< /highlight >}}

**PSDPYTHON-362. The specified combination of color mode and compression method are not supported.**
{{< highlight python >}}
bits = [8, 16]
for bit in bits:
    source_file = f"0479pr-1Color-{bit}bit.psd"
    output_png = f"output_PSDNET1899_{bit}bit.png"
    output_psd = f"output_PSDNET1899_{bit}bit.psd"

    png_opt = PngOptions()
    png_opt.color_type = PngColorType.TRUECOLOR_WITH_ALPHA

    psd_opt = PsdOptions()
    psd_opt.color_mode = ColorModes.RGB
    psd_opt.channel_bits_count = bit

    with Image.load(source_file) as img:
        img.save(output_png, png_opt)
        img.save(output_psd, psd_opt)
{{< /highlight >}}

**PSDPYTHON-363. Add cancellation token support to the Load and Save Options.**
{{< highlight python >}}
Test_Load()
Test_Save()

def Test_Load(self):
    source_file = "PRUEBA_PSB_COMPRESSED.psb"

    load_log = []
    load_token = CancelToken()
    load_token.cancel()
    load_opt = PsdLoadOptions()
    load_opt.cancel_token = load_token

    load_exception_thrown = False
    error_message = ""

    try:
        load_log.append("Starting load...")
        with PsdImage.load(source_file, load_opt) as img:
            load_log.append("Loading is complete")
    except Exception as e:
        load_exception_thrown = True
        load_log.append("Loading exception thrown")
        exFired = self.CancelRequestedExceptionFound(e)
        if exFired == False:
            error_message = "Test failed not with Cancel Exception"

    print('\n'.join(load_log))

    if not load_exception_thrown:
        raise Exception("Loading of file was completed, but should be thrown CancelRequestedException")
    if error_message:
        raise Exception(error_message)

def Test_Save(self):
    source_file = "PRUEBA_PSB_COMPRESSED.psb"
    output_file = "PRUEBA_PSB_COMPRESSED_out.psb"

    save_log = []
    save_token = CancelToken()
    save_token.cancel()
    save_exception_thrown = False
    error_message = ""

    with PsdImage.load(source_file) as img:
        loaded_image = cast(PsdImage, img)
        try:
            save_log.append("Starting saving")
            psd_opt = PsdOptions()
            psd_opt.psd_version = PsdVersion.PSB
            psd_opt.cancel_token = save_token
            loaded_image.save(output_file, psd_opt)
            save_log.append("Saving completed")
            save_exception_thrown = False
        except Exception as e:
            save_exception_thrown = True
            save_log.append("Saving exception thrown")
            exFired = self.CancelRequestedExceptionFound(e)
            if exFired == False:
                error_message = "Test failed not with Cancel Exception"


    print('\n'.join(save_log))

    if not save_exception_thrown:
        raise Exception("Saving of file was completed, but should be thrown CancelRequestedException")
    if error_message:
        raise Exception(error_message)

def CancelRequestedExceptionFound(self, ex):
    while ex is not None:
        if "CancelRequestedException" in str(ex):
            return True
    return False
{{< /highlight >}}
