---
id: "aspose-tasks-for-python-net-26-12-release-notes"
slug: "aspose-tasks-for-python-net-26-12-release-notes"
linktitle: "Aspose.Tasks for Python via .NET 26.12 Release Notes"
title: "Aspose.Tasks for Python via .NET 26.12 Release Notes"
weight: 89
description: "The page contains the release notes for Aspose.Tasks for Python via .NET 26.12."
type: "repository"
layout: "release"
hideChildren: false
toc: false
family_listing_page_title: "Aspose.Tasks for Python via .NET 26.12 Release Notes"
menuItemWithNoContent: false
---

{{% alert color="primary" %}}

This page contains release notes information for [Aspose.Tasks for Python via .Net 26.12](https://pypi.org/project/aspose-tasks/26.12.0/).

{{% /alert %}}

## **All Changes**

|**Key**|**Summary**|**Issue Type**|
| :- | :- | :- |
| TASKSNET-11742 | Remove .NET 4.6.1 from the release package | Enhancement |
| TASKSNET-11876 | Fix incorrect TaskBaseline.Cost value when reading project from MPP | Bug |
| TASKSNET-11874 | Fix empty summary task date is corrupted during project loading | Bug |
| TASKSNET-11831 | Fix baseline timephased data for resource costs and work is missing when opening file in MS Project | Bug |

This release introduces a new Python binding for Aspose.Tasks. The public import namespace remains `aspose.tasks`. The following changes are relative to the 26.11.0 Python package.

## Backwards incompatible changes

### External types migration

Update imports of external drawing types used by the Tasks API:

| Previous import | New import |
| --- | --- |
| `aspose.pydrawing.Color` | `aspose.tasks.types.Color` |
| `aspose.pydrawing.KnownColor` | `aspose.tasks.types.KnownColor` |
| `aspose.pydrawing.Size` | `aspose.tasks.types.Size` |
| `aspose.pydrawing.SizeF` | `aspose.tasks.types.SizeF` |
| `aspose.pydrawing.imaging.PixelFormat` | `aspose.tasks.types.PixelFormat` |

```python
# Before
from aspose.pydrawing import Color, Size

# After
from aspose.tasks.types import Color, Size
```

### Image properties

The following three properties of `aspose.tasks.visualization.HeaderFooterInfo`, also inherited by `PageLegend`, now use encoded image data (`left_image`, `centered_image`, `right_image`). They accept `bytes`, `bytearray`, a filename as `str` or `os.PathLike[str]`, a binary stream, or `None` and return PNG-encoded image data as a `bytearray`, or `None` if no image is assigned.

```python
from pathlib import Path
from aspose.tasks.visualization import HeaderFooterInfo

header = HeaderFooterInfo()
header.left_image = Path("logo.png")
Path("exported-logo.png").write_bytes(header.left_image)
header.left_image = None
```

### Removed API

| Previous API | Migration |
| --- | --- |
| `aspose.tasks.Project.print()` | Direct printing is no longer exposed. Export the project to a supported format such as PDF if a separate printing workflow is needed. |
| `aspose.tasks.saving.PrintOptions` | Removed together with the printing API. |

## New features and public API

### Path handling

All parameters that represent file names or filesystem paths now accept both `str` and `os.PathLike[str]` objects.

```python
output_dir = Path.home() / "Documents" / "Projects"

# Before
project.save(os.path.join(output_dir, "MyProject.mpp"))

# Now
project.save(output_dir / "MyProject.mpp")
```

### Typed fields

The new key classes `Prj`, `Tsk`, `Rsc` and `Asn` provide typed access to project, task, resource and resource-assignment fields through Python indexers.

```python
from aspose.tasks import Project, Tsk, Rsc, Asn, Prj

project = Project()
task = project.root_task.children.add("Task 1")
task[Tsk.NAME] = "Updated task"
duration = task[Tsk.DURATION]
resource = project.resources.add("Resource 1")
resource[Rsc.NAME] = "Updated resource"
assignment = project.resource_assignments.add(task, resource)
assignment[Asn.UNITS] = 0.5
start = project[Prj.START_DATE]
```

| Class | Field class | Fields |
| --- | --- | --- |
| `Task` | `Tsk` | `NAME`, `ID`, `UID`, `START`, `FINISH`, `DURATION`, … |
| `Project` | `Prj` | `NAME`, `TITLE`, `START_DATE`, `WORK_FORMAT`, … |
| `Resource` | `Rsc` | `NAME`, `TYPE`, `START`, `STANDARD_RATE`, `OVERTIME_RATE`, `GROUP`, … |
| `ResourceAssignment` | `Asn` | `START`, `FINISH`, `WORK`, `UNITS`, `PEAK_UNITS`, … |

Refer to the API Reference for the full list of fields. Existing named properties remain available.

### Culture support

The `aspose.tasks` package provides `get_culture()` to retrieve the current culture, `set_culture()` to set the culture, and the `culture()` context manager to temporarily change the culture and automatically restore the previous one when the scope exits.

```python
from aspose.tasks import get_culture, set_culture, culture

# save and restore culture, method 1
previous_culture = get_culture()
set_culture("fr-FR")
# Culture-sensitive project operations
set_culture(previous_culture)

# save and restore culture, method 2
with culture("fr-FR"):
    # Culture-sensitive project operations
    pass
```

### Python delegate, event and cancellation support

Python functions can now be used directly as delegate callbacks and event handlers. Cancellation is supported through `threading.Event`.

Newly exposed properties and events:

| API | Description |
| --- | --- |
| `FontSettings.font_resolve_callback` | Font resolution callback. |
| `LoadOptions.error_handler` | Parse error callback. |
| `ParseErrorArgs.exception` | Exception associated with a parse error. |
| `LoadOptions.cancellation_token`<br>`leveling.LevelingOptions.cancellation_token` | Cancellation via `threading.Event`. |
| `ProjectServerManager.executing_web_request` | Event raised when a web request is executed. |
| `saving.SimpleSaveOptions.tasks_comparer` | Task comparer; inherited by derived saving options. |
| `saving.SimpleSaveOptions.tasks_filter` | Task filter; inherited by derived saving options. |
| `saving.SaveOptions.task_link_drawing_callback` | Task-link drawing callback; inherited by derived saving options. |
| `visualization.BarStyle.bottom_bar_text_converter`<br>`visualization.BarStyle.inside_bar_text_converter`<br>`visualization.BarStyle.left_bar_text_converter`<br>`visualization.BarStyle.right_bar_text_converter`<br>`visualization.BarStyle.top_bar_text_converter`<br>`visualization.GanttBarStyle.bottom_bar_text_converter`<br>`visualization.GanttBarStyle.inside_bar_text_converter`<br>`visualization.GanttBarStyle.left_bar_text_converter`<br>`visualization.GanttBarStyle.right_bar_text_converter`<br>`visualization.GanttBarStyle.top_bar_text_converter` | Custom text converter. |
| `visualization.TimescaleTier.date_time_converter` | Custom date/time converter. |

**Example 1: Delegate callback** — replace a requested font when exporting a project to PDF.

```python
from aspose.tasks.saving import PdfSaveOptions

def resolve_font(args):
    if args.requested_font_name == "Comic Sans MS":
        args.resolved_font_name = "Arial"

options = PdfSaveOptions()
options.font_settings.font_resolve_callback = resolve_font
project.save("MyProject.pdf", options)
```

**Example 2: Event handler** — subscribe to web requests made by a project server manager.

```python
def on_web_request(sender, args):
    print("Executing a web request")

manager.executing_web_request.subscribe(on_web_request)
for info in manager.get_project_list():
    print(info.name)
manager.executing_web_request.unsubscribe(on_web_request)
```

**Example 3: Cancellation** — request cancellation of project loading using a standard Python event.

```python
from threading import Event, Timer
from aspose.tasks import LoadOptions, Project

cancellation = Event()
options = LoadOptions()
options.cancellation_token = cancellation

timer = Timer(1.0, cancellation.set)
timer.start()
try:
    project = Project("MyProject.mpp", options)
finally:
    timer.cancel()
```
