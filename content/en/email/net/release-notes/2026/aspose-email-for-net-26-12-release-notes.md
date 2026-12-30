---
id: "aspose-email-for-net-26-12-release-notes"
slug: "aspose-email-for-net-26-12-release-notes"
linktitle: "Aspose.Email for .NET 26.12 Release Notes"
title: "Aspose.Email for .NET 26.12 Release Notes"
weight: 5
description: "Aspose.Email for .NET 26.12 Release Notes - latest updates, improvements, and fixes."
type: "repository"
layout: "release"
family_listing_page_title: "Aspose.Email for .NET 26.12 Release Notes"
---

{{% alert color="primary" %}}

This page contains release notes information for Aspose.Email for .NET 26.12

{{% /alert %}}

## **All Changes**

|**Key**|**Summary**|**Category**|
| :- | :- | :- |
|EMAILNET-41912|Implement OLM format file writer|Feature|
|EMAILNET-41941|Implement NSF folder enumeration and reading|Feature|
|EMAILNET-41943|Provide creating/saving MapiJournal item from/to ics format.|Feature|
|EMAILNET-41921|Add asynchronous methods to TgzBackupBuilder.|Enhancement|
|EMAILNET-41933|Add MapiTask.ProductId and preserve PRODID in MapiTask.FromVTodo|Enhancement|
|EMAILNET-41929|Issue with nested folders when exporting to Zimbra.|Bug|

## New Features and Enhancements

### Implement OLM format file writer

Aspose.Email now supports creating OLM (Outlook for Mac) archives and adding items to existing ones. The new `OlmStorageWriter` class lets you:

- create a new OLM archive in a file or a stream (with or without the default Outlook folders);
- open an existing archive to append items, either in place or by writing to a copy;
- create mail folders, including nested folders and mail account folders;
- add `MapiMessage` and `MailMessage` items one at a time or in batches;
- manage the archive's categories.

Folder paths use the same format as `OlmFolder.Path` in `OlmStorage`: `Inbox`, `Inbox\Projects\2026` for folders on "My Computer", and `Accounts\user@mail.com\Inbox` for mail account folders. You can use `\` or `/` as the separator. If a folder does not exist yet, it is created together with any missing parent folders.

Items are written to the storage straight away, so they don't build up in memory. The archive's central directory is written when `Close()` or `Dispose()` is called. The archive can't be read until that happens.

#### New API

```csharp
public class OlmStorageWriter : IDisposable
{
    public OlmStorageWriter(string fileName);
    public OlmStorageWriter(string fileName, bool createDefaultFolders);
    public OlmStorageWriter(Stream stream);
    public OlmStorageWriter(Stream stream, bool createDefaultFolders);

    public static OlmStorageWriter Create(string fileName);
    public static OlmStorageWriter Create(Stream stream);
    public static OlmStorageWriter Open(string fileName);
    public static OlmStorageWriter Open(string fileName, string outputFileName);
    public static OlmStorageWriter Open(Stream stream);

    public IList<string> GetFolders();
    public bool FolderExists(string folderPath);
    public string CreateFolder(string folderPath);
    public string CreateFolder(string parentPath, string name);

    public string AddMessage(string folderPath, MapiMessage message);
    public string AddMessage(string folderPath, MailMessage message);
    public string AddMessage(string folderPath, MailMessage message, bool isRead);
    public IList<string> AddMessages(string folderPath, IEnumerable<MapiMessage> messages);
    public IList<string> AddMessages(string folderPath, IEnumerable<MailMessage> messages);

    public void AddCategory(string name, string color);
    public IList<OlmItemCategory> GetCategories();

