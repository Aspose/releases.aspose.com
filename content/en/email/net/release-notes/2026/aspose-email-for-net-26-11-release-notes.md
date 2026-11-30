---
id: "aspose-email-for-net-26-11-release-notes"
slug: "aspose-email-for-net-26-11-release-notes"
linktitle: "Aspose.Email for .NET 26.11 Release Notes"
title: "Aspose.Email for .NET 26.11 Release Notes"
weight: 10
description: "Aspose.Email for .NET 26.11 Release Notes - latest updates, improvements, and fixes."
type: "repository"
layout: "release"
family_listing_page_title: "Aspose.Email for .NET 26.11 Release Notes"
---

{{% alert color="primary" %}}

This page contains release notes information for Aspose.Email for .NET 26.11

{{% /alert %}}

## **All Changes**

|**Key**|**Summary**|**Category**|
| :- | :- | :- |
|EMAILNET-39552|JMAP client implementation|Feature|
|EMAILNET-41915|TgzReader.CurrentDirectory uses the OS path separator instead of the archive path format|Enhancement|
|EMAILNET-41901|HeaderCollection.Set throws for an empty or null value, while Add accepts it|Enhancement|
|EMAILNET-41914|TgzBackupBuilder.Build adds invalid and empty .eml files to the archive without reporting errors|Bug|
|EMAILNET-41913|EML to MSG conversion does not write PR_ATTACH_DISPOSITION from the MIME Content-Disposition header|Bug|
|EMAILNET-41902|MapiMessage.Headers: removing all headers has no effect, the headers come back at once|Bug|
|EMAILNET-41905|GraphClient.FetchAttachment - BinaryData Returns Null in Version 26.9.0.0|Bug|
|EMAILNET-41857|VCardSaveOptions.PreferredTextEncoding = UTF-16/UTF-32 produces a mixed-encoding, unreadable vCard|Bug|
|EMAILNET-41899|Provide correct loading/saving VCardSecurity component from/to Vcard 4.0 version files|Bug|
|EMAILNET-41854|NOTE with embedded line breaks|Bug|

## New Features

### Added JMAP client support

The library now includes a JMAP client, enabling applications to connect to JMAP-compatible mail servers for folder, message, and identity operations. This addition simplifies integration with modern email services by providing synchronous and asynchronous APIs for common email tasks.

> JMAP (JSON Meta Application Protocol) is an open standard that uses JSON over HTTPS to access and synchronize email, contacts, and calendars. It offers a modern alternative to IMAP for email, with push notifications and incremental synchronization.

**Public API Changes:**

- `Aspose.Email.Clients.Jmap.JmapClient` - Accesses JMAP mail using Aspose.Email messages and metadata.
- `Aspose.Email.Clients.Jmap.JmapClientOptions` - Connection settings for a JMAP server.
- `Aspose.Email.Clients.Jmap.JmapFolderInfo` - A named set of Emails (JMAP's analogue of a mail folder / IMAP mailbox).
- `Aspose.Email.Clients.Jmap.JmapFolderRights` - Rights a user has on a mailbox.
- `Aspose.Email.Clients.Jmap.JmapIdentityInfo` - A sending identity (name/email/replyTo used as the From when submitting mail); analogous to configuring a MailAddress + display name on Aspose's SmtpClient.
- `Aspose.Email.Clients.Jmap.JmapMessageInfo` - Metadata of a JMAP email.
- `Aspose.Email.Clients.Jmap.JmapSessionInfo` - The JMAP Session resource. Describes server capabilities, accounts, and the URL templates used for every subsequent request.
- `Aspose.Email.Clients.Jmap.JmapAccountInfo` - Represents an individual account within a JMAP Session.

**Code Example:**

```csharp
using Aspose.Email;
using Aspose.Email.Clients.Jmap;
using Aspose.Email.Tools.Search;

using (var client = new JmapClient(new JmapClientOptions
{
    SessionUrl = new Uri("https://mail.example.com/.well-known/jmap"),
    AccessToken = accessToken
}))
{
    client.Connect();
    var folders = client.ListFolders();
    var search = new MailQueryBuilder();
    search.Subject.Contains("invoice", true);
    var messages = client.ListMessages(folderId, search.GetQuery(), position: 0, limit: 50);

    foreach (var info in messages)
    {
        using (MailMessage message = client.FetchMessage(info.Id))
        {
            // Process message.Body, HtmlBody, Attachments and LinkedResources as usual.
        }
    }

    client.SetMessageKeyword(messageId, "$seen", true);
    string importedId = client.AppendMessage(folderId, outgoingMessage);
    var identities = client.ListIdentities();
    string submissionId = client.Send(outgoingMessage, identityId, draftsFolderId);
}
```
