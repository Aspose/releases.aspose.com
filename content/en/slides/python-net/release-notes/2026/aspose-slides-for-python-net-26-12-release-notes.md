---
id: "aspose-slides-for-python-net-26-12-release-notes"
slug: "aspose-slides-for-python-net-26-12-release-notes"
linktitle: "Aspose.Slides for Python via .NET 26.12 Release Notes"
title: "Aspose.Slides for Python via .NET 26.12 Release Notes"
weight: 45
description: "Aspose.Slides for Python via .NET 26.12 Release Notes – the latest updates and fixes."
type: "repository"
layout: "release"
family_listing_page_title: "Aspose.Slides for Python via .NET 26.12 Release Notes"
---

{{% alert color="primary" %}}

This page contains release notes for [Aspose.Slides for Python via .NET 26.12](https://pypi.org/project/Aspose.Slides/26.12/)

{{% /alert %}}

## New Features and Enhancements
|**Key**|**Summary**|**Category**|**Related Documentation**|
| :- | :- | :- | :- |
|SLIDESNET-45638|Implement Mail Merge functionality|Feature|<https://reference.aspose.com/slides/python-net/aspose.slides.mail_merge/>|
|SLIDESNET-45558|Embedded Fira Sans Condensed retains ~63 MB per font size in the font cache after dispose|Enhancement|<https://reference.aspose.com/slides/python-net/aspose.slides/fontsmanager/>|

## Other Improvements and Changes
|**Key**|**Summary**|**Category**|**Related Documentation**|
| :- | :- | :- | :- |
|SLIDESPYNET-385|Use Aspose.Slides for .NET 26.12 features|Enhancement|<https://releases.aspose.com/slides/net/release-notes/2026/aspose-slides-for-net-26-12-release-notes/>|
|SLIDESPYNET-382|Investigate cell assignment in MathMatrix|Bug|<https://reference.aspose.com/slides/python-net/aspose.slides.mathtext/mathmatrix/>|

## Public API Changes

### Added New Module: aspose.slides.mail_merge

The new [`aspose.slides.mail_merge`](https://reference.aspose.com/slides/python-net/aspose.slides.mail_merge/) module has been added. It contains the classes that perform mail merge operations: filling placeholders in a template presentation with data.

### Added New Class: MailMergeProcessor

The [`MailMergeProcessor`](https://reference.aspose.com/slides/python-net/aspose.slides.mail_merge/mailmergeprocessor/) class and the [`IMailMergeProcessor`](https://reference.aspose.com/slides/python-net/aspose.slides.mail_merge/imailmergeprocessor/) interface have been added.

The `MailMergeProcessor` class performs mail merge operations by filling placeholders in a template presentation with data. It supports two merge modes: creating a single presentation containing a copy of the template slides for each data set, or creating a separate presentation for each data set.

**Placeholders.** A placeholder is a field name enclosed in double curly braces, for example, `{{title}}`, placed in the text of the template. Placeholders are replaced on slides, including those in grouped shapes and table cells, as well as in speaker notes. Placeholders on layout and master slides are not replaced. Field names are case-insensitive. If a field is not present in a data set, its placeholder remains unchanged. The inserted value inherits the formatting of the first character of the placeholder. Values must not contain placeholder text, as such text may be replaced again with the value of another field.

**Template.** The template presentation is not modified. It must contain at least one slide.

**Data.** Data can be provided programmatically using `MailMergeDataSource` or loaded from a CSV, XLSX, JSON, or XML file or binary stream. The data format is detected based on the content, not the file extension. If the data cannot be recognized as any of the supported formats, `NotImplementedError` is raised. If the data is recognized but does not conform to the format described below, `AsposeSlidesException` is raised. The exception message contains the location of the error in the data. Each supported format must contain at least one data set.

**JSON.** The root object contains the `sets` array. Each set contains a `fields` array, and each field contains the `name` and `value` string properties. The optional `version` property must have the value `"1.0"`. The optional `type` property of a field must have the value `"text"`. Property names are case-sensitive. Unknown properties are ignored. Data is read as UTF-8, or as UTF-16 if the data starts with a byte order mark (BOM).

```json
{
  "version": "1.0",
  "sets": [
    {
      "fields": [
        { "name": "title", "value": "Laptop X1" },
        { "name": "price", "value": "$999" }
      ]
    },
    {
      "fields": [
        { "name": "title", "value": "Tablet S2" },
        { "name": "price", "value": "$499" }
      ]
    }
  ]
}
```

**XML.** The root `template` element contains the `sets` element. Each `set` element contains `field` elements, and each `field` element contains the `name` and `value` elements. An empty `value` element represents an empty string. Element names are case-sensitive. Unknown elements and comments are ignored. The encoding is determined by the XML declaration. Document type definitions (DTDs) are not allowed.

```xml
<?xml version="1.0" encoding="utf-8"?>
<template>
  <sets>
    <set>
      <field><name>title</name><value>Laptop X1</value></field>
      <field><name>price</name><value>$999</value></field>
    </set>
    <set>
      <field><name>title</name><value>Tablet S2</value></field>
      <field><name>price</name><value>$499</value></field>
    </set>
  </sets>
</template>
```

**CSV.** Values are separated by semicolons. The first row contains field names and ends at the first empty field name. Each subsequent row represents a data set. The data ends at the first empty row. Missing values at the end of a row are treated as empty strings. Values beyond the defined field names are ignored. A value containing a semicolon, quotation mark, or line break must be enclosed in quotation marks. Quotation marks within such a value must be escaped by doubling them. Data is read as UTF-8, or as UTF-16 if the data starts with a byte order mark (BOM).

```csv
title;price;description
Laptop X1;$999;"14"" display; 16 GB RAM"
Tablet S2;$499;
```

**XLSX.** Data is read from the first worksheet using the same rules as CSV. The first row contains field names and ends at the first empty cell. Each subsequent row represents a data set, and the data ends at the first empty row. An empty cell is treated as an empty string. Numeric values are converted to text using the invariant culture.

**Errors.** Invalid arguments, such as a template without slides or a data source without data sets, raise `ValueError`. A missing data file raises `FileNotFoundError`. All exceptions raised by the mail merge operation derive from `AsposeSlidesException`.

### Added New Constructor to the Class: MailMergeProcessor

Initializes a new instance of the `MailMergeProcessor` class.

```python
import aspose.slides as slides
from aspose.slides.mail_merge import MailMergeProcessor

mail_merge = MailMergeProcessor()
with slides.Presentation("template.pptx") as template:
    with mail_merge.merge_to_single_presentation(template, "products.json") as result:
        result.save("catalog.pptx", slides.export.SaveFormat.PPTX)
```

### Added New Method: MailMergeProcessor.merge_to_single_presentation(template, source)

Creates a single presentation in which the template slides are repeated for each data set in the data source and filled with the corresponding data.

**Parameters:**
- `template` - The template presentation. It is not modified.
- `source` - The data source (`IMailMergeDataSource`) used to fill the template.

**Returns:** A new presentation containing the template slides once for each data set, in the order in which the data sets appear in the data source. The caller owns the returned presentation and must dispose of it, for example, by using it in a `with` statement.

```python
import aspose.slides as slides
from aspose.slides.mail_merge import MailMergeProcessor, MailMergeDataSource

source = MailMergeDataSource()

laptop = source.add_data_set()
laptop.add_text("title", "Laptop X1")
laptop.add_text("price", "$999")

tablet = source.add_data_set()
tablet.add_text("title", "Tablet S2")
tablet.add_text("price", "$499")

mail_merge = MailMergeProcessor()
with slides.Presentation("template.pptx") as template:
    with mail_merge.merge_to_single_presentation(template, source) as result:
        result.save("catalog.pptx", slides.export.SaveFormat.PPTX)
```

### Added New Method: MailMergeProcessor.merge_to_single_presentation(template, data)

Reads data from a binary stream and creates a single presentation in which the template slides are repeated for each data set and filled with the corresponding data. The supported data formats are described in `MailMergeProcessor`.

**Parameters:**
- `template` - The template presentation. It is not modified.
- `data` - A binary stream (a file opened in `"rb"` mode, `io.BytesIO`, and so on) containing CSV, XLSX, JSON, or XML data. Data is read from the stream's current position. Streams that do not support seeking are also supported. The stream is not closed.

**Returns:** A new presentation containing the template slides once for each data set, in the order in which the data sets appear in the data source. The caller owns the returned presentation and must dispose of it.

```python
import aspose.slides as slides
from aspose.slides.mail_merge import MailMergeProcessor

mail_merge = MailMergeProcessor()
with open("products.xml", "rb") as data, slides.Presentation("template.pptx") as template:
    with mail_merge.merge_to_single_presentation(template, data) as result:
        result.save("catalog.pptx", slides.export.SaveFormat.PPTX)
```

### Added New Method: MailMergeProcessor.merge_to_single_presentation(template, data_path)

Reads data from a file and creates a single presentation in which the template slides are repeated for each data set and filled with the corresponding data. The supported data formats are described in `MailMergeProcessor`.

**Parameters:**
- `template` - The template presentation. It is not modified.
- `data_path` - The path (`str`) to a CSV, XLSX, JSON, or XML file. The data format is detected based on the file content, not its extension.

**Returns:** A new presentation containing the template slides once for each data set, in the order in which the data sets appear in the data source. The caller owns the returned presentation and must dispose of it.

```python
import aspose.slides as slides
from aspose.slides.mail_merge import MailMergeProcessor

mail_merge = MailMergeProcessor()
with slides.Presentation("template.pptx") as template:
    with mail_merge.merge_to_single_presentation(template, "products.json") as result:
        result.save("catalog.pptx", slides.export.SaveFormat.PPTX)
```

### Added New Method: MailMergeProcessor.merge_to_multiple_presentations(template, source, handler)

Creates a separate presentation for each data set in the data source, fills it with the corresponding data, and passes it to the specified handler. See `MailMergedPresentationHandler` for the handler's usage and lifetime requirements.

**Parameters:**
- `template` - The template presentation. It is not modified.
- `source` - The data source (`IMailMergeDataSource`) used to fill the template.
- `handler` - A function that receives each created presentation, for example, to save it. The presentation is disposed of after the handler returns.

```python
import aspose.slides as slides
from aspose.slides.mail_merge import MailMergeProcessor, MailMergeDataSource

source = MailMergeDataSource()
source.add_data_set().add_text("title", "Laptop X1")
source.add_data_set().add_text("title", "Tablet S2")

def save_presentation(presentation, args):
    presentation.save(args.data_set.get_text("title") + ".pptx", slides.export.SaveFormat.PPTX)

mail_merge = MailMergeProcessor()
with slides.Presentation("template.pptx") as template:
    mail_merge.merge_to_multiple_presentations(template, source, save_presentation)
```

### Added New Method: MailMergeProcessor.merge_to_multiple_presentations(template, data, handler)

Reads data from a binary stream, creates a separate presentation for each data set, fills it with the corresponding data, and passes it to the specified handler. The supported data formats are described in `MailMergeProcessor`. See `MailMergedPresentationHandler` for the handler's usage and lifetime requirements.

**Parameters:**
- `template` - The template presentation. It is not modified.
- `data` - A binary stream containing CSV, XLSX, JSON, or XML data. Data is read from the stream's current position. Streams that do not support seeking are also supported. The stream is not closed.
- `handler` - A function that receives each created presentation, for example, to save it. The presentation is disposed of after the handler returns.

```python
import aspose.slides as slides
from aspose.slides.mail_merge import MailMergeProcessor

mail_merge = MailMergeProcessor()
with open("products.xlsx", "rb") as data, slides.Presentation("template.pptx") as template:
    mail_merge.merge_to_multiple_presentations(
        template, data,
        lambda presentation, args: presentation.save(
            "product_{}.pptx".format(args.index + 1), slides.export.SaveFormat.PPTX))
```

### Added New Method: MailMergeProcessor.merge_to_multiple_presentations(template, data_path, handler)

Reads data from a file, creates a separate presentation for each data set, fills it with the corresponding data, and passes it to the specified handler. The supported data formats are described in `MailMergeProcessor`. See `MailMergedPresentationHandler` for the handler's usage and lifetime requirements.

**Parameters:**
- `template` - The template presentation. It is not modified.
- `data_path` - The path (`str`) to a CSV, XLSX, JSON, or XML file. The data format is detected based on the file content, not its extension.
- `handler` - A function that receives each created presentation, for example, to save it. The presentation is disposed of after the handler returns.

```python
import aspose.slides as slides
from aspose.slides.mail_merge import MailMergeProcessor

def save_presentation(presentation, args):
    presentation.save("product_{}.pptx".format(args.index + 1), slides.export.SaveFormat.PPTX)

mail_merge = MailMergeProcessor()
with slides.Presentation("template.pptx") as template:
    mail_merge.merge_to_multiple_presentations(template, "products.csv", save_presentation)
```

### Added New Delegate: MailMergedPresentationHandler

Represents a function that receives each presentation created by `merge_to_multiple_presentations`. Any Python function, lambda, or other callable that takes two arguments can be passed as the handler; there is no need to create a `MailMergedPresentationHandler` object. Type stubs describe the handler as `Callable[[IPresentation, IMailMergedPresentationArgs], None]`.

The handler is called once for each data set, after the corresponding presentation has been filled with data.

The presentation is owned by the mail merge operation and is disposed of as soon as the handler returns. Save the presentation or copy any required data within the handler. Do not keep a reference to the presentation after the handler returns, and do not dispose of it yourself.

The handler is called on the calling thread, one presentation at a time, in the order of the data sets in the data source. Only one created presentation is kept in memory at a time.

If the handler raises an exception, the mail merge operation stops and the exception is propagated to the caller unchanged: for example, a `ValueError` raised in the handler reaches the caller as the same `ValueError`. Presentations already passed to the handler are not affected, and the remaining data sets are not processed.

**Parameters:**
- `presentation` - The presentation created from the template and filled with the data from the current data set.
- `args` - Information about the created presentation (`IMailMergedPresentationArgs`), including its index and the data set used to create it.

```python
import os
import aspose.slides as slides
from aspose.slides.mail_merge import MailMergeProcessor

output_folder = "output"
os.makedirs(output_folder, exist_ok=True)

def save_presentation(presentation, args):
    path = os.path.join(output_folder, "product_{}.pptx".format(args.index + 1))
    presentation.save(path, slides.export.SaveFormat.PPTX)

mail_merge = MailMergeProcessor()
with slides.Presentation("template.pptx") as template:
    mail_merge.merge_to_multiple_presentations(template, "products.json", save_presentation)
```

### Added New Class: MailMergedPresentationArgs

The [`MailMergedPresentationArgs`](https://reference.aspose.com/slides/python-net/aspose.slides.mail_merge/mailmergedpresentationargs/) class and the [`IMailMergedPresentationArgs`](https://reference.aspose.com/slides/python-net/aspose.slides.mail_merge/imailmergedpresentationargs/) interface have been added.

Provides information about a presentation created by `merge_to_multiple_presentations` and passed to the handler.

Use this object to distinguish between the created presentations, for example, to assign each saved file a unique name based on its position or data.

Instances are created by the mail merge operation and passed to the handler as its second argument.

```python
import aspose.slides as slides
from aspose.slides.mail_merge import MailMergeProcessor

def save_presentation(presentation, args):
    file_name = "{}_{}.pptx".format(args.index + 1, args.data_set.get_text("title"))
    presentation.save(file_name, slides.export.SaveFormat.PPTX)

mail_merge = MailMergeProcessor()
with slides.Presentation("template.pptx") as template:
    mail_merge.merge_to_multiple_presentations(template, "products.json", save_presentation)
```

### Added New Property: MailMergedPresentationArgs.index

Gets the zero-based index of the data set used to create the presentation. The index corresponds to the data set's position in the data source and the order in which the presentations are created. Read-only `int`.

```python
import aspose.slides as slides
from aspose.slides.mail_merge import MailMergeProcessor

def save_presentation(presentation, args):
    presentation.save("product_{}.pptx".format(args.index + 1), slides.export.SaveFormat.PPTX)

mail_merge = MailMergeProcessor()
with slides.Presentation("template.pptx") as template:
    mail_merge.merge_to_multiple_presentations(template, "products.csv", save_presentation)
```

### Added New Property: MailMergedPresentationArgs.data_set

Gets the data set (`IMailMergeDataSet`) used to fill the presentation. Read-only.

The presentation is already filled when the handler is called, so changes made to the data set at this point do not affect the presentation. When data is read from a file or stream, the data set contains the values parsed from that source.

```python
import aspose.slides as slides
from aspose.slides.mail_merge import MailMergeProcessor

def save_presentation(presentation, args):
    title = args.data_set.get_text("title")
    file_name = title if title is not None else "product_{}".format(args.index + 1)
    presentation.save(file_name + ".pptx", slides.export.SaveFormat.PPTX)

mail_merge = MailMergeProcessor()
with slides.Presentation("template.pptx") as template:
    mail_merge.merge_to_multiple_presentations(template, "products.xlsx", save_presentation)
```

### Added New Class: MailMergeDataSource

The [`MailMergeDataSource`](https://reference.aspose.com/slides/python-net/aspose.slides.mail_merge/mailmergedatasource/) class and the [`IMailMergeDataSource`](https://reference.aspose.com/slides/python-net/aspose.slides.mail_merge/imailmergedatasource/) interface have been added.

Represents the data source for a mail merge operation: an ordered collection of data sets, each of which is used to fill one copy of the template.

The order of the data sets determines the order of the results: the order of the slide groups in `merge_to_single_presentation(template, source)` and the order in which presentations are passed to the handler in `merge_to_multiple_presentations(template, source, handler)`.

Use this class to build the data source programmatically. To merge data from a CSV, XLSX, JSON, or XML file, pass the file path or a binary stream to `MailMergeProcessor` instead.

```python
import aspose.slides as slides
from aspose.slides.mail_merge import MailMergeProcessor, MailMergeDataSource

titles = ["Laptop X1", "Tablet S2", "Phone P3"]

source = MailMergeDataSource()
for title in titles:
    source.add_data_set().add_text("title", title)

mail_merge = MailMergeProcessor()
with slides.Presentation("template.pptx") as template:
    with mail_merge.merge_to_single_presentation(template, source) as result:
        result.save("catalog.pptx", slides.export.SaveFormat.PPTX)
```

### Added New Constructor to the Class: MailMergeDataSource

Initializes a new empty instance of the `MailMergeDataSource` class. Use `add_data_set()` to add data sets to the data source.

```python
import aspose.slides as slides
from aspose.slides.mail_merge import MailMergeProcessor, MailMergeDataSource

source = MailMergeDataSource()
source.add_data_set().add_text("title", "Laptop X1")

mail_merge = MailMergeProcessor()
with slides.Presentation("template.pptx") as template:
    with mail_merge.merge_to_single_presentation(template, source) as result:
        result.save("catalog.pptx", slides.export.SaveFormat.PPTX)
```

### Added New Property: MailMergeDataSource.count

Gets the number of data sets in the data source. Read-only `int`.

```python
import aspose.slides as slides
from aspose.slides.mail_merge import MailMergeProcessor, MailMergeDataSource

source = MailMergeDataSource()
source.add_data_set().add_text("title", "Laptop X1")
source.add_data_set().add_text("title", "Tablet S2")

print("Presentations to create:", source.count)

def save_presentation(presentation, args):
    presentation.save("product_{}.pptx".format(args.index + 1), slides.export.SaveFormat.PPTX)

mail_merge = MailMergeProcessor()
with slides.Presentation("template.pptx") as template:
    mail_merge.merge_to_multiple_presentations(template, source, save_presentation)
```

### Added New Indexer: MailMergeDataSource[index]

Gets the data set at the specified index.

**Parameters:**
- `index` - The zero-based index of the data set.

**Returns:** The data set (`IMailMergeDataSet`) at the specified index.

```python
import aspose.slides as slides
from aspose.slides.mail_merge import MailMergeProcessor, MailMergeDataSource

source = MailMergeDataSource()
source.add_data_set().add_text("title", "Laptop X1")
source.add_data_set().add_text("title", "Tablet S2")

print(source[1].get_text("title"))

mail_merge = MailMergeProcessor()
with slides.Presentation("template.pptx") as template:
    with mail_merge.merge_to_single_presentation(template, source) as result:
        result.save("catalog.pptx", slides.export.SaveFormat.PPTX)
```

### Added New Method: MailMergeDataSource.add_data_set()

Creates a new empty data set and adds it to the end of the data source.

**Returns:** The created data set (`IMailMergeDataSet`), which can be used to add field values.

```python
import aspose.slides as slides
from aspose.slides.mail_merge import MailMergeProcessor, MailMergeDataSource

source = MailMergeDataSource()

laptop = source.add_data_set()
laptop.add_text("title", "Laptop X1")
laptop.add_text("price", "$999")

mail_merge = MailMergeProcessor()
with slides.Presentation("template.pptx") as template:
    with mail_merge.merge_to_single_presentation(template, source) as result:
        result.save("laptop.pptx", slides.export.SaveFormat.PPTX)
```

### Added New Class: MailMergeDataSet

The [`MailMergeDataSet`](https://reference.aspose.com/slides/python-net/aspose.slides.mail_merge/mailmergedataset/) class and the [`IMailMergeDataSet`](https://reference.aspose.com/slides/python-net/aspose.slides.mail_merge/imailmergedataset/) interface have been added.

Represents a single data set in a mail merge operation: a collection of named text values used to fill the placeholders in one copy of the template. Depending on the merge mode, each data set produces either a separate presentation or a group of slides in a single presentation.

A placeholder in the template is specified by a field name enclosed in double curly braces, for example, `{{title}}`. Field names are case-insensitive, so the placeholders `{{title}}` and `{{Title}}` are filled with the value of the same field.

If a field is not present in the data set, its placeholder remains unchanged. A field with an empty value replaces its placeholder with an empty string.

Instances are created by `MailMergeDataSource.add_data_set()`.

```python
import aspose.slides as slides
from aspose.slides.mail_merge import MailMergeProcessor, MailMergeDataSource

source = MailMergeDataSource()

laptop = source.add_data_set()
laptop.add_text("title", "Laptop X1")
laptop.add_text("price", "$999")

tablet = source.add_data_set()
tablet.add_text("title", "Tablet S2")
tablet.add_text("price", "$499")

mail_merge = MailMergeProcessor()
with slides.Presentation("template.pptx") as template:
    with mail_merge.merge_to_single_presentation(template, source) as result:
        result.save("catalog.pptx", slides.export.SaveFormat.PPTX)
```

### Added New Method: MailMergeDataSet.add_text(field_name, text)

Adds a text field to the data set. The specified value replaces every occurrence of the corresponding placeholder, `{{field_name}}`, on the slides and in the speaker notes of the template.

**Parameters:**
- `field_name` - The field name as it appears in the template placeholder, without the curly braces. The name is case-insensitive.
- `text` - The text used to replace the placeholder. An empty string removes the placeholder from the text. The inserted text inherits the formatting of the first character of the placeholder.

```python
import aspose.slides as slides
from aspose.slides.mail_merge import MailMergeProcessor, MailMergeDataSource

source = MailMergeDataSource()

data_set = source.add_data_set()
data_set.add_text("title", "Laptop X1")
data_set.add_text("subtitle", "")

mail_merge = MailMergeProcessor()
with slides.Presentation("template.pptx") as template:
    with mail_merge.merge_to_single_presentation(template, source) as result:
        result.save("laptop.pptx", slides.export.SaveFormat.PPTX)
```

### Added New Method: MailMergeDataSet.get_text(field_name)

Gets the value of a text field in the data set.

**Parameters:**
- `field_name` - The name of the field. The name is case-insensitive.

**Returns:** The value of the specified field, or `None` if the data set does not contain a text field with the specified name or if `field_name` is `None`.

```python
import aspose.slides as slides
from aspose.slides.mail_merge import MailMergeProcessor

def save_presentation(presentation, args):
    title = args.data_set.get_text("title")
    file_name = title if title else "product_{}".format(args.index + 1)
    presentation.save(file_name + ".pptx", slides.export.SaveFormat.PPTX)

mail_merge = MailMergeProcessor()
with slides.Presentation("template.pptx") as template:
    mail_merge.merge_to_multiple_presentations(template, "products.json", save_presentation)
```