    public void Close();
    public void Dispose();
}
```

The `AddMessage` methods return the entry ID of the added item. You can pass this ID to `OlmStorage.ExtractMapiMessage(string)` later.

#### Code examples

Create a new OLM archive:

```csharp
using (var writer = new OlmStorageWriter("new.olm"))
{
    // Create a folder hierarchy (missing parent folders are created automatically)
    writer.CreateFolder(@"Inbox\Projects\2026");

    // Add messages from MSG and EML files
    writer.AddMessage(@"Inbox\Projects\2026", MapiMessage.Load("message.msg"));
    writer.AddMessage("Sent Items", MailMessage.Load("message.eml"));

    // Folders of a mail account
    writer.AddMessage(@"Accounts\user@example.com\Inbox",
        new MailMessage("from@example.com", "user@example.com", "Hello", "Account message"));
} // the archive catalog is written on Dispose/Close
```

Add categories and control the read status of messages:

```csharp
using (var writer = new OlmStorageWriter("categories.olm", createDefaultFolders: false))
{
    writer.AddCategory("Important", "#FF0000");

    var msg = new MapiMessage("from@example.com", "to@example.com", "Unread message", "Body");
    msg.Categories = new[] { "Important" };
    msg.SetMessageFlags(MapiMessageFlags.MSGFLAG_UNSENT); // not MSGFLAG_READ - the message will be unread
    writer.AddMessage("Inbox", msg);

    // MailMessage can be added as unread explicitly
    writer.AddMessage("Inbox", MailMessage.Load("message.eml"), isRead: false);

    foreach (var category in writer.GetCategories())
        Console.WriteLine($"{category.Name}: {category.Color}");
}
```

Append items to an existing OLM archive:

```csharp
// Copy the existing archive to a new file and append messages to the copy
// (use OlmStorageWriter.Open("archive.olm") to modify the original file in place)
using (var writer = OlmStorageWriter.Open("archive.olm", "appended.olm"))
{
    foreach (var folderPath in writer.GetFolders())
        Console.WriteLine(folderPath);

    if (!writer.FolderExists(@"Inbox\Archive"))
        writer.CreateFolder("Inbox", "Archive");

    string entryId = writer.AddMessage(@"Inbox\Archive", MapiMessage.Load("message.msg"));
    Console.WriteLine("Added message entry ID: " + entryId);
}
```

Write an OLM archive to a stream. The stream doesn't need to support seeking, and `Dispose` doesn't close it:

```csharp
using (var stream = File.Create("stream.olm"))
using (var writer = new OlmStorageWriter(stream))
{
    var messages = Directory.GetFiles(".", "*.msg").Select(MapiMessage.Load);
    var ids = writer.AddMessages("Inbox", messages);
    Console.WriteLine($"{ids.Count} message(s) added");
}
```

### Provide new methods to NotesStorageFacility class

The `NotesStorageFacility` class, used to read IBM/HCL Notes NSF databases, has new methods. They let you count the items in a database, get its folder structure, read the messages of a single folder, and extract a message by its note ID.

The new `NsfFolder` class represents a folder in the database. In Notes, a folder is a view note whose `$Flags` item contains the letter `F`. "All Documents" and "Sent" in a mail database are usually views with a selection formula rather than real folders, so they may not be listed.

#### New API

```csharp
public class NotesStorageFacility : IDisposable
{
    // Number of items (mail messages, calendar entries and other data documents) in the database.
    // This is exactly how many messages EnumerateMessages() returns.
    public int GetTotalItemsCount();

    // Messages of the specified folder.
    public IEnumerable<MailMessage> EnumerateMessages(NsfFolder folder);

    // Folders of the database, ordered by name, with Parent and SubFolders set for nested folders.
    public IEnumerable<NsfFolder> EnumerateFolders();

    // The folder with this name or path (case-insensitive), or null if not found.
    public NsfFolder GetFolder(string nameOrPath);

    // Extracts a message by its note ID.
    public MailMessage ExtractMessage(int noteId);
}

public sealed class NsfFolder
{
    public string Name { get; }
    public string FullPath { get; }
    public string DesignTitle { get; }
    public int NoteId { get; }
    public string NoteIdHex { get; }
    public IList<int> DocumentIds { get; }
    public int ItemsCount { get; }
    public IList<int> DeletedStillListed { get; }
    public NsfFolder Parent { get; }
    public IList<NsfFolder> SubFolders { get; }
    public bool IsSystemFolder { get; }
}
```

#### Code examples

Get the number of items and list the folders of an NSF database:

```csharp
using (var nsf = new NotesStorageFacility("mailbox.nsf"))
{
    Console.WriteLine($"Total items: {nsf.GetTotalItemsCount()}");

    foreach (var folder in nsf.EnumerateFolders())
        Console.WriteLine($"{folder.FullPath} ({folder.ItemsCount} items), system: {folder.IsSystemFolder}");
}
```

Read the messages of a folder, then extract one message by its note ID:

```csharp
using (var nsf = new NotesStorageFacility("mailbox.nsf"))
{
    // Folder name or full path, case-insensitive; null if not found
    NsfFolder inbox = nsf.GetFolder("Inbox");
    if (inbox != null)
    {
        foreach (MailMessage message in nsf.EnumerateMessages(inbox).Take(10))
            Console.WriteLine(message.Subject);

        // Extract a single message by its note ID
        if (inbox.DocumentIds.Count > 0)
        {
            MailMessage first = nsf.ExtractMessage(inbox.DocumentIds[0]);
            first.Save("first.eml");
        }
    }
}
```

### Add MapiTask.ProductId and preserve PRODID in MapiTask.FromVTodo

A new `MapiTask.ProductId` property gets or sets the identifier of the product that created the task. This value comes from the iCalendar `PRODID` property.

`MapiTask.FromVTodo` now keeps the `PRODID` value of the source iCalendar file. The value is stored in the task and is not lost when the task is saved to MSG or back to ICS. If `ProductId` is not set, the default Aspose.Email product identifier is written when the task is saved to ICS.

#### New API

```csharp
public class MapiTask : MapiMessageItemBase
{
    // Gets or sets the identifier of the product that created the calendar item.
    public string ProductId { get; set; }
}
```

#### Code examples

Read the product identifier of a task loaded from an iCalendar (VTODO) file:

```csharp
MapiTask task = MapiTask.FromVTodo("task.ics");
Console.WriteLine(task.Subject);   // Prepare the release notes
Console.WriteLine(task.ProductId); // -//Mozilla.org/NONSGML Mozilla Calendar V1.1//EN
```

Set your own product identifier when you save a task to ICS:

```csharp
var newTask = new MapiTask("Review pull request", "Check the changes", DateTime.Now, DateTime.Now.AddDays(1));
newTask.ProductId = "-//My Company//My Task Manager 1.0//EN";
newTask.Save("new-task.ics", TaskSaveFormat.Ics); // PRODID:-//My Company//My Task Manager 1.0//EN
```

### Add asynchronous methods to TgzBackupBuilder

`TgzBackupBuilder` creates GZip-compressed TAR archives that Zimbra can import with `zmmailbox importMailbox`. It now has asynchronous versions of its build methods. You can use them to create Zimbra backups without blocking the calling thread, for example in UI applications or web services.

- `BuildAsync(string inputDirectory, ...)` is the asynchronous version of `Build(string, string, string)`. It scans a directory tree of EML files and keeps the sub-folder structure in the archive. File I/O is asynchronous: EML files are read and the archive is written through `FileStream` objects opened with `FileOptions.Asynchronous`.
- `BuildAsync(Stream mboxStream, ...)` reads messages from an mbox stream asynchronously and puts them all directly under `rootFolderName`. The stream must be readable and positioned at the start of the mbox data. The method does not dispose the stream. For the best performance, open the file with `FileOptions.Asynchronous`.

Both methods support cancellation. If the operation is cancelled, the partly written archive is deleted and an `OperationCanceledException` is thrown.

#### New API

```csharp
public static class TgzBackupBuilder
{
    public static Task<BuildResult> BuildAsync(string inputDirectory, string outputArchive, string rootFolderName,
        CancellationToken cancellationToken = default(CancellationToken));

