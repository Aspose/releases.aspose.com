---
id: "aspose-tex-for-net-26-12-release-notes"
slug: "aspose-tex-for-net-26-12-release-notes"
linktitle: "Aspose.TeX for .NET 26.12 Release Notes"
title: "Aspose.TeX for .NET 26.12 Release Notes"
weight: 5
description: "C# .NET API Solution for developers to manipulate and process TeX and LaTeX files. Release Notes of Aspose.TeX API solution for .NET | Release 2026.12"
type: "repository"
layout: "release"
hideChildren: false
toc: false
family_listing_page_title: "Aspose.TeX for .NET 26.12 Release Notes"
menuItemWithNoContent: false
---

## Aspose.TeX 26.12 for .NET has been released!

This release supersedes version 26.10 and includes all of its improvements. Users of version 26.10 are recommended to upgrade to 26.12.

- Fixed the value of the `\time` parameter: it now holds the number of minutes since midnight, as in TeX, instead of seconds.
- The `Aspose.TeX` and `Aspose.TeX.Drawing` NuGet packages now declare the `System.Memory` dependency for .NET Standard 2.0.
- Updated dependencies to the latest versions of Aspose components.


| Key | Summary | Category |
|---|---|---|
| TEXNET-795 | Store `\time` as minutes since midnight, as in TeX | Bug |
| TEXNET-777 | Declare the `System.Memory` dependency for .NET Standard 2.0 in the NuGet packages | Bug |
| - | Update dependencies to the latest Aspose component versions | Task |


### Behavior changes

- TeX code that reads `\time` now gets minutes since midnight (0–1439). Documents or macros that converted the previous value from seconds must be updated.

## Public API

### Added APIs

### Renamed APIs

### Modified APIs

### Removed APIs

## Got Queries?
If you have any query related to Aspose.TeX for .NET API, please feel free to write to reach us on [Aspose.TeX forum](https://forum.aspose.com/c/tex/). We'll be glad to assist you with your inquiries.
