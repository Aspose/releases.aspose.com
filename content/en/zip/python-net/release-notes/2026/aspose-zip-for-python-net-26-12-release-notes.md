---
id: "aspose-zip-for-python-net-26-12-release-notes"
slug: "aspose-zip-for-python-net-26-12-release-notes"
linktitle: "Aspose.ZIP for Python via .NET 26.12 Release Notes"
title: "Aspose.ZIP for Python via .NET 26.12 Release Notes"
weight: 4
description: "Aspose.ZIP for Python via .NET 26.12 Release Notes – the latest updates and fixes."
type: "repository"
layout: "release"
hideChildren: false
toc: false
family_listing_page_title: "Aspose.ZIP for Python via .NET 26.12 Release Notes"
menuItemWithNoContent: false
---

{{% alert color="primary" %}}

This page contains release notes information for [Aspose.ZIP for Python via .NET 26.12](https://pypi.org/project/aspose-zip/26.12.0/).

{{% /alert %}}
## **All Changes**

|**Key**|**Summary**|**Issue Type**|
| :- | :- | :- |
|ZIPNET-1504|Extract entries from a solid or non-solid 7z archive to user-provided streams in a single operation.|Feature|
|ZIPNET-1505|Correct exception tracking and propagation during parallel compression of a ZIP archive.|Bug|
|ZIPNET-1508|Fixed TAR extraction for archives with null characters in their headers.|Bug|
|ZIPNET-1511|Dispose of the source streams if initialization of either the 7z archive or the Apple archive fails.|Enhancement|
|ZIPNET-1512|Fixed an issue where the central directory offset of the first header could be incorrect in multi-volume ZIP archives.|Bug|

## **Public API and Backwards Incompatible Changes**

|**The following public methods and properties were added:**|**Description**|
| :- | :- |
|aspose.zip.SevenZipArchive.extract_entries(self, stream_provider, password) |Extracts all the files in the archive to streams provided by caller.|
