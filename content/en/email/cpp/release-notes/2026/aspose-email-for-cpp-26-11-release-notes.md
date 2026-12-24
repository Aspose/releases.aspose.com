---
id: "aspose-email-for-cpp-26-11-release-notes"
slug: "aspose-email-for-cpp-26-11-release-notes"
linktitle: "Aspose.Email for C++ 26.11 Release Notes"
title: "Aspose.Email for C++ 26.11 Release Notes"
weight: 30
description: "Aspose.Email for C++ 26.11 adds typed MAPI item loading, iCalendar import, and improved calendar busy-status handling."
type: "repository"
layout: "release"
family_listing_page_title: "Aspose.Email for C++ 26.11 Release Notes"
---

{{% alert color="primary" %}}

This page contains release notes for Aspose.Email for C++ 26.11.

{{% /alert %}}

This release brings MAPI and calendar improvements from [Aspose.Email for .NET 26.10](/email/net/release-notes/2026/aspose-email-for-net-26-10-release-notes/) to C++.

## New Features

### Load and Save MAPI Items

Use the static `Load` methods to obtain a typed MAPI item directly from a file or stream. Contacts can be loaded from Outlook MSG or vCard, and calendar items can be loaded from Outlook MSG or iCalendar. The default `Save` format is vCard for contacts and iCalendar for calendar items.

#### Public API Changes

| Types | Added overloads |
| --- | --- |
| `MapiNote`, `MapiTask`, `MapiJournal`, `MapiContact`, `MapiCalendar`, `MapiDistributionList` | `Load(System::String)`, `Load(System::SharedPtr<System::IO::Stream>)` |
| `MapiNote`, `MapiTask` | `Save(System::String)`, `Save(System::SharedPtr<System::IO::Stream>)` |

#### Save and Reload a Note and a Task

The note is saved as an Outlook MSG file. The task is saved to a memory stream and loaded from the beginning of that stream, so the example does not need to rewind it.

```cpp
#include <Mapi/MapiNote.h>
#include <Mapi/MapiTask.h>
#include <Mapi/NoteColor.h>
#include <system/console.h>
#include <system/date_time.h>
#include <system/io/directory.h>
#include <system/io/memory_stream.h>

using namespace Aspose::Email::Mapi;

int main()
{
    System::IO::Directory::CreateDirectory_(u"out");

    auto note = System::MakeObject<MapiNote>(u"Reminder", u"Call the supplier on Monday");
    note->set_Color(NoteColor::Yellow);
    note->Save(u"out/reminder.msg");

    auto loadedNote = MapiNote::Load(u"out/reminder.msg");
    const bool isYellow = loadedNote->get_Color() == NoteColor::Yellow;
    System::Console::WriteLine(loadedNote->get_Subject() + (isYellow ? u": Yellow" : u": unexpected color"));

    auto today = System::DateTime::get_Today();
    auto task = System::MakeObject<MapiTask>(u"Prepare report", u"Q3 figures", today, today.AddDays(3));
    auto stream = System::MakeObject<System::IO::MemoryStream>();
    task->Save(stream);

    // Load reads from the beginning of the stream.
    auto loadedTask = MapiTask::Load(stream);
    System::Console::WriteLine(loadedTask->get_Subject() + u", due " +
                               loadedTask->get_DueDate().ToString(u"d"));
    return isYellow ? 0 : 1;
}
```

#### Save a Contact as vCard and a Calendar Item as iCalendar

This example uses the default formats, then loads the same contact from an Outlook MSG file.

```cpp
#include <Mapi/ContactSaveFormat.h>
#include <Mapi/MapiCalendar.h>
#include <Mapi/MapiContact.h>
#include <Mapi/MapiContactElectronicAddress.h>
#include <Mapi/MapiContactElectronicAddressPropertySet.h>
#include <system/console.h>
#include <system/date_time.h>
#include <system/io/directory.h>

using namespace Aspose::Email::Mapi;

int main()
{
    System::IO::Directory::CreateDirectory_(u"out");

    auto contact = System::MakeObject<MapiContact>(
        u"John Smith", u"john@example.com", u"Contoso", u"+1 555 0100");
    contact->Save(u"out/john.vcf");
    auto loadedContact = MapiContact::Load(u"out/john.vcf");
    System::Console::WriteLine(
        loadedContact->get_ElectronicAddresses()->get_Email1()->get_EmailAddress());

    auto meeting = System::MakeObject<MapiCalendar>(
        u"Room 7", u"Project sync", u"Agenda attached",
        System::DateTime(2026, 11, 3, 10, 0, 0), System::DateTime(2026, 11, 3, 11, 0, 0));
    meeting->Save(u"out/sync.ics");
    auto loadedMeeting = MapiCalendar::Load(u"out/sync.ics");
    System::Console::WriteLine(loadedMeeting->get_Subject() + u" at " + loadedMeeting->get_Location());

    // The same Load method also reads Outlook MSG files.
    contact->Save(u"out/john.msg", ContactSaveFormat::Msg);
    auto fromMsg = MapiContact::Load(u"out/john.msg");
    System::Console::WriteLine(fromMsg->get_ElectronicAddresses()->get_Email1()->get_EmailAddress());
}
```

