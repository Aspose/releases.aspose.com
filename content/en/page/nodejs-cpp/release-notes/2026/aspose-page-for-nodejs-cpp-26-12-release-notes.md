---
id: "aspose-page-for-nodejs-cpp-26-12-release-notes"
slug: "aspose-page-for-nodejs-cpp-26-12-release-notes"
linktitle: "Aspose.Page for Node.js via C++ 26.12"
title: "Aspose.Page for Node.js via C++ 26.12 Release Notes"
description: "Aspose.Page for Node.js via C++ 26.12 adds 11 APIs to inspect XPS packages, edit documents, duplicate pages, and change page dimensions."
productName: "Aspose.Page for Node.js via C++"
weight: 8
type: "repository"
layout: "release"
hideChildren: false
toc: true
family_listing_page_title: "Aspose.Page for Node.js via C++ 26.12 Release Notes"
---

## Major Features

Aspose.Page for Node.js via C++ 26.12 adds 11 functions for working with XPS documents and pages. You can count pages in an individual document, insert a blank page that matches the size of another page, or duplicate a page with its content.

Document and page numbers start at 1. Page numbers refer to positions within the selected document. Width and height are measured in units of 1/96 inch.

## Public API and Backwards Incompatible Changes

### Added APIs

#### Inspect an XPS package

- [**AsposeXPSGetDocumentCount**](https://reference.aspose.com/page/nodejs-cpp/xps/xpsgetdocumentcount/) - Count the documents in the package.
- [**AsposeXPSGetDocumentPageCount**](https://reference.aspose.com/page/nodejs-cpp/xps/xpsgetdocumentpagecount/) - Count the pages in a specific document.
- [**AsposeXPSGetPageSize**](https://reference.aspose.com/page/nodejs-cpp/xps/xpsgetpagesize/) - Read the width and height of a page.

#### Edit documents

- [**AsposeXPSAddDocument**](https://reference.aspose.com/page/nodejs-cpp/xps/xpsadddocument/) - Append a document with one blank page.
- [**AsposeXPSInsertDocument**](https://reference.aspose.com/page/nodejs-cpp/xps/xpsinsertdocument/) - Insert a document with one blank page before an existing document.
- [**AsposeXPSRemoveDocument**](https://reference.aspose.com/page/nodejs-cpp/xps/xpsremovedocument/) - Remove a document and all its pages.

#### Edit pages

- [**AsposeXPSAddPage**](https://reference.aspose.com/page/nodejs-cpp/xps/xpsaddpage/) - Append a blank page to a document.
- [**AsposeXPSInsertPage**](https://reference.aspose.com/page/nodejs-cpp/xps/xpsinsertpage/) - Insert a blank page before an existing page.
- [**AsposeXPSRemovePage**](https://reference.aspose.com/page/nodejs-cpp/xps/xpsremovepage/) - Remove a page from a document.
- [**AsposeXPSDuplicatePage**](https://reference.aspose.com/page/nodejs-cpp/xps/xpsduplicatepage/) - Append a copy of a page to the same document.
- [**AsposeXPSSetPageSize**](https://reference.aspose.com/page/nodejs-cpp/xps/xpssetpagesize/) - Change the page dimensions without scaling the content.

### Working with edited files

Each edit saves a new XPS file and leaves the source unchanged. Check that `errorCode` is zero, then use `fileNameResult` as the input path for the next edit. You cannot remove the only document in a package or the only page in a document.

### Deployment

The package includes a WebAssembly worker for multithreading. If you deploy the module manually, keep `AsposePageforNode.worker.js` alongside `AsposePageforNode.wasm` and the JavaScript entry points.

## Example: Append a blank page that matches the first page

This CommonJS example reads the first page of the first document, appends a blank page of the same size, and prints the path of the edited copy. For ES modules, replace the first line with `import AsposePage from 'asposepagenodejs';`.

```js
const AsposePage = require('asposepagenodejs');

AsposePage().then(page => {
  const input = './data/example.xps';
  const size = page.AsposeXPSGetPageSize(input, 1, 1);
  if (size.errorCode) throw new Error(size.errorText);

  const result = page.AsposeXPSAddPage(input, 1, size.width, size.height);
  if (result.errorCode) throw new Error(result.errorText);

  console.log(result.fileNameResult);
}).catch(console.error);
```

See `example.cjs` and `example.mjs` in the distribution for examples of all 11 functions.

For more examples, see the [Aspose.Page for Node.js via C++ documentation](https://docs.aspose.com/page/nodejs-cpp/).
