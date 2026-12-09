---
id: "aspose-cells-for-net-26-12-release-notes"
slug: "aspose-cells-for-net-26-12-release-notes"
linktitle: "Aspose.Cells for .NET 26.12 Release Notes"
title: "Aspose.Cells for .NET 26.12 Release Notes"
weight: 1
description: "Aspose.Cells for .Net 26.12 Release Notes - the latest enhancements, new features, and fixes. "
type: "repository"
layout: "release"
family_listing_page_title: "Aspose.Cells for .NET 26.12 Release Notes"
keywords: "Aspose.Cells for .Net 26.12 Release Notes, Aspose.Cells for .Net 26.12 updates and fixes"
---

{{% alert color="primary" %}}

This page contains release notes for [Aspose.Cells for .NET 26.12](https://www.nuget.org/packages/Aspose.Cells/26.12.0).

{{% /alert %}}

|**Key**|**Summary**|**Category**|
| :- | :- | :- |
|CELLSNET-60912|Support converting HTML <ruby> elements to Excel phonetic guides|New Feature
|CELLSNET-60778|Add option to fully omit hidden rows in DOCX export (parity with hidden columns)|New Feature
|CELLSNET-60937|Support setting color scales for the Map chart|Enhancement
|CELLSNET-60844|Support autofresh property of pivot table|Enhancement
|CELLSNET-60890|Move pivot item  when changing order of pivot data field|Enhancement
|CELLSNET-60952|Support exporting image of header or footer to docx|Enhancement
|CELLSNET-60954|Enhancement for processing html header footer smart marker.|Enhancement
|CELLSNET-60858|Fix the issue with abnormal shadow rendering.|Bug
|CELLSNET-60905|Saving XLSB file with option XlsbSaveOptions.ExportAllColumnIndexes=false caused disordered data or corrupted file|Bug
|CELLSNET-60929|VLOOKUP returns wrong value when the lookup key has 3+ consecutive * followed by more text (regression in 26.9.0)|Bug
|CELLSNET-60933|Formula in re-saved XLSB was calculated as #VALUE! in ms excel|Bug
|CELLSNET-60939|ArrayFormula was not fully calculated when it is needed to be calculated partially in custom engine|Bug
|CELLSNET-60955|"WORKDAY with holidays range spills instead of returning single value" on Workbook.RefreshDynamicArrayFormulas() method|Bug
|CELLSNET-60957|WORKDAY/NETWORKDAYS should not be spilled when startdate/enddate/days is a range|Bug
|CELLSNET-60965|Saving formulas with IFS function generated corrupted xlsb file|Bug
|CELLSNET-60872|"Chart/Picture to image Error!" on Workbook.Save() method|Bug
|CELLSNET-60903|Printing PDF with Scaling true is trimming cell data on Workbook.Save() method|Bug
|CELLSNET-60880|"Header vertical alignment changed from top to center" on Workbook(string, HtmlLoadOptions) method|Bug
|CELLSNET-60783|Some cells of pivot table are filled with gree color|Bug
|CELLSNET-60848|Extra cell areas when converting pivot area to Cell Area|Bug
|CELLSNET-60889|Fill format is not same as MS Excel view after moving pivot field|Bug
|CELLSNET-60891|Image source extension is not kept while converting to xlsx|Bug
|CELLSNET-60925|PivotField.ShowValuesAs: "(next)" is silently treated as "(previous)"|Bug
|CELLSNET-60936|Pivot cache numeric sharedItems truncated to 15 significant digits, creating duplicates and Excel corruption|Bug
|CELLSNET-60942|Workbook.Save to DOCX loses header/footer codes (&P, &N, &D, &A) and cell hyperlinks|Bug
|CELLSNET-60811|"CallStackOverflowException" on Workbook.CalculateFormula() method|Exception
|CELLSNET-60915|"System.OutOfMemoryException" on Chart.ToImage() method after Chart.Calculate() corrupts PlotArea and XLS save|Exception
|CELLSNET-60892|IndexOutOfRangeException when calculating pivot tables with a Years+Months grouped date field has a hidden item|Exception
|CELLSNET-60893|Slicer should not be copied to other workbook via Shapes.AddCopy|Exception
|CELLSNET-60927|IndexOutOfRangeException when grouping pivot field by number.|Exception

## **Public API and Backwards Incompatible Changes**

The following is a list of any changes made to the public API such as added, renamed, removed or deprecated members as well as any non-backward compatible change made to Aspose.Cells for .NET. If you have concerns about any change listed, please raise it on the Aspose.Cells support forum.

### **Adds new property CalculationOptions.RecursionLimit**

The maximum number of cells permitted for recursive calculation. Default value is 200.

### **Obsoletes CalculationOptions.CalcStackSize**

Please use CalculationOptions.RecursionLimit property instead.

### **Adds new class MapChartColorScale**

Represents the Series Color for the Map Chart.

### **Adds new class MapChartColorStop**

Represents the Color Stop of the Series Color for the Map Chart.

### **Adds new class MapChartColorType**

Represents the Type of Series Color for the Map Chart.

### **Adds new property Series.ColorScale**

Represents the Series Color for the Map Chart.

### **Adds new property DocxSaveOptions.ExportHiddenRows**

Indicates whether hidden rows are exported.

### **Adds new property CheckBox.HasShadow**

Indicates whether the Checkbox has 3-D shading.

### **Obsoletes CheckBox.Shadow**

Please use CheckBox.HasShadow property instead.

### **Adds new property ComboBox.HasShadow**

Indicates whether the combobox has 3-D shading.

### **Obsoletes ComboBox.Shadow**

Please use ComboBox.HasShadow property instead.

### **Adds new property GroupBox.HasShadow**

Indicates whether the GroupBox has shadow.

### **Obsoletes GroupBox.Shadow.**

Please use GroupBox.HasShadow property instead.

### **Adds new property ImageType.Wdp**

Represents Wdp image format.

### **Adds new property ListBox.HasShadow**

Indicates whether the ListBox has 3-D shading.

### **Obsoletes ListBox.Shadow**

Please use ListBox.HasShadow property instead.

### **Adds new property RadioButton.HasShadow**

Indicates whether the RadioButton has 3-D shading.

### **Obsoletes RadioButton.Shadow**

Please use RadioButton.HasShadow property instead.

### **Adds new property ScrollBar.HasShadow**

Indicates whether the ScrollBar has 3-D shading.

### **Obsoletes ScrollBar.Shadow**

Please use ScrollBar.HasShadow property instead.

### **Adds new property Shape.Rotation**

Gets and sets the rotation of the shape.

### **Adds new property Shape.IsLockedText**

Indicates whether to allow text editing within this drawing object when the worksheet is protected.

### **Adds new property Shape.ScaleWidth.**

Gets and sets the width scale, in unit of percent of the original picture width. If the shape is not picture, the ScaleWidth property only returns 100.

### **Adds new property Shape.ScaleHeight**

Gets and sets the height scale, in unit of percent of the original picture height. If the shape is not picture, the ScaleHeight property only returns 100.

### **Obsoletes Shape.RotationAngle**

Please use Shape.Rotation property instead.

### **Obsoletes Shape.WidthScale**

Please use Shape.ScaleWidth property instead.

### **Obsoletes Shape.HeightScale.**

Please use Shape.ScaleHeight property instead.

### **Obsoletes Shape.TextBoxOptions**

Please use Shape.TextOptions.Textbox property instead.

### **Adds new property TextBoxOptions.VerticalAlignment**

It corresponds to "Format Shape - Text Options - Text Box - Vertical Alignment" in Excel.

### **Adds new property TextBoxOptions.TextDirection**

Gets or sets the text display direction within a given text body. It corresponds to "Format Shape - Text Options - Text Box - Text direction" in Excel.

### **Obsoletes TextBoxOptions.ShapeTextVerticalAlignment**

Please use TextBoxOptions.VerticalAlignment property instead.

### **Obsoletes TextBoxOptions.ShapeTextDirection.**

Please use TextBoxOptions.TextDirection property instead.

### **Adds new property TextOptions.Line**

Represents the outline format of the text.

### **Adds new property TextOptions.Textbox**

Gets the text information in the shape.

### **Obsoletes TextOptions.Outline**

Please use TextOptions.Line property instead.

### **Adds new Enum HeaderFooterType**

Represents Header and footer types.

### **Adds new method PageSetup.SetHtmlHeaderFooter(HeaderFooterType,Int32,System.String)**

Sets header/footer with HTML string.

### **Adds new property PivotCache.AutoRefresh**

Indicates whether the PivotTable refreshes automatically.

### **Adds new property PivotCache.DataSourceClean**

Indicates whether to clear all existing records from the pivot cache before refresh.

### **Adds new method PivotField.SortBy(SortOrder,System.String,System.String)**

Sorts this pivot field.

### **Obsoleted new property PivotField.CurrentPageItem and adds new property PivotField.PageFilterItem**

Use PivotField.PageFilterItem property instead.

### **Adds new property PivotField.IsMultipleItemSelection and obsoletes PivotField.IsMultipleItemSelectionAllowed property**

Indicates whether multiple items could be selected in the page field. The default value is false.

### **Adds new method PivotFieldCollection.Add(System.String)**

Adds a PivotField Object to the specific type PivotFields.

### **Adds new method PivotFieldCollection.MoveTo(Int32,Int32) and obsoletes method PivotFieldCollection.Move(Int32,Int32)**

Moves a pivot field to a specified position.

### **Adds new property PivotItem.PageFilterAllItems and obsoletes property PivotItem.AllPageItemsIndex**

Represents "all" item for the page filter.

### **Adds new property PivotTableRefreshOption.SignificantDigitsType**

Gets and sets the type of significant digits for outputting numeric values in this workbook. Default value is CellsHelper.SignificantDigitsType.

### **Adds new method Slicer.GetAllItemLabels()**

Retrieves all item labels.

### **Adds new method Slicer.GetItemLabel(Int32)**

Retrieves the label of the specified item.

### **Obsoletes WorkbookDesigner.SortDataSource**

Please simply remove calling this property.

### **Obsoletes WorkbookSettings.DisplayDrawingObjects**

Please use WorkbookSettings.ShapeDisplayType property instead.

### **Adds new property Spinner.HasShadow**

Indicates whether the Spinner has 3-D shading.

### **Removed property Spinner.Shadow**

### **Removed property DocxSaveOptions.SaveAsEditableShaps**

Use property DocxSaveOptions.SaveAsEditableShapes instead.

### **Removed property Shape.GetCharacters**

Gets and sets the rotation of the shape.

Gets or sets the currently displayed page item for this pivot field (page field only).

### **Update property names and values in generated JSON**

Updated some properties in generated JSON across PageSetup, Rows/Columns, DataValidation, AutoFilter, SortState, ConditionalFormats, Tables, and MergedCells to align with the Excel JavaScript API.