#### Handle a File of the Wrong Item Type

When a file holds a different MAPI item type, `Load` throws a `System::InvalidOperationException` with the actual item type in the message. This example saves a task and attempts to load it as a note.

```cpp
#include <Mapi/MapiNote.h>
#include <Mapi/MapiTask.h>
#include <system/console.h>
#include <system/date_time.h>
#include <system/exceptions.h>
#include <system/io/directory.h>

using namespace Aspose::Email::Mapi;

int main()
{
    System::IO::Directory::CreateDirectory_(u"out");
    auto today = System::DateTime::get_Today();
    auto task = System::MakeObject<MapiTask>(u"Prepare report", u"Q3 figures", today, today.AddDays(3));
    task->Save(u"out/task.msg");

    try
    {
        MapiNote::Load(u"out/task.msg");
    }
    catch (const System::InvalidOperationException& error)
    {
        System::Console::WriteLine(error->get_Message());
        return 0;
    }

    System::Console::WriteLine(u"Expected the task to be rejected as a note.");
    return 1;
}
```

### Read iCalendar Files and Streams

`MapiCalendar::FromIcs` creates a calendar item from a path or stream. The import preserves scheduling details such as the organizer, attendees, recurrence, reminders, all-day events, time zones, and UID. When a file contains multiple events, `FromIcs` returns the first one.

#### Public API Changes

- `MapiCalendar::FromIcs(System::String filePath)`
- `MapiCalendar::FromIcs(System::String filePath, bool detectEncoding)`
- `MapiCalendar::FromIcs(System::SharedPtr<System::IO::Stream> stream)`
- `MapiCalendar::FromIcs(System::SharedPtr<System::IO::Stream> stream, bool detectEncoding)`

#### Convert an iCalendar File to Outlook MSG

```cpp
#include <Calendar/AppointmentSaveFormat.h>
#include <Mapi/MapiCalendar.h>
#include <system/io/directory.h>

int main()
{
    System::IO::Directory::CreateDirectory_(u"out");
    auto meeting = Aspose::Email::Mapi::MapiCalendar::FromIcs(u"data/invite.ics");
    meeting->Save(u"out/invite.msg", Aspose::Email::Calendar::AppointmentSaveFormat::Msg);
}
```

#### Detect the Encoding of an iCalendar Stream

Pass `true` for `detectEncoding` to read the byte order mark. For this example, place a UTF-16 iCalendar file with a BOM at `data/exported.ics`.

```cpp
#include <Mapi/MapiCalendar.h>
#include <system/console.h>
#include <system/io/file.h>
#include <system/io/file_stream.h>
#include <system/scope_guard.h>

int main()
{
    auto stream = System::IO::File::OpenRead(u"data/exported.ics");
    auto closeStream = System::MakeScopeGuard([stream] { stream->Close(); });

    auto meeting = Aspose::Email::Mapi::MapiCalendar::FromIcs(stream, /* detectEncoding */ true);
    System::Console::WriteLine(meeting->get_Subject());
}
```

## Process MAPI Files in a C++ Application

The MAPI load and save examples use the synchronous C++ APIs. An application can schedule independent conversions with `std::async` or check a deadline between files.

### Load and Save a Message and a Contact

```cpp
#include <Mapi/ContactSaveFormat.h>
#include <Mapi/MapiContact.h>
#include <Mapi/MapiMessage.h>
#include <system/io/directory.h>

using namespace Aspose::Email::Mapi;

int main()
{
    System::IO::Directory::CreateDirectory_(u"out");

    auto message = MapiMessage::Load(u"data/message.msg");
    message->set_Subject(u"Re: " + message->get_Subject());
    message->Save(u"out/reply.msg");

    auto contact = MapiContact::Load(u"data/john.vcf");
    contact->Save(u"out/john_from_vcard.msg", ContactSaveFormat::Msg);
}
```

### Convert a Folder of iCalendar Files in Parallel

Each worker loads one iCalendar file and saves it to a separate MSG file. Calling `get()` on each future waits for completion and propagates any exception from the conversion.

