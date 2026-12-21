---
id: "aspose-html-for-net-26-12-release-notes"
slug: "aspose-html-for-net-26-12-release-notes"
linktitle: "Aspose.HTML for .NET 26.12 Release Notes"
title: "Aspose.HTML for .NET 26.12 Release Notes"
weight: 10
description: "In this release, a JavaScript recursion without limit no longer terminates the process with a stack overflow, and metered licensing can be started with a saved access token while the licensing service is unavailable."
type: "repository"
layout: "release"
hideChildren: false
toc: false
family_listing_page_title: "Aspose.HTML for .NET 26.12 Release Notes"
menuItemWithNoContent: false
---

{{% alert color="primary" %}}
This page contains release notes information for Aspose.HTML for .NET 26.12.
{{% /alert %}}

As per the regular monthly update process of all APIs being offered by Aspose, we are honored to announce the December release of Aspose.HTML for .NET.

### Release Notes

In this release, a JavaScript recursion without limit no longer terminates the process with a stack overflow: such a script now fails with a `RangeError`, as in browsers, and the document continues to load. Metered licensing can be started with a saved access token while the licensing service is unavailable.

**Package references**<br>
Aspose.HTML for .NET 26.12.0 [NuGet](https://www.nuget.org/packages/Aspose.Html)<br>
Aspose.HTML for Python via .NET 26.12.0 [PyPI](https://pypi.org/project/aspose-html-net/)

## **Improvements and Changes**

| **Key** | **Summary** | **Category** |
| ------------ | -------------------------------------------------------------------------------------- | ------------ |
| HTMLNET-7373 | Stack overflow terminates the process when a page script recurses without limit | Bug |
| HTMLNET-7371 | Stack overflow terminates the process when a JavaScript 'error' event listener throws an exception | Bug |
