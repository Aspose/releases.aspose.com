---
id: "aspose-css-for-java-26-12-1-release-notes"
slug: "aspose-css-for-java-26-12-1-release-notes"
linktitle: "Aspose.CSS for Java 26.12.1 Release Notes"
title: "Aspose.CSS for Java 26.12.1 Release Notes"
weight: 20
description: "This is the first public release of Aspose.CSS for Java."
type: "repository"
layout: "release"
---

This is the first public release of Aspose.CSS for Java.

Aspose.CSS for Java runs inside your own Java process, without a browser. It loads HTML, parses CSS, resolves the cascade, lays out the document and converts it to PDF and images (PNG, JPEG, WebP).

**Package reference**<br>
Aspose.CSS for Java 26.12.1 from the Aspose Maven repository:

```xml
<repositories>
    <repository>
        <id>AsposeJavaAPI</id>
        <name>Aspose Java API</name>
        <url>https://releases.aspose.com/java/repo/</url>
    </repository>
</repositories>

<dependencies>
    <dependency>
        <groupId>com.aspose</groupId>
        <artifactId>aspose-css</artifactId>
        <version>26.12.1</version>
    </dependency>
</dependencies>
```

To run the JavaScript of documents, also add the optional scripting module `com.aspose:aspose-css-scripting-graaljs`, version 26.12.1; it brings GraalJS 21.3.20 from Maven Central. Without it, documents convert with scripting off, and nothing of GraalJS is downloaded.

**Java 17 build**<br>
The same coordinates with the classifier `jdk17`, for JDK 17 or later:

```xml
<dependency>
    <groupId>com.aspose</groupId>
    <artifactId>aspose-css</artifactId>
    <version>26.12.1</version>
    <classifier>jdk17</classifier>
</dependency>
```

To run the JavaScript of documents with the Java 17 build, add the optional scripting module `com.aspose:aspose-css-scripting-graaljs-jdk17`, version 26.12.1, instead; it brings GraalJS 25.5.5.0.3 from Maven Central.

## Major Features

- HTML to PDF and HTML to image (PNG, JPEG, WebP) conversion, from a file, a markup string with a base URL, or a stream.
- Aspose.CSS for Java runs inside your own Java process, without a browser.
- Paged output for PDF: CSS `@page` size, margins and orientation, page breaks, widows and orphans.
- Page margin boxes (@top-*, @bottom-*, @left-*, @right-*) with page numbers (counter(page), counter(pages)).
- One image per page, with a chosen resolution, CSS media type and, for JPEG and WebP, quality.
- Resource control: load documents, style sheets, images and fonts through your own resource loader, or render fully offline.
- Font control: add your own fonts and fallback order; the package carries embedded fallback fonts, so no installed font is required.
- Installed fonts as the last fallback, on by default: a character that no added or embedded font covers is drawn from the machine's installed fonts, chosen by script and language; `FontSettings.setUseSystemFonts(false)` turns this off.
- Limits and cancellation: bound the work, size and time of a conversion, and cancel it cooperatively.
- Asynchronous conversion with `ConverterAsync`, cancelled through an `ICancellationSignal`.
- JavaScript: document scripts and your own `Configuration.setUserScripts(...)` run before layout, through GraalJS from the optional scripting module `com.aspose:aspose-css-scripting-graaljs`; off by default; turn them on with `Configuration.getScripting().setEnabled(true)`. Scripts have no Java access, fetch only through your resource policy, and run within time, statement and memory budgets.
- Runs on Java 8 and later.
- A Java 17 build (classifier `jdk17`) for JDK 17 and later, with its own scripting module `com.aspose:aspose-css-scripting-graaljs-jdk17` (GraalJS 25.5.5.0.3).
- Standard Aspose licensing.

## Full List of Issues Covering all Changes in this Release

| Summary | Category |
| --- | --- |
| HTML to PDF conversion | New Feature |
| HTML to PNG, JPEG and WebP conversion | New Feature |
| Paged output with CSS @page rules and page margin boxes | New Feature |
| Diagnostic report of skipped CSS and failed resources | New Feature |
| Custom resource loader and safe resource loading defaults | New Feature |
| Font settings, embedded fallback fonts and installed-font fallback | New Feature |
| Conversion limits, cancellation and asynchronous conversion | New Feature |
| Render once and save several outputs (RenderDocument) | New Feature |
| JavaScript execution before layout, off by default | New Feature |
| Aspose licensing for Java | New Feature |
| Java 17 build: classifier jdk17 of com.aspose:aspose-css, with the scripting module com.aspose:aspose-css-scripting-graaljs-jdk17 (GraalJS 25.5.5.0.3) | New Feature |

## Public API and Usage Highlights

- Convert with `Converter.convertHTML(...)`, for example `Converter.convertHTML("invoice.html", new PdfSaveOptions(), "invoice.pdf")`.
- Convert asynchronously with `ConverterAsync.convertHTMLAsync(...)`.
- Choose the output with `PdfSaveOptions` or `ImageSaveOptions`.
- Configure fonts, resources, limits and cancellation through `Configuration`.
- Read what was skipped or failed from `ConversionResult.getDiagnostics()`, a `DiagnosticReport`.
- Render once and save several outputs with `RenderDocument`.
- Apply a licence with `new License().setLicense(...)`.

## Public API and Backward Incompatible Changes

This is the first release: every public type below is new, and there are no backward incompatible changes.

Package `com.aspose.css`:

- `Configuration`, `FontSettings`, `FontData`, `IFontProvider`, `ResourceSettings`, `ScriptingSettings`, `ConversionLimits`, `ICancellationSignal`
- `Converter`, `ConverterAsync`, `HtmlSource`, `RenderDocument`
- `ConversionResult`, `ConversionCompletion`, `ConversionTimings`, `PageInfo`, `ResourceSummary`, `ResourceFailure`
- `ConversionException`, `ConversionCanceledException`, `EvaluationLimitException`
- `License`, `LicenseState`
- `SaveOptions`, `PdfSaveOptions`, `ImageSaveOptions`, `CssOptions`, `PageSetup`, `ImageFormat`, `ImageMode`, `MediaType`, `PaginationMode`, `PdfConformance`
- `ICreateStreamProvider`, `OutputPart`, `OutputOutcome`
- `IResourceLoader`, `ResourceRequest`, `ResourceResponse`, `ResourceHeader`, `ResourceKind`
- `Length`, `Margin`, `Page`, `Size`
- `Diagnostic`, `DiagnosticReport`

## Not in This Release

- Running headers and running elements.
- Tagged PDF, PDF/UA and PDF/A (a request for them is refused before any output is written).
- Image formats other than PNG, JPEG and WebP.

## Documentation and Resources

- [Product page](https://products.aspose.com/css/java/)
- [Documentation](https://docs.aspose.com/css/java/)
- [API reference](https://reference.aspose.com/css/java/)
- [Support forum](https://forum.aspose.com/c/css/55)
