---
id: "aspose-page-for-javascript-cpp-26-12-release-notes"
slug: "aspose-page-for-javascript-cpp-26-12-release-notes"
linktitle: "Aspose.Page for JavaScript via C++ 26.12"
title: "Aspose.Page for JavaScript via C++ 26.12 Release Notes"
description: "Aspose.Page for JavaScript via C++ 26.12 adds 11 APIs to inspect XPS packages, edit documents, duplicate pages, and change page dimensions."
productName: "Aspose.Page for JavaScript via C++"
weight: 8
type: "repository"
layout: "release"
hideChildren: false
toc: true
family_listing_page_title: "Aspose.Page for JavaScript via C++ 26.12 Release Notes"
---

## Major Features

Aspose.Page for JavaScript via C++ 26.12 adds 11 functions for working with XPS documents and pages. You can count pages in an individual document, insert a blank page that matches the size of another page, or duplicate a page with its content.

Document and page numbers start at 1. Page numbers refer to positions within the selected document. Width and height are measured in units of 1/96 inch.

## Public API and Backwards Incompatible Changes

### Added APIs

#### Inspect an XPS package

- [**AsposeXPSGetDocumentCount**](https://reference.aspose.com/page/javascript-cpp/xps/xpsgetdocumentcount/) - Count the documents in the package.
- [**AsposeXPSGetDocumentPageCount**](https://reference.aspose.com/page/javascript-cpp/xps/xpsgetdocumentpagecount/) - Count the pages in a specific document.
- [**AsposeXPSGetPageSize**](https://reference.aspose.com/page/javascript-cpp/xps/xpsgetpagesize/) - Read the width and height of a page.

#### Edit documents

- [**AsposeXPSAddDocument**](https://reference.aspose.com/page/javascript-cpp/xps/xpsadddocument/) - Append a document with one blank page.
- [**AsposeXPSInsertDocument**](https://reference.aspose.com/page/javascript-cpp/xps/xpsinsertdocument/) - Insert a document with one blank page before an existing document.
- [**AsposeXPSRemoveDocument**](https://reference.aspose.com/page/javascript-cpp/xps/xpsremovedocument/) - Remove a document and all its pages.

#### Edit pages

- [**AsposeXPSAddPage**](https://reference.aspose.com/page/javascript-cpp/xps/xpsaddpage/) - Append a blank page to a document.
- [**AsposeXPSInsertPage**](https://reference.aspose.com/page/javascript-cpp/xps/xpsinsertpage/) - Insert a blank page before an existing page.
- [**AsposeXPSRemovePage**](https://reference.aspose.com/page/javascript-cpp/xps/xpsremovepage/) - Remove a page from a document.
- [**AsposeXPSDuplicatePage**](https://reference.aspose.com/page/javascript-cpp/xps/xpsduplicatepage/) - Append a copy of a page to the same document.
- [**AsposeXPSSetPageSize**](https://reference.aspose.com/page/javascript-cpp/xps/xpssetpagesize/) - Change the page dimensions without scaling the content.

### Working with edited files

Each edit saves a new XPS file and leaves the source unchanged. Check that `errorCode` is zero, then use `fileNameResult` as the input path for the next edit. You cannot remove the only document in a package or the only page in a document.

### Browser deployment

The multithreaded WebAssembly build requires shared memory. Serve the application over HTTPS or localhost and configure cross-origin isolation. For example, set the following HTTP response headers and verify that `window.crossOriginIsolated` is `true`.

```http
Cross-Origin-Opener-Policy: same-origin
Cross-Origin-Embedder-Policy: require-corp
```

Keep `AsposePageforJS.worker.js` alongside `AsposePageforJS.js` and `AsposePageforJS.wasm`. The runtime manages the thread worker. If your application uses a Web Worker, continue to start it with `new Worker("AsposePageforJS.js")`.

## Example: Append a blank page that matches the first page

After the runtime is ready, pass a browser `File` to this function. It reads the first page of the first document, appends a blank page of the same size, and offers the edited copy for download.

```js
async function appendMatchingPage(file) {
  const bytes = await file.arrayBuffer();
  const size = AsposeXPSGetPageSize(bytes, file.name, 1, 1);
  if (size.errorCode) throw new Error(size.errorText);

  // Reuse the file already loaded in the virtual file system.
  const result = AsposeXPSAddPage(undefined, file.name, 1, size.width, size.height);
  if (result.errorCode) throw new Error(result.errorText);

  DownloadFile(result.fileNameResult, 'application/vnd.ms-xpsdocument');
}
```

See `example.html` for direct calls and `example_worker.html` for the Web Worker workflow. For edits performed in a worker, the response contains the output bytes in `event.data.params[0]`.

For more examples, see the [Aspose.Page for JavaScript via C++ documentation](https://docs.aspose.com/page/javascript-cpp/).
