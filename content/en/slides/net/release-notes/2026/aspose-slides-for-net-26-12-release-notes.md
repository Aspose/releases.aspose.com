---
id: "aspose-slides-for-net-26-12-release-notes"
slug: "aspose-slides-for-net-26-12-release-notes"
linktitle: "Aspose.Slides for .NET 26.12 Release Notes"
title: "Aspose.Slides for .NET 26.12 Release Notes"
weight: 5
description: "Aspose.Slides for .NET 26.12 Release Notes – the latest updates and fixes."
type: "repository"
layout: "release"
family_listing_page_title: "Aspose.Slides for .NET 26.12 Release Notes"
---

{{% alert color="primary" %}}

This page contains release notes for [ Aspose.Slides for .NET 26.12](https://www.nuget.org/packages/Aspose.Slides.NET/).

{{% /alert %}}

## New Features and Improvements
|**Key**|**Summary**|**Category**|**Related Documentation**|
| :- | :- | :- | :- |
|SLIDESNET-45638|Implement Mail Merge functionality in Aspose.Slides for .NET|Feature|<https://docs.aspose.com/slides/net/mail-merge/>|
|SLIDESNET-45507|Wrong text alignment & whitespace style in html5 conversion|Bug||
|SLIDESNET-45558|Embedded Fira Sans Condensed retains ~63 MB per font size in the font cache after dispose|Enhancement|<https://docs.aspose.com/slides/net/embedded-font/>|
|SLIDESNET-45608|PDF export draws the underline of a multi-word hyperlinked run incorrectly|Bug|<https://docs.aspose.com/slides/net/convert-powerpoint-to-pdf/>|
|SLIDESNET-45620|PPTX to PDF: SmartArt hyperlinks are note exported in PDF correctly|Bug|<https://docs.aspose.com/slides/net/convert-powerpoint-to-pdf/>|
|SLIDESNET-45619|Unable to open a PowerPoint presentation when docMetadata\LabelInfo.xml is 0 size|Bug|<https://docs.aspose.com/slides/net/sensitivity-labels/>|
|SLIDESNET-45630|IParagraph.GetRect() returns incorrect bounds for paragraphs in an animated text shape|Bug|<https://docs.aspose.com/slides/net/paragraph/>|
|SLIDESNET-45635|FontsManager.GetSubstitutions() returns an empty collection on macOS/Linux|Bug||

## Public API Changes

### Added New Class: MailMergeProcessor

The `Aspose.Slides.MailMerge.MailMergeProcessor` class and the `Aspose.Slides.MailMerge.IMailMergeProcessor` interface have been added.

The `MailMergeProcessor` class performs mail merge operations by filling placeholders in a template presentation with data. It supports two merge modes: creating a single presentation containing a copy of the template slides for each data set, or creating a separate presentation for each data set.

**Placeholders.** A placeholder is a field name enclosed in double curly braces, for example, `{{title}}`, placed in the text of the template. Placeholders are replaced on slides, including those in grouped shapes and table cells, as well as in speaker notes. Placeholders on layout and master slides are not replaced. Field names are case-insensitive. If a field is not present in a data set, its placeholder remains unchanged. The inserted value inherits the formatting of the first character of the placeholder. Values must not contain placeholder text, as such text may be replaced again with the value of another field.

**Template.** The template presentation is not modified. It must contain at least one slide.

**Data.** Data can be provided programmatically using `IMailMergeDataSource` or loaded from a CSV, XLSX, JSON, or XML file or stream. The data format is detected based on the content, not the file extension. If the data cannot be recognized as any of the supported formats, a `NotSupportedException` is thrown. If the data is recognized but does not conform to the format described below, an `InvalidDataException` is thrown. The exception message contains the location of the error in the data. Each supported format must contain at least one data set.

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

### Added New Constructor to the Class: MailMergeProcessor

Initializes a new instance of the `MailMergeProcessor` class.

```csharp
MailMergeProcessor mailMerge = new MailMergeProcessor();
using (Presentation template = new Presentation("template.pptx"))
using (IPresentation result = mailMerge.MergeToSinglePresentation(template, "products.json"))
{
    result.Save("catalog.pptx", SaveFormat.Pptx);
}
```

### Added New Method: MailMergeProcessor.MergeToSinglePresentation(IPresentation, IMailMergeDataSource)

Creates a single presentation in which the template slides are repeated for each data set in the data source and filled with the corresponding data.

**Parameters:**
- `template` - The template presentation. It is not modified.
- `source` - The data source used to fill the template.

**Returns:** A new presentation containing the template slides once for each data set, in the order in which the data sets appear in the data source. The caller owns the returned presentation and must dispose of it.

```csharp
MailMergeDataSource source = new MailMergeDataSource();

IMailMergeDataSet laptop = source.AddDataSet();
laptop.AddText("title", "Laptop X1");
laptop.AddText("price", "$999");

IMailMergeDataSet tablet = source.AddDataSet();
tablet.AddText("title", "Tablet S2");
tablet.AddText("price", "$499");

MailMergeProcessor mailMerge = new MailMergeProcessor();
using (Presentation template = new Presentation("template.pptx"))
using (IPresentation result = mailMerge.MergeToSinglePresentation(template, source))
{
    result.Save("catalog.pptx", SaveFormat.Pptx);
}
```

### Added New Method: MailMergeProcessor.MergeToSinglePresentation(IPresentation, Stream)

Reads data from a stream and creates a single presentation in which the template slides are repeated for each data set and filled with the corresponding data. The supported data formats are described in `IMailMergeProcessor`.

**Parameters:**
- `template` - The template presentation. It is not modified.
- `data` - A stream containing CSV, XLSX, JSON, or XML data. Data is read from the stream's current position. Streams that do not support seeking are also supported. The stream is not closed.

**Returns:** A new presentation containing the template slides once for each data set, in the order in which the data sets appear in the data source. The caller owns the returned presentation and must dispose of it.

```csharp
MailMergeProcessor mailMerge = new MailMergeProcessor();
using (Stream data = File.OpenRead("products.xml"))
using (Presentation template = new Presentation("template.pptx"))
using (IPresentation result = mailMerge.MergeToSinglePresentation(template, data))
{
    result.Save("catalog.pptx", SaveFormat.Pptx);
}
```

### Added New Method: MailMergeProcessor.MergeToSinglePresentation(IPresentation, string)

Reads data from a file and creates a single presentation in which the template slides are repeated for each data set and filled with the corresponding data. The supported data formats are described in `IMailMergeProcessor`.

**Parameters:**
- `template` - The template presentation. It is not modified.
- `dataPath` - The path to a CSV, XLSX, JSON, or XML file. The data format is detected based on the file content, not its extension.

**Returns:** A new presentation containing the template slides once for each data set, in the order in which the data sets appear in the data source. The caller owns the returned presentation and must dispose of it.

```csharp
MailMergeProcessor mailMerge = new MailMergeProcessor();
using (Presentation template = new Presentation("template.pptx"))
using (IPresentation result = mailMerge.MergeToSinglePresentation(template, "products.json"))
{
    result.Save("catalog.pptx", SaveFormat.Pptx);
}
```

### Added New Method: MailMergeProcessor.MergeToMultiplePresentations(IPresentation, IMailMergeDataSource, MailMergedPresentationHandler)

Creates a separate presentation for each data set in the data source, fills it with the corresponding data, and passes it to the specified handler. See `MailMergedPresentationHandler` for the handler's usage and lifetime requirements.

**Parameters:**
- `template` - The template presentation. It is not modified.
- `source` - The data source used to fill the template.
- `handler` - The method that receives each created presentation, for example, to save it. The presentation is disposed of after the handler returns.

```csharp
MailMergeDataSource source = new MailMergeDataSource();
source.AddDataSet().AddText("title", "Laptop X1");
source.AddDataSet().AddText("title", "Tablet S2");

MailMergeProcessor mailMerge = new MailMergeProcessor();
using (Presentation template = new Presentation("template.pptx"))
{
    mailMerge.MergeToMultiplePresentations(template, source, (presentation, args) =>
    {
        presentation.Save(args.DataSet.GetText("title") + ".pptx", SaveFormat.Pptx);
    });
}
```

### Added New Method: MailMergeProcessor.MergeToMultiplePresentations(IPresentation, Stream, MailMergedPresentationHandler)

Reads data from a stream, creates a separate presentation for each data set, fills it with the corresponding data, and passes it to the specified handler. The supported data formats are described in `IMailMergeProcessor`. See `MailMergedPresentationHandler` for the handler's usage and lifetime requirements.

**Parameters:**
- `template` - The template presentation. It is not modified.
- `data` - A stream containing CSV, XLSX, JSON, or XML data. Data is read from the stream's current position. Streams that do not support seeking are also supported. The stream is not closed.
- `handler` - The method that receives each created presentation, for example, to save it. The presentation is disposed of after the handler returns.

```csharp
MailMergeProcessor mailMerge = new MailMergeProcessor();
using (Stream data = File.OpenRead("products.xlsx"))
using (Presentation template = new Presentation("template.pptx"))
{
    mailMerge.MergeToMultiplePresentations(template, data, (presentation, args) =>
    {
        presentation.Save("product_" + (args.Index + 1) + ".pptx", SaveFormat.Pptx);
    });
}
```

### Added New Method: MailMergeProcessor.MergeToMultiplePresentations(IPresentation, string, MailMergedPresentationHandler)

Reads data from a file, creates a separate presentation for each data set, fills it with the corresponding data, and passes it to the specified handler. The supported data formats are described in `IMailMergeProcessor`. See `MailMergedPresentationHandler` for the handler's usage and lifetime requirements.

**Parameters:**
- `template` - The template presentation. It is not modified.
- `dataPath` - The path to a CSV, XLSX, JSON, or XML file. The data format is detected based on the file content, not its extension.
- `handler` - The method that receives each created presentation, for example, to save it. The presentation is disposed of after the handler returns.

```csharp
MailMergeProcessor mailMerge = new MailMergeProcessor();
using (Presentation template = new Presentation("template.pptx"))
{
    mailMerge.MergeToMultiplePresentations(template, "products.csv", (presentation, args) =>
    {
        presentation.Save("product_" + (args.Index + 1) + ".pptx", SaveFormat.Pptx);
    });
}
```

### Added New Delegate: MailMergedPresentationHandler

Represents a method that receives each presentation created by `IMailMergeProcessor.MergeToMultiplePresentations`. The handler is called once for each data set, after the corresponding presentation has been filled with data.

The presentation is owned by the mail merge operation and is disposed of as soon as the handler returns. Save the presentation or copy any required data within the handler. Do not retain a reference to the presentation after the handler returns or dispose of it manually.

The handler is invoked on the calling thread, one presentation at a time, in the order of the data sets in the data source. Only one created presentation is kept in memory at a time.

If the handler throws an exception, the mail merge operation stops and the exception is propagated to the caller unchanged. Presentations already passed to the handler are not affected, and the remaining data sets are not processed.

**Parameters:**
- `presentation` - The presentation created from the template and filled with the data from the current data set.
- `args` - Information about the created presentation, including its index and the data set used to create it.

```csharp
string outputFolder = "output";
Directory.CreateDirectory(outputFolder);

MailMergeProcessor mailMerge = new MailMergeProcessor();
using (Presentation template = new Presentation("template.pptx"))
{
    mailMerge.MergeToMultiplePresentations(template, "products.json", (presentation, args) =>
    {
        string path = Path.Combine(outputFolder, "product_" + (args.Index + 1) + ".pptx");
        presentation.Save(path, SaveFormat.Pptx);
    });
}
```

### Added New Class: MailMergedPresentationArgs

The `Aspose.Slides.MailMerge.MailMergedPresentationArgs` class and the `Aspose.Slides.MailMerge.IMailMergedPresentationArgs` interface have been added.

Provides information about a presentation created by `IMailMergeProcessor.MergeToMultiplePresentations` and passed to the `MailMergedPresentationHandler`.

Use this object to distinguish between the created presentations, for example, to assign each saved file a unique name based on its position or data.

Instances are created by the mail merge operation and passed to the `MailMergedPresentationHandler`.

```csharp
MailMergeProcessor mailMerge = new MailMergeProcessor();
using (Presentation template = new Presentation("template.pptx"))
{
    mailMerge.MergeToMultiplePresentations(template, "products.json", (presentation, args) =>
    {
        string fileName = (args.Index + 1) + "_" + args.DataSet.GetText("title") + ".pptx";
        presentation.Save(fileName, SaveFormat.Pptx);
    });
}
```

### Added New Property: MailMergedPresentationArgs.Index

Gets the zero-based index of the data set used to create the presentation. The index corresponds to the data set's position in the data source and the order in which the presentations are created.

```csharp
MailMergeProcessor mailMerge = new MailMergeProcessor();
using (Presentation template = new Presentation("template.pptx"))
{
    mailMerge.MergeToMultiplePresentations(template, "products.csv", (presentation, args) =>
    {
        presentation.Save("product_" + (args.Index + 1) + ".pptx", SaveFormat.Pptx);
    });
}
```

### Added New Property: MailMergedPresentationArgs.DataSet

Gets the data set used to fill the presentation.

The presentation is already filled when the handler is invoked, so changes made to the data set at this point do not affect the presentation. When data is read from a file or stream, the data set contains the values parsed from that source.

```csharp
MailMergeProcessor mailMerge = new MailMergeProcessor();
using (Presentation template = new Presentation("template.pptx"))
{
    mailMerge.MergeToMultiplePresentations(template, "products.xlsx", (presentation, args) =>
    {
        string title = args.DataSet.GetText("title");
        string fileName = title != null ? title : "product_" + (args.Index + 1);
        presentation.Save(fileName + ".pptx", SaveFormat.Pptx);
    });
}
```

### Added New Class: MailMergeDataSource

The `Aspose.Slides.MailMerge.MailMergeDataSource` class and the `Aspose.Slides.MailMerge.IMailMergeDataSource` interface have been added.

Represents the data source for a mail merge operation: an ordered collection of data sets, each of which is used to fill one copy of the template.

The order of the data sets determines the order of the results: the order of the slide groups in `IMailMergeProcessor.MergeToSinglePresentation(IPresentation, IMailMergeDataSource)` and the order in which presentations are passed to the handler in `IMailMergeProcessor.MergeToMultiplePresentations(IPresentation, IMailMergeDataSource, MailMergedPresentationHandler)`.

Use this class to build the data source programmatically. To merge data from a CSV, XLSX, JSON, or XML file, pass the file path or a stream to `IMailMergeProcessor` instead.

```csharp
string[] titles = { "Laptop X1", "Tablet S2", "Phone P3" };

MailMergeDataSource source = new MailMergeDataSource();
foreach (string title in titles)
    source.AddDataSet().AddText("title", title);

MailMergeProcessor mailMerge = new MailMergeProcessor();
using (Presentation template = new Presentation("template.pptx"))
using (IPresentation result = mailMerge.MergeToSinglePresentation(template, source))
{
    result.Save("catalog.pptx", SaveFormat.Pptx);
}
```

### Added New Constructor to the Class: MailMergeDataSource

Initializes a new empty instance of the `MailMergeDataSource` class. Use `AddDataSet` to add data sets to the data source.

```csharp
MailMergeDataSource source = new MailMergeDataSource();
source.AddDataSet().AddText("title", "Laptop X1");

MailMergeProcessor mailMerge = new MailMergeProcessor();
using (Presentation template = new Presentation("template.pptx"))
using (IPresentation result = mailMerge.MergeToSinglePresentation(template, source))
{
    result.Save("catalog.pptx", SaveFormat.Pptx);
}
```

### Added New Property: MailMergeDataSource.Count

Gets the number of data sets in the data source.

```csharp
MailMergeDataSource source = new MailMergeDataSource();
source.AddDataSet().AddText("title", "Laptop X1");
source.AddDataSet().AddText("title", "Tablet S2");

Console.WriteLine("Presentations to create: " + source.Count);

MailMergeProcessor mailMerge = new MailMergeProcessor();
using (Presentation template = new Presentation("template.pptx"))
{
    mailMerge.MergeToMultiplePresentations(template, source, (presentation, args) =>
    {
        presentation.Save("product_" + (args.Index + 1) + ".pptx", SaveFormat.Pptx);
    });
}
```

### Added New Property: MailMergeDataSource.Item(int)

Gets the data set at the specified index.

**Parameters:**
- `index` - The zero-based index of the data set.

**Returns:** The data set at the specified index.

```csharp
MailMergeDataSource source = new MailMergeDataSource();
source.AddDataSet().AddText("title", "Laptop X1");
source.AddDataSet().AddText("title", "Tablet S2");

Console.WriteLine(source[1].GetText("title"));

MailMergeProcessor mailMerge = new MailMergeProcessor();
using (Presentation template = new Presentation("template.pptx"))
using (IPresentation result = mailMerge.MergeToSinglePresentation(template, source))
{
    result.Save("catalog.pptx", SaveFormat.Pptx);
}
```

### Added New Method: MailMergeDataSource.AddDataSet()

Creates a new empty data set and adds it to the end of the data source.

**Returns:** The created data set, which can be used to add field values.

```csharp
MailMergeDataSource source = new MailMergeDataSource();

IMailMergeDataSet laptop = source.AddDataSet();
laptop.AddText("title", "Laptop X1");
laptop.AddText("price", "$999");

MailMergeProcessor mailMerge = new MailMergeProcessor();
using (Presentation template = new Presentation("template.pptx"))
using (IPresentation result = mailMerge.MergeToSinglePresentation(template, source))
{
    result.Save("laptop.pptx", SaveFormat.Pptx);
}
```

### Added New Class: MailMergeDataSet

The `Aspose.Slides.MailMerge.MailMergeDataSet` class and the `Aspose.Slides.MailMerge.IMailMergeDataSet` interface have been added.

Represents a single data set in a mail merge operation: a collection of named text values used to fill the placeholders in one copy of the template. Depending on the merge mode, each data set produces either a separate presentation or a group of slides in a single presentation.

A placeholder in the template is specified by a field name enclosed in double curly braces, for example, `{{title}}`. Field names are case-insensitive, so the placeholders `{{title}}` and `{{Title}}` are filled with the value of the same field.

If a field is not present in the data set, its placeholder remains unchanged. A field with an empty value replaces its placeholder with an empty string.

Instances are created by `IMailMergeDataSource.AddDataSet`.

```csharp
MailMergeDataSource source = new MailMergeDataSource();

IMailMergeDataSet laptop = source.AddDataSet();
laptop.AddText("title", "Laptop X1");
laptop.AddText("price", "$999");

IMailMergeDataSet tablet = source.AddDataSet();
tablet.AddText("title", "Tablet S2");
tablet.AddText("price", "$499");

MailMergeProcessor mailMerge = new MailMergeProcessor();
using (Presentation template = new Presentation("template.pptx"))
using (IPresentation result = mailMerge.MergeToSinglePresentation(template, source))
{
    result.Save("catalog.pptx", SaveFormat.Pptx);
}
```

### Added New Method: MailMergeDataSet.AddText(string, string)

Adds a text field to the data set. The specified value replaces every occurrence of the corresponding placeholder, `{{fieldName}}`, on the slides and in the speaker notes of the template.

**Parameters:**
- `fieldName` - The field name as it appears in the template placeholder, without the curly braces. The name is case-insensitive.
- `text` - The text used to replace the placeholder. An empty string removes the placeholder from the text. The inserted text inherits the formatting of the first character of the placeholder.

```csharp
MailMergeDataSource source = new MailMergeDataSource();

IMailMergeDataSet dataSet = source.AddDataSet();
dataSet.AddText("title", "Laptop X1");
dataSet.AddText("subtitle", string.Empty);

MailMergeProcessor mailMerge = new MailMergeProcessor();
using (Presentation template = new Presentation("template.pptx"))
using (IPresentation result = mailMerge.MergeToSinglePresentation(template, source))
{
    result.Save("laptop.pptx", SaveFormat.Pptx);
}
```

### Added New Method: MailMergeDataSet.GetText(string)

Gets the value of a text field in the data set.

**Parameters:**
- `fieldName` - The name of the field. The name is case-insensitive.

**Returns:** The value of the specified field, or `null` if the data set does not contain a text field with the specified name or if `fieldName` is `null`.

```csharp
MailMergeProcessor mailMerge = new MailMergeProcessor();
using (Presentation template = new Presentation("template.pptx"))
{
    mailMerge.MergeToMultiplePresentations(template, "products.json", (presentation, args) =>
    {
        string title = args.DataSet.GetText("title");
        string fileName = !string.IsNullOrEmpty(title) ? title : "product_" + (args.Index + 1);
        presentation.Save(fileName + ".pptx", SaveFormat.Pptx);
    });
}
```