    public static Task<BuildResult> BuildAsync(Stream mboxStream, string outputArchive, string rootFolderName,
        CancellationToken cancellationToken = default(CancellationToken));
}
```

#### Code examples

Create a Zimbra backup from a folder of EML files:

```csharp
BuildResult result = await TgzBackupBuilder.BuildAsync("Mail", "backup.tgz", "Imported");

Console.WriteLine($"Messages written: {result.MessagesWritten}");
foreach (string error in result.Errors)
    Console.WriteLine($"Skipped: {error}");
```

Create a Zimbra backup from an mbox file:

```csharp
using (var mbox = new FileStream("archive.mbox", FileMode.Open, FileAccess.Read, FileShare.Read,
           81920, FileOptions.Asynchronous | FileOptions.SequentialScan))
{
    BuildResult result = await TgzBackupBuilder.BuildAsync(mbox, "mbox-backup.tgz", "Imported");
    Console.WriteLine($"Messages written: {result.MessagesWritten}");
}
```

Cancel the operation:

```csharp
using (var cts = new CancellationTokenSource())
{
    cts.Cancel(); // e.g. the user pressed "Cancel"
    try
    {
        await TgzBackupBuilder.BuildAsync("Mail", "cancelled.tgz", "Imported", cts.Token);
    }
    catch (OperationCanceledException)
    {
        // the partially written archive is deleted
        Console.WriteLine("Cancelled, archive exists: " + File.Exists("cancelled.tgz"));
    }
}
```

### Provide creating/saving MapiJournal item from/to ics format

You can now save `MapiJournal` items to the iCalendar (ICS) format and load them from it. A journal entry is written as a `VJOURNAL` component. This makes it possible to exchange Outlook journal items with calendar applications and services that support iCalendar, and to convert between ICS and MSG.

#### New API

```csharp
public enum JournalSaveFormat
{
    Msg, // Outlook message (.msg)
    Ics  // iCalendar (.ics) with a VJOURNAL
}

public sealed class MapiJournal : MapiMessageItemBase
{
    public void Save(string filePath, JournalSaveFormat saveFormat);
    public void Save(Stream stream, JournalSaveFormat saveFormat);

    public static MapiJournal FromVJournal(string filePath);
    public static MapiJournal FromVJournal(string filePath, bool detectEncoding);
    public static MapiJournal FromVJournal(Stream stream);
    public static MapiJournal FromVJournal(Stream stream, bool detectEncoding);
}
```

The `detectEncoding` parameter detects the encoding of the data from its byte order mark (BOM).

#### Code examples

Create a journal entry and save it to ICS:

```csharp
var journal = new MapiJournal("Phone call", "Discussed the release plan", "Phone call", "Phone call");
journal.StartTime = new DateTime(2026, 12, 1, 10, 0, 0);
journal.EndTime = journal.StartTime.AddMinutes(30);

// Save as iCalendar with a VJOURNAL component
journal.Save("journal.ics", JournalSaveFormat.Ics);
```

Load a journal entry from ICS and convert it to MSG:

```csharp
MapiJournal loaded = MapiJournal.FromVJournal("journal.ics");
Console.WriteLine($"{loaded.Subject}, {loaded.StartTime:yyyy-MM-dd HH:mm}"); // Phone call, 2026-12-01 10:00
Console.WriteLine(loaded.Body);                                             // Discussed the release plan

// Convert to MSG
loaded.Save("journal.msg", JournalSaveFormat.Msg);
```