```cpp
#include <Calendar/AppointmentSaveFormat.h>
#include <Mapi/MapiCalendar.h>
#include <system/array.h>
#include <system/io/directory.h>
#include <system/io/path.h>
#include <system/string.h>

#include <future>
#include <vector>

using Aspose::Email::Calendar::AppointmentSaveFormat;
using Aspose::Email::Mapi::MapiCalendar;
using System::IO::Directory;
using System::IO::Path;

int main()
{
    Directory::CreateDirectory_(u"out");
    auto files = Directory::GetFiles(u"data/invites", u"*.ics");
    std::vector<std::future<void>> conversions;

    for (const auto& file : files)
    {
        auto target = Path::Combine(u"out", Path::GetFileNameWithoutExtension(file) + u".msg");
        conversions.emplace_back(std::async(std::launch::async, [file, target]
        {
            auto meeting = MapiCalendar::FromIcs(file);
            meeting->Save(target, AppointmentSaveFormat::Msg);
        }));
    }

    for (auto& conversion : conversions)
    {
        conversion.get();
    }
}
```

### Stop a Note Batch Between Files

The loop checks the deadline before each file. A load that has already started runs to completion.

```cpp
#include <Mapi/MapiNote.h>
#include <system/array.h>
#include <system/console.h>
#include <system/io/directory.h>

#include <chrono>

int main()
{
    using Clock = std::chrono::steady_clock;
    const auto deadline = Clock::now() + std::chrono::minutes(1);
    auto files = System::IO::Directory::GetFiles(u"data/notes", u"*.msg");

    for (const auto& file : files)
    {
        // An operation in progress runs to completion. Check the deadline before the next one.
        if (Clock::now() >= deadline)
        {
            System::Console::WriteLine(u"Stopped: the time limit was reached.");
            break;
        }

        auto note = Aspose::Email::Mapi::MapiNote::Load(file);
        System::Console::WriteLine(note->get_Subject());
    }
}
```

## Behavior Changes

### Preserve Calendar Busy Status on Import

`MapiCalendar::FromIcs`, `MapiCalendar::Load` for iCalendar data, and `MapiMessage::FromMailMessage` for meeting requests recognize `X-MICROSOFT-CDO-BUSYSTATUS`. Supported values include `Free`, `Tentative`, `Busy`, and `OutOfOffice`. When the property is missing or its value is unsupported, the busy status is derived from `STATUS` and `TRANSP`.

#### Preserve OutOfOffice When Saving and Reloading an iCalendar File

```cpp
#include <Mapi/MapiCalendar.h>
#include <Mapi/MapiCalendarBusyStatus.h>
#include <system/console.h>
#include <system/date_time.h>
#include <system/enum.h>
#include <system/io/directory.h>

using namespace Aspose::Email::Mapi;

int main()
{
    System::IO::Directory::CreateDirectory_(u"out");
    auto today = System::DateTime::get_Today();
    auto meeting = System::MakeObject<MapiCalendar>(u"Home", u"Day off", u"", today, today.AddDays(1));
    meeting->set_BusyStatus(MapiCalendarBusyStatus::OutOfOffice);
    meeting->Save(u"out/dayoff.ics");

    auto status = MapiCalendar::Load(u"out/dayoff.ics")->get_BusyStatus();
    System::Console::WriteLine(System::Enum<MapiCalendarBusyStatus>::GetName(status));
    return status == MapiCalendarBusyStatus::OutOfOffice ? 0 : 1;
}
```

#### Read Tentative from a Meeting Request

Use a meeting-request EML with `STATUS:CONFIRMED` and `X-MICROSOFT-CDO-BUSYSTATUS:TENTATIVE` at `data/invite.eml`. The conversion preserves `Tentative` as the busy status.

```cpp
#include <MailMessage.h>
#include <Mapi/MapiCalendar.h>
#include <Mapi/MapiCalendarBusyStatus.h>
#include <Mapi/MapiMessage.h>
#include <system/console.h>
#include <system/enum.h>

using namespace Aspose::Email::Mapi;

int main()
{
    auto message = Aspose::Email::MailMessage::Load(u"data/invite.eml");
    auto mapiMessage = MapiMessage::FromMailMessage(message);
    auto request = System::ExplicitCast<MapiCalendar>(mapiMessage->ToMapiMessageItem());

    auto status = request->get_BusyStatus();
    System::Console::WriteLine(System::Enum<MapiCalendarBusyStatus>::GetName(status));
    return status == MapiCalendarBusyStatus::Tentative ? 0 : 1;
}
```
