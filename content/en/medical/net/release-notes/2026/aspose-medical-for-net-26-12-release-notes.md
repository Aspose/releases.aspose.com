---
id: "aspose-medical-for-net-26-12-release-notes"
slug: "aspose-medical-for-net-26-12-release-notes"
linktitle: "Aspose.Medical for .NET 26.12 Release Notes"
title: "Aspose.Medical for .NET 26.12 Release Notes"
weight: 99
description: "Aspose.Medical for .NET 26.12 Release Notes -- Key Updates and Improvements in December 2026"
type: "repository"
layout: "release"
family_listing_page_title: "Aspose.Medical for .NET 26.12 Release Notes"
lastmod: "2026-12-24"
sitemap:
  changefreq: "monthly"
  priority: 0.7
---

{{% alert color="primary" %}}
This page contains release notes for [Aspose.Medical for .NET 26.12](https://www.nuget.org/packages/Aspose.Medical/26.12.0), which introduces offline startup for metered licenses and improvements in codecs, rendering, reading, and anonymization.
{{% /alert %}}

{{% alert color="primary" %}}
A comprehensive description of all methods and properties, along with code examples, is available on the [API reference pages](https://reference.aspose.com/medical/net/).
{{% /alert %}}

## Major Features

Aspose.Medical for .NET 26.12 adds offline startup for metered licenses, reads files with many elements faster, and improves codecs, rendering, and anonymization.

- **Offline Startup for Metered Licenses:** A new `SetMeteredKey` overload accepts an access token saved after an earlier online activation. When the licensing services are temporarily unavailable, a valid token lets the application start without them. The companion `GetAccessToken` method returns the token to save between sessions. Metered licenses now apply to all features of the library.

- **DICOM Reading:** Files with a large number of elements open faster. The reader now continues after a misplaced sequence or item delimiter and reads the elements that follow it, which improves compatibility with non-conforming files.

- **JPEG-LS Codec:** Support for `YBR_FULL` images, for colour images in all interleave modes and planar configurations, and for frames smaller than Rows x Columns. Encoding now covers more combinations of Bits Allocated, Bits Stored, and High Bit.

- **HTJ2K Codec:** Encoding accepts RGB images with Planar Configuration 1 and labels them `YBR_RCT`, as the DICOM standard requires. Signed 8-bit samples are supported, and decoding reports unsupported codestreams with clearer errors.

- **RLE and Uncompressed Data:** Improved processing of multi-frame 8-bit images with an odd frame length.

- **Rendering:** Improved rendering of images with a low number of stored bits: 8-bit grayscale images with Bits Stored below 8, RGB images with Bits Stored 1, and Multi-frame Single Bit Secondary Capture images.

- **Anonymization:** The anonymizer now replaces the File Meta Information of the source file. It also accepts files without a SOP Instance UID and files with non-conforming values.

- **DICOMweb:** The ASP.NET Core adapter supports notification WebSocket connections over HTTP/2.

## Full List of Features in this Release

| Key | Summary | Category |
|---|---|---|
| MEDNET-361 | Reading > Read the elements after a misplaced sequence or item delimiter | Enhancement |
| MEDNET-360 | Writing > Fix the output for a sequence item outside of a sequence | Bug |
| MEDNET-362 | Fix JPEG-LS encoding with Bits Allocated 16 and Bits Stored of 8 or less | Bug |
| MEDNET-346 | Anonymization > Replace the File Meta Information of the source file | Bug |
| MEDNET-343 | Apply metered licenses to all features of the library | Bug |
| MEDNET-334 | Fix rendering of windowed 8-bit MONOCHROME2 images with Bits Stored 4 | Bug |
| MEDNET-318 | Fix drawing of the evaluation watermark | Bug |
| MEDNET-312 | Improve the reading speed of files with a large number of elements | Bug |
| MEDNET-307 | Improve validation and error reporting in HTJ2K decoding | Bug |
| MEDNET-298 | Support RGB images with Planar Configuration 1 in HTJ2K encoding | Bug |
| MEDNET-301 | Fix HTJ2K encoding and decoding of signed 8-bit samples | Bug |
| MEDNET-295 | Support RGB images with Bits Stored 1 in RenderImage | Bug |
| MEDNET-292 | Fix rendering of 8-bit grayscale images with Bits Stored below 8 | Bug |
| MEDNET-363 | Fix JPEG-LS decoding of colour images with interleave mode none | Bug |
| MEDNET-364 | Fix JPEG-LS encoding of colour images with Planar Configuration 1 | Bug |
| MEDNET-300 | Fix JPEG-LS and HTJ2K lossless encoding when High Bit is above Bits Stored - 1 | Bug |
| MEDNET-304 | Set the Photometric Interpretation of colour images in HTJ2K encoding according to the DICOM standard | Bug |
| MEDNET-309 | Fix RLE decoding of multi-frame 8-bit images with an odd frame length | Bug |
| MEDNET-294 | Fix transcoding of 8-bit images with an odd frame length to Implicit VR Little Endian | Bug |
| MEDNET-331 | Fix JPEG-LS decoding of multi-frame images with frames smaller than Rows x Columns | Bug |
| MEDNET-328 | Support YBR_FULL images in JPEG-LS decoding | Bug |
| MEDNET-349 | Anonymization > Support files with non-conforming values | Bug |
| MEDNET-347 | Anonymization > Support files without SOP Instance UID | Bug |
| MEDNET-336 | Fix the bit order in rendering of Multi-frame Single Bit Secondary Capture images | Bug |
| MEDNET-351 | DICOMweb > Support notification WebSocket connections over HTTP/2 in the ASP.NET Core adapter | Bug |

## Public API Overview

This section highlights the key public API changes and additions in Aspose.Medical for .NET 26.12.

### Offline Startup for Metered Licenses

The `Aspose.Medical.Metered` class now supports starting an application while the licensing services are unavailable. After a successful online activation, you can retrieve an access token and persist it. On subsequent starts, pass the saved token to `SetMeteredKey` so the application can start even when the Aspose licensing services are temporarily unavailable. The token is valid for up to seven days and should be stored as securely as the private key.

**Example: Saving and Reusing an Access Token**

This example demonstrates how to activate a metered license online, save the access token, and reuse it at the next start:

{{< highlight csharp >}}
// First run: activate online and save the access token
Aspose.Medical.Metered metered = new Aspose.Medical.Metered();
metered.SetMeteredKey("your-public-key", "your-private-key");

// Retrieve the access token after successful online activation
string accessToken = metered.GetAccessToken();

// Persist the token securely (e.g. encrypted file, secret store)
System.IO.File.WriteAllText("metered-token.dat", accessToken);
{{< /highlight >}}

{{< highlight csharp >}}
// Next run: pass the saved token
Aspose.Medical.Metered metered = new Aspose.Medical.Metered();

// Load the previously saved access token
string savedToken = System.IO.File.ReadAllText("metered-token.dat");

// The library activates online first; if the services are temporarily
// unavailable, a valid token lets the application start without them.
metered.SetMeteredKey("your-public-key", "your-private-key", savedToken);

// Perform DICOM operations as usual
Aspose.Medical.Dicom.DicomFile dicomFile =
    Aspose.Medical.Dicom.DicomFile.Open("study.dcm");

// After a successful online activation, save a fresh token for next time
string freshToken = metered.GetAccessToken();
System.IO.File.WriteAllText("metered-token.dat", freshToken);
{{< /highlight >}}

## API Changes Summary

### New Methods

- `Metered.SetMeteredKey(string, string, string)` - Sets metered public and private key together with an access token saved after an earlier activation. The library first activates the license online; it uses the access token only when the licensing services are temporarily unavailable.
- `Metered.GetAccessToken()` - Returns the access token of the active metered license. Save it after an online activation and pass it to the three-parameter `SetMeteredKey` overload at the next start.
