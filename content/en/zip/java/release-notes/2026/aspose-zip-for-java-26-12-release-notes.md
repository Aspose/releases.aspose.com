---
id: "aspose-zip-for-java-26-12-release-notes"
slug: "aspose-zip-for-java-26-12-release-notes"
linktitle: "Aspose.ZIP for Java 26.12 Release Notes"
title: "Aspose.ZIP for Java 26.12 Release Notes"
weight: 4
description: "Aspose.ZIP for Java 26.12 Release Notes – the latest updates and fixes."
type: "repository"
layout: "release"
hideChildren: false
toc: false
family_listing_page_title: "Aspose.ZIP for Java 26.12 Release Notes"
menuItemWithNoContent: false
---

{{% alert color="primary" %}}

This page contains release notes information for [Aspose.ZIP for Java 26.12](https://releases.aspose.com/zip/java/26-12/).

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

|**The following public methods were added:**|**Description**|
| :- | :- |
|com.aspose.zip.SevenZipArchive.extractEntries(java.util.function.Function)|Extracts all the files in the archive to streams provided by caller.|
|com.aspose.zip.SevenZipArchive.extractEntries(java.util.function.Function, java.lang.String)|Extracts all the files in the archive to streams provided by caller.|
