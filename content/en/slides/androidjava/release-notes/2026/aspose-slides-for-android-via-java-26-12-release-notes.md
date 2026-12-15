---
id: "aspose-slides-for-android-via-java-26-12-release-notes"
slug: "aspose-slides-for-android-via-java-26-12-release-notes"
linktitle: "Aspose.Slides for Android via Java 26.12 Release Notes"
title: "Aspose.Slides for Android via Java 26.12 Release Notes"
weight: 10
description: "Aspose.Slides for Android via Java 26.12 Release Notes – the latest updates and fixes."
type: "repository"
layout: "release"
family_listing_page_title: "Aspose.Slides for Android via Java 26.12 Release Notes"
---

{{% alert color="primary" %}} 

This page contains release notes for [Aspose.Slides for Android via Java 26.12](https://releases.aspose.com/java/repo/com/aspose/aspose-slides/26.12/)

{{% /alert %}} 

|**Key**|**Summary**|**Category**|
| :- | :- | :- |
|SLIDESANDROID-524|[Use Aspose.Slides for Java 26.12 features](/slides/java/release-notes/2026/aspose-slides-for-java-26-12-release-notes/)|Enhancement|


## Public API Changes ##

### Added New Class: MailMergeProcessor

The `MailMergeProcessor` class and the `IMailMergeProcessor` interface have been added.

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

```java
MailMergeProcessor mailMerge = new MailMergeProcessor();
Presentation template = new Presentation("template.pptx");
try {
    IPresentation result = mailMerge.mergeToSinglePresentation(template, "products.json");
    try {
        result.save("catalog.pptx", SaveFormat.Pptx);
    } finally {
        result.dispose();
    }
} finally {
    template.dispose();
}
```

### Added New Method: MailMergeProcessor.mergeToSinglePresentation(IPresentation, IMailMergeDataSource)

Creates a single presentation in which the template slides are repeated for each data set in the data source and filled with the corresponding data.

**Parameters:**
- `template` - The template presentation. It is not modified.
- `source` - The data source used to fill the template.

**Returns:** A new presentation containing the template slides once for each data set, in the order in which the data sets appear in the data source. The caller owns the returned presentation and must dispose of it.

```java
MailMergeDataSource source = new MailMergeDataSource();

IMailMergeDataSet laptop = source.addDataSet();
laptop.addText("title", "Laptop X1");
laptop.addText("price", "$999");

IMailMergeDataSet tablet = source.addDataSet();
tablet.addText("title", "Tablet S2");
tablet.addText("price", "$499");

MailMergeProcessor mailMerge = new MailMergeProcessor();
Presentation template = new Presentation("template.pptx");
try {
    IPresentation result = mailMerge.mergeToSinglePresentation(template, source);
    try {
        result.save("catalog.pptx", SaveFormat.Pptx);
    } finally {
        result.dispose();
    }
} finally {
    template.dispose();
}
```

### Added New Method: MailMergeProcessor.mergeToSinglePresentation(IPresentation, Stream)

Reads data from a stream and creates a single presentation in which the template slides are repeated for each data set and filled with the corresponding data. The supported data formats are described in `IMailMergeProcessor`.

**Parameters:**
- `template` - The template presentation. It is not modified.
- `data` - A stream containing CSV, XLSX, JSON, or XML data. Data is read from the stream's current position. Streams that do not support seeking are also supported. The stream is not closed.

**Returns:** A new presentation containing the template slides once for each data set, in the order in which the data sets appear in the data source. The caller owns the returned presentation and must dispose of it.

```java
MailMergeProcessor mailMerge = new MailMergeProcessor();
InputStream data = new FileInputStream("products.xml");
Presentation template = new Presentation("template.pptx");
try {
    IPresentation result = mailMerge.mergeToSinglePresentation(template, data);
    try {
        result.save("catalog.pptx", SaveFormat.Pptx);
    } finally {
        result.dispose();
    }
} finally {
    template.dispose();
}
```

### Added New Method: MailMergeProcessor.mergeToSinglePresentation(IPresentation, string)

Reads data from a file and creates a single presentation in which the template slides are repeated for each data set and filled with the corresponding data. The supported data formats are described in `IMailMergeProcessor`.

**Parameters:**
- `template` - The template presentation. It is not modified.
- `dataPath` - The path to a CSV, XLSX, JSON, or XML file. The data format is detected based on the file content, not its extension.

**Returns:** A new presentation containing the template slides once for each data set, in the order in which the data sets appear in the data source. The caller owns the returned presentation and must dispose of it.

```java
MailMergeProcessor mailMerge = new MailMergeProcessor();
Presentation template = new Presentation("template.pptx");
try {
    IPresentation result = mailMerge.mergeToSinglePresentation(template, "products.json");
    try {
        result.save("catalog.pptx", SaveFormat.Pptx);
    } finally {
        result.dispose();
    }
} finally {
    template.dispose();
}
```

### Added New Method: MailMergeProcessor.mergeToMultiplePresentations(IPresentation, IMailMergeDataSource, MailMergedPresentationHandler)

Creates a separate presentation for each data set in the data source, fills it with the corresponding data, and passes it to the specified handler. See `MailMergedPresentationHandler` for the handler's usage and lifetime requirements.

**Parameters:**
- `template` - The template presentation. It is not modified.
- `source` - The data source used to fill the template.
- `handler` - The method that receives each created presentation, for example, to save it. The presentation is disposed of after the handler returns.

```java
MailMergeDataSource source = new MailMergeDataSource();
source.addDataSet().addText("title", "Laptop X1");
source.addDataSet().addText("title", "Tablet S2");

MailMergeProcessor mailMerge = new MailMergeProcessor();
Presentation template = new Presentation("template.pptx");
try {
    mailMerge.mergeToMultiplePresentations(template, source, (presentation, args) ->
    {
        presentation.save(args.getDataSet().getText("title") + ".pptx", SaveFormat.Pptx);
    });
} finally {
    template.dispose();
}
```

### Added New Method: MailMergeProcessor.mergeToMultiplePresentations(IPresentation, InputStream, MailMergedPresentationHandler)

Reads data from a stream, creates a separate presentation for each data set, fills it with the corresponding data, and passes it to the specified handler. The supported data formats are described in `IMailMergeProcessor`. See `MailMergedPresentationHandler` for the handler's usage and lifetime requirements.

**Parameters:**
- `template` - The template presentation. It is not modified.
- `data` - A stream containing CSV, XLSX, JSON, or XML data. Data is read from the stream's current position. Streams that do not support seeking are also supported. The stream is not closed.
- `handler` - The method that receives each created presentation, for example, to save it. The presentation is disposed of after the handler returns.

```java
MailMergeProcessor mailMerge = new MailMergeProcessor();
InputStream data = new FileInputStream("products.xlsx");
Presentation template = new Presentation("template.pptx");
try {
    mailMerge.mergeToMultiplePresentations(template, data, (presentation, args) ->
    {
        presentation.save("product_" + (args.getIndex() + 1) + ".pptx", SaveFormat.Pptx);
    });
} finally {
    template.dispose();
}
```

### Added New Method: MailMergeProcessor.mergeToMultiplePresentations(IPresentation, string, MailMergedPresentationHandler)

Reads data from a file, creates a separate presentation for each data set, fills it with the corresponding data, and passes it to the specified handler. The supported data formats are described in `IMailMergeProcessor`. See `MailMergedPresentationHandler` for the handler's usage and lifetime requirements.

**Parameters:**
- `template` - The template presentation. It is not modified.
- `dataPath` - The path to a CSV, XLSX, JSON, or XML file. The data format is detected based on the file content, not its extension.
- `handler` - The method that receives each created presentation, for example, to save it. The presentation is disposed of after the handler returns.

```java
MailMergeProcessor mailMerge = new MailMergeProcessor();
Presentation template = new Presentation("template.pptx");
try {
    mailMerge.mergeToMultiplePresentations(template, "products.csv", (presentation, args) ->
    {
        presentation.save("product_" + (args.getIndex() + 1) + ".pptx", SaveFormat.Pptx);
    });
} finally {
    template.dispose();
}
```

### Added New Delegate: MailMergedPresentationHandler

Represents a method that receives each presentation created by `IMailMergeProcessor.mergeToMultiplePresentations`. The handler is called once for each data set, after the corresponding presentation has been filled with data.

The presentation is owned by the mail merge operation and is disposed of as soon as the handler returns. Save the presentation or copy any required data within the handler. Do not retain a reference to the presentation after the handler returns or dispose of it manually.

The handler is invoked on the calling thread, one presentation at a time, in the order of the data sets in the data source. Only one created presentation is kept in memory at a time.

If the handler throws an exception, the mail merge operation stops and the exception is propagated to the caller unchanged. Presentations already passed to the handler are not affected, and the remaining data sets are not processed.

**Parameters:**
- `presentation` - The presentation created from the template and filled with the data from the current data set.
- `args` - Information about the created presentation, including its index and the data set used to create it.

```java
String outputFolder = "output";
Files.createDirectories(Paths.get(outputFolder));

MailMergeProcessor mailMerge = new MailMergeProcessor();
Presentation template = new Presentation("template.pptx");
try {
    mailMerge.mergeToMultiplePresentations(template, "products.json", (presentation, args) ->
    {
        String path = outputFolder +  "/product_" + (args.getIndex() + 1) + ".pptx";
        presentation.save(path, SaveFormat.Pptx);
    });
} finally {
    template.dispose();
}
```

### Added New Class: MailMergedPresentationArgs

The `MailMergedPresentationArgs` class and the `IMailMergedPresentationArgs` interface have been added.

Provides information about a presentation created by `IMailMergeProcessor.mergeToMultiplePresentations` and passed to the `MailMergedPresentationHandler`.

Use this object to distinguish between the created presentations, for example, to assign each saved file a unique name based on its position or data.

Instances are created by the mail merge operation and passed to the `MailMergedPresentationHandler`.

```java
MailMergeProcessor mailMerge = new MailMergeProcessor();
Presentation template = new Presentation("template.pptx");
try {
    mailMerge.mergeToMultiplePresentations(template, "products.json", (presentation, args) ->
    {
        String fileName = (args.getIndex() + 1) + "_" + args.getDataSet().getText("title") + ".pptx";
        presentation.save(fileName, SaveFormat.Pptx);
    });
} finally {
    template.dispose();
}
```

### Added New Property: MailMergedPresentationArgs.Index

Gets the zero-based index of the data set used to create the presentation. The index corresponds to the data set's position in the data source and the order in which the presentations are created.

```java
MailMergeProcessor mailMerge = new MailMergeProcessor();
Presentation template = new Presentation("template.pptx");
try {
    mailMerge.mergeToMultiplePresentations(template, "products.csv", (presentation, args) ->
    {
        presentation.save("product_" + (args.getIndex() + 1) + ".pptx", SaveFormat.Pptx);
    });
} finally {
    template.dispose();
}
```

### Added New Property: MailMergedPresentationArgs.DataSet

Gets the data set used to fill the presentation.

The presentation is already filled when the handler is invoked, so changes made to the data set at this point do not affect the presentation. When data is read from a file or stream, the data set contains the values parsed from that source.

```java
MailMergeProcessor mailMerge = new MailMergeProcessor();
Presentation template = new Presentation("template.pptx");
try {
    mailMerge.mergeToMultiplePresentations(template, "products.xlsx", (presentation, args) ->
    {
        String title = args.getDataSet().getText("title");
        String fileName = title != null ? title : "product_" + (args.getIndex() + 1);
        presentation.save(fileName + ".pptx", SaveFormat.Pptx);
    });
} finally {
    template.dispose();
}
```

### Added New Class: MailMergeDataSource

The `MailMergeDataSource` class and the `IMailMergeDataSource` interface have been added.

Represents the data source for a mail merge operation: an ordered collection of data sets, each of which is used to fill one copy of the template.

The order of the data sets determines the order of the results: the order of the slide groups in `IMailMergeProcessor.mergeToSinglePresentation(IPresentation, IMailMergeDataSource)` and the order in which presentations are passed to the handler in `IMailMergeProcessor.mergeToMultiplePresentations(IPresentation, IMailMergeDataSource, MailMergedPresentationHandler)`.

Use this class to build the data source programmatically. To merge data from a CSV, XLSX, JSON, or XML file, pass the file path or a stream to `IMailMergeProcessor` instead.

```java
String[] titles = { "Laptop X1", "Tablet S2", "Phone P3" };

MailMergeDataSource source = new MailMergeDataSource();
for (int i = 0; i < titles.length; i++)
    source.addDataSet().addText("title", titles[i]);

MailMergeProcessor mailMerge = new MailMergeProcessor();
Presentation template = new Presentation("template.pptx");
try {
    IPresentation result = mailMerge.mergeToSinglePresentation(template, source);
    try {
        result.save("catalog.pptx", SaveFormat.Pptx);
    } finally {
        result.dispose();
    }
}finally {
    template.dispose();
}
```

### Added New Constructor to the Class: MailMergeDataSource

Initializes a new empty instance of the `MailMergeDataSource` class. Use `addDataSet` to add data sets to the data source.

```java
MailMergeDataSource source = new MailMergeDataSource();
source.addDataSet().addText("title", "Laptop X1");

MailMergeProcessor mailMerge = new MailMergeProcessor();
Presentation template = new Presentation("template.pptx");
try {
    IPresentation result = mailMerge.mergeToSinglePresentation(template, source);
    try {
        result.save("catalog.pptx", SaveFormat.Pptx);
    } finally {
        result.dispose();
    }
} finally {
    template.dispose();
}
```

### Added New Property: MailMergeDataSource.Count

Gets the number of data sets in the data source.

```java
MailMergeDataSource source = new MailMergeDataSource();
source.addDataSet().addText("title", "Laptop X1");
source.addDataSet().addText("title", "Tablet S2");

System.out.println("Presentations to create: " + source.getCount());

MailMergeProcessor mailMerge = new MailMergeProcessor();
Presentation template = new Presentation("template.pptx");
try {
    mailMerge.mergeToMultiplePresentations(template, source, (presentation, args) ->
    {
        presentation.save("product_" + (args.getIndex() + 1) + ".pptx", SaveFormat.Pptx);
    });
} finally {
    template.dispose();
}
```

### Added New Property: MailMergeDataSource.get_Item(int)

Gets the data set at the specified index.

**Parameters:**
- `index` - The zero-based index of the data set.

**Returns:** The data set at the specified index.

```java
MailMergeDataSource source = new MailMergeDataSource();
source.addDataSet().addText("title", "Laptop X1");
source.addDataSet().addText("title", "Tablet S2");

System.out.println(source.get_Item(1).getText("title"));
	
MailMergeProcessor mailMerge = new MailMergeProcessor();
Presentation template = new Presentation("template.pptx");
try {
    IPresentation result = mailMerge.mergeToSinglePresentation(template, source);
    try {
        result.save("catalog.pptx", SaveFormat.Pptx);
    } finally {
        result.dispose();
    }
} finally {
    template.dispose();
}
```

### Added New Method: MailMergeDataSource.addDataSet()

Creates a new empty data set and adds it to the end of the data source.

**Returns:** The created data set, which can be used to add field values.

```java
MailMergeDataSource source = new MailMergeDataSource();
IMailMergeDataSet laptop = source.addDataSet();
laptop.addText("title", "Laptop X1");
laptop.addText("price", "$999");

MailMergeProcessor mailMerge = new MailMergeProcessor();
Presentation template = new Presentation("template.pptx");
try {
    IPresentation result = mailMerge.mergeToSinglePresentation(template, source);
    try {
        result.save("laptop.pptx", SaveFormat.Pptx);
    } finally {
        result.dispose();
    }
} finally {
    template.dispose();
}
```

### Added New Class: MailMergeDataSet

The `MailMergeDataSet` class and the `IMailMergeDataSet` interface have been added.

Represents a single data set in a mail merge operation: a collection of named text values used to fill the placeholders in one copy of the template. Depending on the merge mode, each data set produces either a separate presentation or a group of slides in a single presentation.

A placeholder in the template is specified by a field name enclosed in double curly braces, for example, `{{title}}`. Field names are case-insensitive, so the placeholders `{{title}}` and `{{Title}}` are filled with the value of the same field.

If a field is not present in the data set, its placeholder remains unchanged. A field with an empty value replaces its placeholder with an empty string.

Instances are created by `IMailMergeDataSource.addDataSet`.

```java
MailMergeDataSource source = new MailMergeDataSource();

IMailMergeDataSet laptop = source.addDataSet();
laptop.addText("title", "Laptop X1");
laptop.addText("price", "$999");

IMailMergeDataSet tablet = source.addDataSet();
tablet.addText("title", "Tablet S2");
tablet.addText("price", "$499");

MailMergeProcessor mailMerge = new MailMergeProcessor();
Presentation template = new Presentation("template.pptx");
try {
    IPresentation result = mailMerge.mergeToSinglePresentation(template, source);
    try {
        result.save("catalog.pptx", SaveFormat.Pptx);
    } finally {
        result.dispose();
    }
} finally {
    template.dispose();
}
```

### Added New Method: MailMergeDataSet.addText(String, String)

Adds a text field to the data set. The specified value replaces every occurrence of the corresponding placeholder, `{{fieldName}}`, on the slides and in the speaker notes of the template.

**Parameters:**
- `fieldName` - The field name as it appears in the template placeholder, without the curly braces. The name is case-insensitive.
- `text` - The text used to replace the placeholder. An empty string removes the placeholder from the text. The inserted text inherits the formatting of the first character of the placeholder.

```java
MailMergeDataSource source = new MailMergeDataSource();

IMailMergeDataSet dataSet = source.addDataSet();
dataSet.addText("title", "Laptop X1");
dataSet.addText("subtitle", "");

MailMergeProcessor mailMerge = new MailMergeProcessor();
Presentation template = new Presentation("template.pptx");
try {
    IPresentation result = mailMerge.mergeToSinglePresentation(template, source);
    try {
        result.save("laptop.pptx", SaveFormat.Pptx);
    } finally {
        result.dispose();
    }
} finally {
    template.dispose();
}
```

### Added New Method: MailMergeDataSet.getText(String)

Gets the value of a text field in the data set.

**Parameters:**
- `fieldName` - The name of the field. The name is case-insensitive.

**Returns:** The value of the specified field, or `null` if the data set does not contain a text field with the specified name or if `fieldName` is `null`.

```java
MailMergeProcessor mailMerge = new MailMergeProcessor();
Presentation template = new Presentation("template.pptx");
try {
    mailMerge.mergeToMultiplePresentations(template, "products.json", (presentation, args) ->
    {
        String title = args.getDataSet().getText("title");
        String fileName = title != null ? title : "product_" + (args.getIndex() + 1);
        presentation.save(fileName + ".pptx", SaveFormat.Pptx);
    });
} finally {
    template.dispose();
}
```

### Added New Class: CachedChartValue

The `CachedChartValue` class and `ICachedChartValue` interface have been added to represent cached chart values, such as X values, Y values, bubble sizes, and main values.

```java
/**
 * <p>
 * Represents a cached chart value (e.g., X, Y, bubble size, or the main value).
 * </p>
 */
public interface ICachedChartValue
{
    /**
     * <p>
     * Gets the cached data object.
     * Read-only {@code Object}.
     * </p>
     */
    public Object getData();

    /**
     * <p>
     * Converts the cached value to a double.
     * </p>
     * @return 
     * The numeric representation, or Double.NaN if Data ({@link #getData})
     * is null or cannot be converted to a double.
     */
    public double toDouble();
}
```

### Added New Properties: IChartDataPoint.CachedValue, IChartDataPoint.CachedXValue, IChartDataPoint.CachedYValue, and IChartDataPoint.CachedBubbleSize

The new `CachedValue`, `CachedXValue`, `CachedYValue`, `CachedBubbleSize` properties have been added to the `ChartDataPoint` class and `IChartDataPoint` interface. These properties return the cached values of a chart data point. 

**Usage example**

The following code example shows how to print all cached values of all chart series:

```java
Presentation pres = new Presentation("Chart.pptx");
try {
    IChart chart = (IChart)pres.getSlides().get_Item(0).getShapes().get_Item(0);
    for (IChartSeries series : chart.getChartData().getSeries())
    {
        // Print all cached values of the chart series.
        for (IChartDataPoint point : series.getDataPoints())
        {
            printCachedValue(point.getCachedValue());
            printCachedValue(point.getCachedXValue());
            printCachedValue(point.getCachedYValue());
            printCachedValue(point.getCachedBubbleSize());
        }
    }
} finally {
    pres.dispose();
}

static void printCachedValue(ICachedChartValue cachedValue)
{
    if (cachedValue.getData() == null)
        System.out.println("No cached data");

    double value = cachedValue.toDouble();
    if (!Double.isNaN(value))
        System.out.println("Numeric cached data: " + value);

    System.out.println("String cached data: " + cachedValue.toString());
}
```

### Added New Property: IChartCategory.CachedValue

The new `CachedValue` property has been added to the `ChartCategory` class and `IChartCategory` interface. This property returns the cached value of a chart category.

**Usage example**

The following code example shows how to print all cached chart category values:

```java
Presentation pres = new Presentation("Chart.pptx");
try {
    IChart chart = (IChart)pres.getSlides().get_Item(0).getShapes().get_Item(0);

    // Print all cached chart category values.
    for (IChartCategory category : chart.getChartData().getCategories())
        System.out.println(category.getCachedValue().getData() == null ? "No cached data" : category.getCachedValue().toString());
} finally {
    pres.dispose();
}
```

### Added New Property: IFontsManager.PreferRegisteredFontsOverEmbedded

The new `PreferRegisteredFontsOverEmbedded` property has been added to the `IFontsManager` interface and its implementation. This property specifies whether registered fonts (system or loaded) should be preferred over embedded fonts with the same font name and style. When enabled, matching embedded fonts are temporarily replaced with corresponding registered fonts during export.

```java
/**
 * <p>
 * Specifies whether registered fonts should be preferred over embedded fonts with the same font name and style.
 * When enabled, matching embedded fonts are temporarily replaced with corresponding registered fonts during export.
 * </p>
 */
public boolean getPreferRegisteredFontsOverEmbedded();
/**
 * <p>
 * Specifies whether registered fonts should be preferred over embedded fonts with the same font name and style.
 * When enabled, matching embedded fonts are temporarily replaced with corresponding registered fonts during export.
 * </p>
 */
public void setPreferRegisteredFontsOverEmbedded(boolean value);
```

**Usage example**

```java
Presentation pres = new Presentation("SomePresentation.pptx");
try {
    pres.getFontsManager().setPreferRegisteredFontsOverEmbedded(true);
    pres.save("presentation-out.pdf", SaveFormat.Pdf);
} finally {
    pres.dispose();
}
```

### Added New Property: IDataLabel.LabelShapeType

The new `LabelShapeType` property has been added to the `IDataLabel` interface and DataLabel class. This property allows you to change the shape type of a chart data label.

```java
/**
 * <p>
 *  Gets or sets the shape type of the data label.
 *  Returns {@link ShapeType#NotDefined} if no shape is defined.
 *  </p>
 */
public int getLabelShapeType();
/**
 * <p>
 *  Gets or sets the shape type of the data label.
 *  Returns ShapeType#NotDefined if no shape is defined.
 *  </p>
 */
public void setLabelShapeType(int value);
```

**Usage example**

The following example demonstrates how to set the shape type of the first data label in a chart series:

```java
Presentation pres = new Presentation("Chart.pptx");
try {
    IChart chart = (IChart)pres.getSlides().get_Item(0).getShapes().get_Item(1);
    IChartSeries firstSeries = chart.getChartData().getSeries().get_Item(0);

    // Set the shape type of the first data label to Ellipse.
    firstSeries.getLabels().get_Item(0).setLabelShapeType(ShapeType.Ellipse);

    pres.save("ChartWithEllipseLabel.pptx", SaveFormat.Pptx);
} finally {
    pres.dispose();
}
```

### Added New Property: IDataLabelCollection.DefaultLabelShapeType

The new `DefaultLabelShapeType` property has been added to the `IDataLabelCollection` interface and `DataLabelCollection` class. This property allows you to set or change the shape type of all data labels in a series.

```java
/**
 * <p>
 *  Gets or sets the default shape type for data labels.
 *  Returns {@link ShapeType#NotDefined} if no shape is defined.
 *  </p>
 */
public int getDefaultLabelShapeType();
/**
 * <p>
 *  Gets or sets the default shape type for data labels.
 *  Returns {@link ShapeType#NotDefined} if no shape is defined.
 *  </p>
 */
public void setDefaultLabelShapeType(int value);
```

**Usage example**

The following example demonstrates how to set the shape type of all data labels in the first series:

```java
Presentation pres = new Presentation("Chart.pptx");
try {
    IChart chart = (IChart)pres.getSlides().get_Item(0).getShapes().get_Item(1);
    IChartSeries firstSeries = chart.getChartData().getSeries().get_Item(0);

    // Set the shape type of all data labels in the first series to Ellipse.
    firstSeries.getLabels().setDefaultLabelShapeType(ShapeType.Ellipse);

    pres.save("ChartWithEllipseLabels.pptx", SaveFormat.Pptx);
} finally {
    pres.dispose();
}
```

This example shows how to reset the shape type of all data labels in the first series:

```java
Presentation pres = new Presentation("ChartWithEllipseLabels.pptx");
try {
    IChart chart = (IChart)pres.getSlides().get_Item(0).getShapes().get_Item(1);
    IChartSeries firstSeries = chart.getChartData().getSeries().get_Item(0);

    // Reset the shape type of all data labels in the first series.
    firstSeries.getLabels().setDefaultLabelShapeType(ShapeType.NotDefined);

    pres.save("ChartWithoutLabelShapes.pptx", SaveFormat.Pptx);
} finally {
    pres.dispose();
}
```

### Added New Method: IChartData.RefreshData()

The new `refreshData()` method has been added to the `IChartData` interface and `ChartData` class. This method refreshes the chart data by reloading it from the source workbook.

**Usage example**

The following example demonstrates how to refresh the chart data:

```java
Presentation presentation = new Presentation("PresentationWithChart.pptx");
try {
    IChart chart = (IChart)presentation.getSlides().get_Item(0).getShapes().get_Item(0);
    chart.getChartData().refreshData();
} finally {
    presentation.dispose();
}
```

### Added New Method: IPresentation.RefreshChartsData()

The new `refreshChartsData()` method has been added to the `IPresentation` interface and `Presentation` class. This method reloads the data for all charts in the presentation from their source workbooks.

**Usage example**

The following example demonstrates how to refresh the data for all charts in a presentation:

```java
Presentation presentation = new Presentation("PresentationWithCharts.pptx");
try {
    presentation.refreshChartsData();
    presentation.save("PresentationWithCharts-out.pptx", SaveFormat.Pptx);
} finally {
    presentation.dispose();
}
```

### Added New Property: IVideoFrame.VolumeValue

The new `VolumeValue` property has been added to the `IVideoFrame` interface and `VideoFrame` class. This property allows you to set or change video volume as a percentage. Use this property to work with precise volume values that cannot be represented by the predefined `AudioVolumeMode` levels of the `Volume` property. The value is preserved when the presentation is saved as PPTX.

```java
Presentation pres = new Presentation();
try {
    byte[] videoData = Files.readAllBytes(Paths.get("video.mp4"));
    IVideo video = pres.getVideos().addVideo(videoData);
    IVideoFrame videoFrame = pres.getSlides().get_Item(0).getShapes().addVideoFrame(0, 0, 100, 100, video);

    videoFrame.setVolumeValue(75.5f);

    pres.save("video-out.pptx", SaveFormat.Pptx);
} catch(IOException e) {
} finally {
    pres.dispose();
}
```


### Added New Method: ITextFrame.GetTextRect()

The new `getTextRect()` method has been added to the `ITextFrame` interface and `TextFrame` class. This method returns the text rectangle defined by the parent shape's geometry as a `Rectangle2D.Float`. Its coordinates are relative to the parent shape, and the rectangle may be smaller than the shape bounds.

**Usage example**

```java
Presentation presentation = new Presentation("pres.pptx");
try {
    IAutoShape shape = (IAutoShape)presentation.getSlides().get_Item(0).getShapes().get_Item(0);
    Rectangle2D.Float textRectangle = shape.getTextFrame().getTextRect();

    System.out.println(String.format(
            "X=%f, Y=%f, Width=%f, Height=%f",
            textRectangle.getX(),
            textRectangle.getY(),
            textRectangle.getWidth(),
            textRectangle.getHeight()));
} finally {
    presentation.dispose();
}
```

### Added New Method: LowCode.CompressPresentation()

The new `compressPresentation()` method reduces the size of a presentation by applying all available compression steps: removing unused master slides and layout slides, compressing embedded fonts by retaining only the glyphs in use, reducing picture resolution to 150 DPI, and removing cropped areas of pictures.
To customize compression, for example to use a different picture resolution or to skip a step, call a dedicated method individually instead of this one.

```java
/**
 * <p>
 * Reduces the size of a presentation by applying all available compression steps:
 * <ul type="bullet">
 * <li><span>Removes unused master slides {@link #removeUnusedMasterSlides(Presentation)}.</span></li>
 * <li><span>Removes unused layout slides {@link #removeUnusedLayoutSlides(Presentation)}.</span></li>
 * <li><span>Keeps only the glyphs actually used in embedded fonts {@link #compressEmbeddedFonts(Presentation)}.</span></li>
 * <li><span>Reduces picture resolution to 150 DPI and deletes cropped areas of pictures {@link #compressImages(IPresentation,int)}.</span></li>
 * </ul>
 * </p>
 */
public static void compressPresentation(Presentation presentation)
```

**Usage example**

```java
Presentation pres = new Presentation("pres.pptx");
try {
    Compress.compressPresentation(pres);

    pres.save("pres-out.pptx", SaveFormat.Pptx);
} finally {
    pres.dispose();
}
```

### Added New Method: LowCode.CompressImages()

The new `compressImages()` method reduces the resolution of pictures in the presentation and deletes their cropped areas, similar to PowerPoint's "Compress Pictures" applied to all pictures. Pictures on slides, layout slides and master slides are processed, including pictures inside group shapes and picture fills of shapes.
Pictures already at or below the target resolution are not upscaled; cropped areas can still be removed. The following are not processed: slide backgrounds, table cell fills, charts, SmartArt, GIF images, SVG images, and metafile (EMF/WMF) images.

```java
/**
 * <p>
 * Reduces the resolution of pictures in the presentation and deletes their cropped areas,
 * similar to PowerPoint's "Compress Pictures" applied to all pictures.
 * Pictures on slides, layout slides and master slides are processed, including pictures inside group shapes
 * and picture fills of shapes.
 * </p>
 */
public static void compressImages(IPresentation presentation, int resolution)
```

**Usage example**

```java
Presentation pres = new Presentation("demo.pptx");
try {
    Compress.compressImages(pres, PicturesCompression.Dpi150);

    pres.save("pres-out.pptx", SaveFormat.Pptx);
} finally {
    pres.dispose();
}
```