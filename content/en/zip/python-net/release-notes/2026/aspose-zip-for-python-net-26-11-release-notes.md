---
id: "aspose-zip-for-python-net-26-11-release-notes"
slug: "aspose-zip-for-python-net-26-11-release-notes"
linktitle: "Aspose.ZIP for Python via .NET 26.11 Release Notes"
title: "Aspose.ZIP for Python via .NET 26.11 Release Notes"
weight: 5
description: "Aspose.ZIP for Python via .NET 26.11 Release Notes – the latest updates and fixes."
type: "repository"
layout: "release"
hideChildren: false
toc: false
family_listing_page_title: "Aspose.ZIP for Python via .NET 26.11 Release Notes"
menuItemWithNoContent: false
---

{{% alert color="primary" %}}

This page contains release notes information for [Aspose.ZIP for Python via .NET 26.11](https://pypi.org/project/aspose-zip/26.11.0/).

{{% /alert %}}
## **All Changes**

|**Key**|**Summary**|**Issue Type**|
| :- | :- | :- |
|ZIPNET-1394|Composition of multi-volume CAB archives.|Feature|
|ZIPNET-1502|Fix determination of parallel mode of empty ZIP archive.|Bug|
|ZIPNET-1503|Improve path traversal protection for some archive types.|Enhancement|

## **Public API and Backwards Incompatible Changes**

The following changes describe the Python API in version 26.11 compared with version 26.10, including API members newly exposed to Python.

|**The following public types were added:**|**Description**|
| :- | :- |
|`aspose.zip.cab.SplitCabSaveOptions`|Options for saving a multi-volume CAB archive.|
|`aspose.zip.DotNetError`|Fallback exception for a managed .NET error without a corresponding Python exception mapping.|
|`aspose.zip.InvalidDataError`|Exception for malformed or invalid input data; derives from `OSError`.|
|`aspose.zip.OperationCanceledError`|Exception raised when a managed operation is canceled; derives from `DotNetError`.|
|`aspose.zip.OperationNotSupportedError`|Exception for an operation that is not supported in the current context; derives from `RuntimeError`.|
|`aspose.zip.types.FileAttributes`|Flag enumeration representing file and directory attributes.|
|`aspose.zip.types.SeekOrigin`|Enumeration specifying the reference position for a stream seek operation.|

### Multi-volume CAB archives

|**The following public methods and properties were added:**|**Description**|
| :- | :- |
|`aspose.zip.cab.CabArchive.save_split(destination_directory, save_options)`|Saves the archive as a linked set of CAB volumes in the destination directory.|
|`aspose.zip.cab.SplitCabSaveOptions(file_name, segment_size)`|Instantiates settings for saving a multi-volume CAB archive.|
|`aspose.zip.cab.SplitCabSaveOptions.close_entry_source`|Gets or sets a value indicating whether entries' sources should be closed right after an entry has been compressed.|
|`aspose.zip.cab.SplitCabSaveOptions.file_name`|Gets the name of segments without extension.|
|`aspose.zip.cab.SplitCabSaveOptions.segment_size`|Gets the size of the segment.|
|`aspose.zip.cab.SplitCabSaveOptions.skip_checksum_calculation`|Gets or sets a value indicating whether to skip checksum calculation when saving the CAB archive.|

### Events and callbacks

Support for subscribing to archive and entry events, as well as assigning progress and entry callbacks through load options, is now available in Python.

|**Event or callback property**|**Description**|**Applies to**|
| :- | :- | :- |
|`compression_progressed`|Raised when a portion of the stream has been compressed.|`aspose.zip.ArchiveEntry`, `aspose.zip.ArchiveEntryEncrypted`, `aspose.zip.ArchiveEntryPlain`, `aspose.zip.bzip2.Bzip2SaveOptions`, `aspose.zip.lzma.LzmaArchiveSettings`, `aspose.zip.sevenzip.SevenZipArchiveEntry`, `aspose.zip.sevenzip.SevenZipArchiveEntryEncrypted`, `aspose.zip.sevenzip.SevenZipArchiveEntryPlain`, `aspose.zip.xar.XarFileEntry`, `aspose.zip.z.ZArchiveSaveOptions`, `aspose.zip.zstandard.ZstandardSaveOptions`|
|`extraction_progressed`|Raised when a portion of the stream has been extracted.|`aspose.zip.ArchiveEntry`, `aspose.zip.ArchiveEntryEncrypted`, `aspose.zip.ArchiveEntryPlain`, `aspose.zip.bzip2.Bzip2LoadOptions`, `aspose.zip.rar.RarArchiveEntry`, `aspose.zip.rar.RarArchiveEntryEncrypted`, `aspose.zip.rar.RarArchiveEntryPlain`, `aspose.zip.z.ZArchiveLoadOptions`, `aspose.zip.zstandard.ZstandardLoadOptions`|
|`entry_accessed`|Raised before an archive entry is compressed.|`aspose.zip.iso.EventsBag`, `aspose.zip.saving.EventsBag`, `aspose.zip.xar.EventsBag`|
|`entry_compressed`|Raised after an archive entry has been compressed.|`aspose.zip.iso.EventsBag`, `aspose.zip.saving.EventsBag`, `aspose.zip.xar.EventsBag`|
|`entry_extraction_progressed`|Gets or sets the callback invoked when some bytes have been extracted.|`aspose.zip.ArchiveLoadOptions`, `aspose.zip.iso.IsoLoadOptions`, `aspose.zip.xar.XarLoadOptions`|
|`entry_listed`|Gets or sets the callback invoked when an entry is listed in the table of contents.|`aspose.zip.ArchiveLoadOptions`|

### Cancellation

Extraction can be canceled using a `threading.Event` assigned to the `cancellation_token` property of the applicable load options. Set the event to request cancellation; `None` indicates no cancellation event.

|**Property**|**Description**|**Applies to**|
| :- | :- | :- |
|`cancellation_token`|Gets or sets a cancellation token used to cancel the extraction operation.|`aspose.zip.ArchiveLoadOptions`, `aspose.zip.alz.AlzArchiveLoadOptions`, `aspose.zip.apple.AppleArchiveLoadOptions`, `aspose.zip.arj.ArjLoadOptions`, `aspose.zip.bzip2.Bzip2LoadOptions`, `aspose.zip.cab.CabLoadOptions`, `aspose.zip.egg.EggArchiveLoadOptions`, `aspose.zip.gzip.GzipLoadOptions`, `aspose.zip.iso.IsoLoadOptions`, `aspose.zip.lha.LhaLoadOptions`, `aspose.zip.lz4.Lz4LoadOptions`, `aspose.zip.lzip.LzipLoadOptions`, `aspose.zip.lzx.LzxLoadOptions`, `aspose.zip.rar.RarArchiveLoadOptions`, `aspose.zip.sevenzip.SevenZipLoadOptions`, `aspose.zip.tar.TarLoadOptions`, `aspose.zip.wim.WimLoadOptions`, `aspose.zip.xar.XarLoadOptions`, `aspose.zip.xz.settings.XzLoadOptions`, `aspose.zip.z.ZArchiveLoadOptions`, `aspose.zip.zstandard.ZstandardLoadOptions`|

### Additional properties

|**The following public properties were added:**|**Description**|
| :- | :- |
|`aspose.zip.OperationCanceledError.cancellation_event`|Gets the original Python `threading.Event` associated with the cancellation token, or `None`.|
|`aspose.zip.archiveinfo.ArchiveFormatInfo.type`|Gets the Python class that represents the archive file.|
|`aspose.zip.wim.WimDirectoryEntry.file_attributes`, `aspose.zip.wim.WimEntry.file_attributes`, `aspose.zip.wim.WimFileEntry.file_attributes`|Gets the file or directory attributes. The value is an `aspose.zip.types.FileAttributes` flag enumeration.|

### Enumeration members

|**The following public enumeration members were added:**|**Description**|
| :- | :- |
|`aspose.zip.types.FileAttributes.NONE`|No attributes set. Value: `0`.|
|`aspose.zip.types.FileAttributes.READ_ONLY`|Read-only file. Value: `1`.|
|`aspose.zip.types.FileAttributes.HIDDEN`|Hidden file or directory. Value: `2`.|
|`aspose.zip.types.FileAttributes.SYSTEM`|System file or directory. Value: `4`.|
|`aspose.zip.types.FileAttributes.DIRECTORY`|Directory. Value: `16`.|
|`aspose.zip.types.FileAttributes.ARCHIVE`|File marked for archiving. Value: `32`.|
|`aspose.zip.types.FileAttributes.DEVICE`|Reserved device attribute. Value: `64`.|
|`aspose.zip.types.FileAttributes.NORMAL`|File with no other attributes set. Value: `128`.|
|`aspose.zip.types.FileAttributes.TEMPORARY`|Temporary file. Value: `256`.|
|`aspose.zip.types.FileAttributes.SPARSE_FILE`|Sparse file. Value: `512`.|
|`aspose.zip.types.FileAttributes.REPARSE_POINT`|File or directory with an associated reparse point. Value: `1024`.|
|`aspose.zip.types.FileAttributes.COMPRESSED`|Compressed file or directory. Value: `2048`.|
|`aspose.zip.types.FileAttributes.OFFLINE`|Data not immediately available. Value: `4096`.|
|`aspose.zip.types.FileAttributes.NOT_CONTENT_INDEXED`|File or directory excluded from content indexing. Value: `8192`.|
|`aspose.zip.types.FileAttributes.ENCRYPTED`|Encrypted file or directory. Value: `16384`.|
|`aspose.zip.types.FileAttributes.INTEGRITY_STREAM`|File or directory with integrity data. Value: `32768`.|
|`aspose.zip.types.FileAttributes.NO_SCRUB_DATA`|File or directory excluded from data scrubbing. Value: `131072`.|
|`aspose.zip.types.SeekOrigin.BEGIN`|Beginning of the stream. Value: `0`.|
|`aspose.zip.types.SeekOrigin.CURRENT`|Current stream position. Value: `1`.|
|`aspose.zip.types.SeekOrigin.END`|End of the stream. Value: `2`.|

### Changed methods and overloads

|**Method**|**Description**|**Applies to**|
| :- | :- | :- |
|`create_entry(name, stream_provider, new_entry_settings=None)`|Adds an overload that creates an archive entry from a callable returning a binary stream (`Callable[[], BinaryIO]`).|`aspose.zip.Archive`, `aspose.zip.cab.CabArchive`, `aspose.zip.sevenzip.SevenZipArchive`|
|`extract(path)`|Path-based extraction returns a `pathlib.Path` representing the extracted file or entry, including cases where a previous overload returned `None`.|`aspose.zip.arj.ArjEntryPlain`, `aspose.zip.lha.LhaArchiveEntry`, `aspose.zip.lzip.LzipArchive`, `aspose.zip.lzma.LzmaArchive`, `aspose.zip.snappy.SnappyArchive`, `aspose.zip.xz.XzArchive`, `aspose.zip.z.ZArchive`|

Path parameters designated as path-like now accept strings and `os.PathLike` objects, including `pathlib.Path`. Separate file and directory information overloads have been consolidated where they project to equivalent Python path arguments.
