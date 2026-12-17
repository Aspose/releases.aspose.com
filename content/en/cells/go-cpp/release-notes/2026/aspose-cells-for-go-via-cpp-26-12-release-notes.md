---
id: "aspose-cells-for-go-via-cpp-26-12-release-notes"
slug: "aspose-cells-for-go-via-cpp-26-12-release-notes"
linktitle: "Aspose.Cells for Go via C++ 26.12 Release Notes"
title: "Aspose.Cells for Go via C++ 26.12 Release Notes"
weight: 1
description: "Aspose.Cells for Go via C++ 26.12 Release Notes – latest updates, enhancements, new features, improvements, and fixes."
type: "repository"
layout: "release"
family_listing_page_title: "Aspose.Cells for Go via C++ 26.12 Release Notes"
keywords: "Aspose.Cells for Go via C++ 26.12 Release Notes, Aspose.Cells for Go via C++ 26.12 updates and fixes"
---

{{% alert color="primary" %}} 

This page contains release notes for Aspose.Cells for Go via C++ 26.12.0.

{{% /alert %}}

|**Key**|**Summary**|**Category**|
| :- | :- | :- |
|CELLSCPP-1288|Upgrade ICU to 77.1|Improvement|
|CELLSCPP-1295|Comment.SetAuthor(nullptr) causes crash|Bug|
|CELLSNET-60858|Fix the issue with abnormal shadow rendering.|Bug|
|CELLSNET-60811|"CallStackOverflowException" on Workbook.CalculateFormula() method|Exception|
|CELLSNET-60905|Saving XLSB file with option XlsbSaveOptions.ExportAllColumnIndexes=false caused disordered data or corrupted file|Bug|
|CELLSNET-60929|VLOOKUP returns wrong value when the lookup key has 3+ consecutive * followed by more text (regression in 26.9.0)|Bug|
|CELLSNET-60933|Formula in re-saved XLSB was calculated as #VALUE! in ms excel|Bug|
|CELLSNET-60939|ArrayFormula was not fully calculated when it is needed to be calculated partially in custom engine|Bug|
|CELLSNET-60955|"WORKDAY with holidays range spills instead of returning single value" on Workbook.RefreshDynamicArrayFormulas() method|Bug|
|CELLSNET-60957|WORKDAY/NETWORKDAYS should not be spilled when startdate/enddate/days is a range|Bug|
|CELLSNET-60965|Saving formulas with IFS function generated corrupted xlsb file|Bug|
|CELLSNET-60872|"Chart/Picture to image Error!" on Workbook.Save() method|Bug|
|CELLSNET-60915|"System.OutOfMemoryException" on Chart.ToImage() method after Chart.Calculate() corrupts PlotArea and XLS save|Exception|
|CELLSNET-60937|Support setting color scales for the Map chart|Improvement|
|CELLSNET-60903|Printing PDF with Scaling true is trimming cell data on Workbook.Save() method|Bug|
|CELLSNET-60880|"Header vertical alignment changed from top to center" on Workbook(string, HtmlLoadOptions) method|Bug|
|CELLSNET-60912|Support converting HTML ruby elements to Excel phonetic guides|New Feature|
|CELLSNET-60778|Add option to fully omit hidden rows in DOCX export|New Feature|
|CELLSNET-60783|Some cells of pivot table are filled with gree color|Bug|
|CELLSNET-60844|Support autofresh property of pivot table|Improvement|
|CELLSNET-60848|Extra cell areas when converting pivot area to Cell Area|Bug|
|CELLSNET-60889|Fill format is not same as MS Excel view after moving pivot field|Bug|
|CELLSNET-60890|Move pivot item  when changing order of pivot data field|Improvement|
|CELLSNET-60891|Image source extension is not kept while converting to xlsx|Bug|
|CELLSNET-60892|IndexOutOfRangeException when calculating pivot tables with a Years+Months grouped date field has a hidden item|Exception|
|CELLSNET-60893|Slicer should not be copied to other workbook via Shapes.AddCopy|Exception|
|CELLSNET-60925|PivotField.ShowValuesAs: "(next)" is silently treated as "(previous)"|Bug|
|CELLSNET-60927|IndexOutOfRangeException when grouping pivot field by number.|Exception|
|CELLSNET-60936|Pivot cache numeric sharedItems truncated to 15 significant digits, creating duplicates and Excel corruption|Bug|
|CELLSNET-60942|Workbook.Save to DOCX loses header/footer codes (&P, &N, &D, &A) and cell hyperlinks|Bug|
|CELLSNET-60952|Support exporting image of header or footer to docx|Improvement|
|CELLSNET-60954|Enhancement for processing html header footer smart marker.|Improvement|

## **Public API and Backwards Incompatible Changes**

The following is a list of any changes made to the public API such as added, renamed, removed or deprecated members as well as any non-backward compatible change made to Aspose.Cells for Go via C++. If you have concerns about any change listed, please raise it on the Aspose.Cells support forum.


### **Adds some methods in CalculationOptions class.**

Checks whether options defined in this instance are same with another one

{{% alert color="primary" %}}

func (instance *CalculationOptions) Equals(obj *Object) (bool, error)

{{% /alert %}}

The maximum number of cells permitted for recursive calculation. Default value is 200.

{{% alert color="primary" %}}

func (instance *CalculationOptions) GetRecursionLimit() (int32, error)

func (instance *CalculationOptions) SetRecursionLimit(value int32) error

{{% /alert %}}

### **Adds new class MapChartColorScale.**

Encapsulates the object that represents the Series Color for the Map Chart.

### **Adds new class MapChartColorStop.**

Encapsulates the Color Stop of the Series Color for the Map Chart.

### **Adds new enum MapChartColorType.**

Represents the Type of Series Color for the Map Chart.

### **Adds one method in Series class.**

Represents the Series Color for the Map Chart.

{{% alert color="primary" %}}

func (instance *Series) GetColorScale() (*MapChartColorScale, error)

{{% /alert %}}

### **Adds two methods in DocxSaveOptions class.**

Indicates whether hidden rows are exported.

{{% alert color="primary" %}}

func (instance *DocxSaveOptions) GetExportHiddenRows() (bool, error)

func (instance *DocxSaveOptions) SetExportHiddenRows(value bool) error

{{% /alert %}}

### **Adds and obsoletes some methods in CheckBox class.**

Add:

Indicates whether the Checkbox has 3-D shading.

{{% alert color="primary" %}}

func (instance *CheckBox) GetHasShadow() (bool, error)

func (instance *CheckBox) SetHasShadow(value bool) error

{{% /alert %}}

Obsoletes:

Please use CheckBox.GetHasShadow()/CheckBox.SetHasShadow(bool) methods instead.

{{% alert color="primary" %}}

func (instance *CheckBox) GetShadow() (bool, error)

func (instance *CheckBox) SetShadow(value bool) error

{{% /alert %}}

### **Adds and obsoletes some methods in ComboBox class.**

Add:

Indicates whether the combobox has 3-D shading.

{{% alert color="primary" %}}

func (instance *ComboBox) GetHasShadow() (bool, error)

func (instance *ComboBox) SetHasShadow(value bool) error

{{% /alert %}}

Obsoletes:

Please use ComboBox.GetHasShadow()/ComboBox.SetHasShadow(bool) methods instead.

{{% alert color="primary" %}}

func (instance *ComboBox) GetShadow() (bool, error)

func (instance *ComboBox) SetShadow(value bool) error

{{% /alert %}}

### **Adds and obsoletes some methods in GroupBox class.**

Add:

Indicates whether the Checkbox has 3-D shading.

{{% alert color="primary" %}}

func (instance *GroupBox) GetHasShadow() (bool, error)

func (instance *GroupBox) SetHasShadow(value bool) error

{{% /alert %}}

Obsoletes:

Please use GroupBox.GetHasShadow()/GroupBox.SetHasShadow(bool) methods instead.

{{% alert color="primary" %}}

func (instance *GroupBox) GetShadow() (bool, error)

func (instance *GroupBox) SetShadow(value bool) error

{{% /alert %}}

### **Adds new enum member ImageType_Wdp.**

Weppy image format

### **Adds and obsoletes some methods in ListBox class.**

Add:

Indicates whether the ListBox has 3-D shading.

{{% alert color="primary" %}}

func (instance *ListBox) GetHasShadow() (bool, error)

func (instance *ListBox) SetHasShadow(value bool) error

{{% /alert %}}

Obsoletes:

Please use ListBox.GetHasShadow()/ListBox.SetHasShadow(bool) methods instead.

{{% alert color="primary" %}}

func (instance *ListBox) GetShadow() (bool, error)

func (instance *ListBox) SetShadow(value bool) error

{{% /alert %}}

### **Adds and obsoletes some methods in RadioButton class.**

Add:

Indicates whether the RadioButton has 3-D shading.

{{% alert color="primary" %}}

func (instance *RadioButton) GetHasShadow() (bool, error)

func (instance *RadioButton) SetHasShadow(value bool) error

{{% /alert %}}

Obsoletes:

Please use RadioButton.GetHasShadow()/RadioButton.SetHasShadow(bool) methods instead.

{{% alert color="primary" %}}

func (instance *RadioButton) GetShadow() (bool, error)

func (instance *RadioButton) SetShadow(value bool) error

{{% /alert %}}

### **Adds and obsoletes some methods in ScrollBar class.**

Add:

Indicates whether the ScrollBar has 3-D shading.

{{% alert color="primary" %}}

func (instance *ScrollBar) GetHasShadow() (bool, error)

func (instance *ScrollBar) SetHasShadow(value bool) error

{{% /alert %}}

Obsoletes:

Please use ScrollBar.GetHasShadow()/ScrollBar.SetHasShadow(bool) methods instead.

{{% alert color="primary" %}}

func (instance *ScrollBar) GetShadow() (bool, error)

func (instance *ScrollBar) SetShadow(value bool) error

{{% /alert %}}

### **Adds and obsoletes some methods in Shape class.**

Add:

Gets and sets the rotation of the shape.

{{% alert color="primary" %}}

func (instance *Shape) GetRotation() (float64, error)

func (instance *Shape) SetRotation(value float64) error

{{% /alert %}}

Indicates whether to allow text editing within this drawing object when the worksheet is protected.

{{% alert color="primary" %}}

func (instance *Shape) IsLockedText() (bool, error)

func (instance *Shape) SetIsLockedText(value bool) error

{{% /alert %}}

Gets and sets the width scale, in unit of percent of the original picture width. If the shape is not picture ,the ScaleWidth property only returns 100;

{{% alert color="primary" %}}

func (instance *Shape) GetScaleWidth() (int32, error)

func (instance *Shape) SetScaleWidth(value int32) error

{{% /alert %}}

Gets and sets the height scale,in unit of percent of the original picture height. If the shape is not picture ,the ScaleHeight property only returns 100;

{{% alert color="primary" %}}

func (instance *Shape) GetScaleHeight() (int32, error)

func (instance *Shape) SetScaleHeight(value int32) error

{{% /alert %}}

Obsoletes:

Please use Shape.GetRotation()/Shape.SetRotation(float64) methods instead.

{{% alert color="primary" %}}

func (instance *Shape) GetRotationAngle() (float64, error)

func (instance *Shape) SetRotationAngle(value float64) error

{{% /alert %}}

Please use Shape.GetScaleWidth()/Shape.SetScaleWidth(int32) methods instead.

{{% alert color="primary" %}}

func (instance *Shape) GetWidthScale() (int32, error)

func (instance *Shape) SetWidthScale(value int32) error

{{% /alert %}}

Please use Shape.GetScaleHeight()/Shape.SetScaleHeight(int32) methods instead.

{{% alert color="primary" %}}

func (instance *Shape) GetHeightScale() (int32, error)

func (instance *Shape) SetHeightScale(value int32) error

{{% /alert %}}

Please use Shape.TextOptions.Textbox property instead.

{{% alert color="primary" %}}

func (instance *Shape) GetTextBoxOptions() (*TextBoxOptions, error)

{{% /alert %}}

### **Adds and obsoletes some methods in Spinner class.**

Add:

Indicates whether the Spinner has 3-D shading.

{{% alert color="primary" %}}

func (instance *Spinner) GetHasShadow() (bool, error)

func (instance *Spinner) SetHasShadow(value bool) error

{{% /alert %}}

Obsoletes:

Please use Spinner.GetHasShadow()/Spinner.SetHasShadow(bool) methods instead.

{{% alert color="primary" %}}

func (instance *Spinner) GetShadow() (bool, error)

func (instance *Spinner) SetShadow(value bool) error

{{% /alert %}}

### **Adds and obsoletes some methods in TextBoxOptions class.**

Add:

It corresponds to "Format Shape - Text Options - Text Box - Vertical Alignment" in Excel.

{{% alert color="primary" %}}

func (instance *TextBoxOptions) GetVerticalAlignment() (ShapeTextVerticalAlignmentType, error)

func (instance *TextBoxOptions) SetVerticalAlignment(value ShapeTextVerticalAlignmentType) error

{{% /alert %}}

Gets or sets the text display direction within a given text body. It corresponds to "Format Shape - Text Options - Text Box - Text direction" in Excel

{{% alert color="primary" %}}

func (instance *TextBoxOptions) GetTextDirection() (TextVerticalType, error)

func (instance *TextBoxOptions) SetTextDirection(value TextVerticalType) error

{{% /alert %}}

Obsoletes:

Please use TextBoxOptions.GetVerticalAlignment()/TextBoxOptions.SetVerticalAlignment(ShapeTextVerticalAlignmentType) methods instead.

{{% alert color="primary" %}}

func (instance *TextBoxOptions) GetShapeTextVerticalAlignment() (ShapeTextVerticalAlignmentType, error)

func (instance *TextBoxOptions) SetShapeTextVerticalAlignment(value ShapeTextVerticalAlignmentType) error

{{% /alert %}}

Please use TextBoxOptions.GetTextDirection()/TextBoxOptions.SetTextDirection(TextVerticalType) methods instead.

{{% alert color="primary" %}}

func (instance *TextBoxOptions) GetShapeTextDirection() (TextVerticalType, error)

func (instance *TextBoxOptions) SetShapeTextDirection(value TextVerticalType) error

{{% /alert %}}

### **Adds and obsoletes some methods in TextOptions class.**

Add:

Represents the outline format of the text.

{{% alert color="primary" %}}

func (instance *TextOptions) GetLine() (*LineFormat, error)

{{% /alert %}}

Gets the text information in the shape

{{% alert color="primary" %}}

func (instance *TextOptions) GetTextbox() (*TextBoxOptions, error)

{{% /alert %}}

Obsoletes:

Please use TextOptions.GetLine() method instead.

{{% alert color="primary" %}}

func (instance *TextOptions) GetOutline() (*LineFormat, error)

{{% /alert %}}

### **Adds new enum HeaderFooterType.**

Represents Header and footer types.

### **Adds some methods in PageSetup class.**

Sets section header/footer content with HTML rich text.

{{% alert color="primary" %}}

func (instance *PageSetup) SetHtmlHeaderFooter(type_ HeaderFooterType, section int32, htmlscripts string) error

{{% /alert %}}

### **Adds some methods in PivotCache class.**

Gets or sets a value indicating whether the PivotTable refreshes automatically.

{{% alert color="primary" %}}

func (instance *PivotCache) GetAutoRefresh() (bool, error)

func (instance *PivotCache) SetAutoRefresh(value bool) error

{{% /alert %}}

Gets or sets a value indicating whether to clear all existing records from the pivot cache before refresh.

{{% alert color="primary" %}}

func (instance *PivotCache) GetDataSourceClean() (bool, error)

func (instance *PivotCache) SetDataSourceClean(value bool) error

{{% /alert %}}

### **Adds and obsoletes some methods in PivotField class.**

Add:

Sorts this pivot field.

{{% alert color="primary" %}}

func (instance *PivotField) SortBy_SortOrder_String_String(sorttype SortOrder, fieldsortedby string, cellname string) error

{{% /alert %}}

Indicates whether multiple items could be selected in the page field. The default value is false.

{{% alert color="primary" %}}

func (instance *PivotField) IsMultipleItemSelection() (bool, error)

func (instance *PivotField) SetIsMultipleItemSelection(value bool) error

{{% /alert %}}

Identifies the selected entry for the page filter. If equal to PivotItem.PageFilterAllItems, all items are selected.

{{% alert color="primary" %}}

func (instance *PivotField) GetPageFilterItem() (int32, error)

func (instance *PivotField) SetPageFilterItem(value int32) error

{{% /alert %}}

Obsoletes:

Please use PivotField.GetPageFilterItem()/PivotField.SetPageFilterItem(int32) methods instead.

{{% alert color="primary" %}}

func (instance *PivotField) GetCurrentPageItem() (int32, error)

func (instance *PivotField) SetCurrentPageItem(value int32) error

{{% /alert %}}

Please use PivotField.IsMultipleItemSelection()/PivotField.SetIsMultipleItemSelection(bool) methods instead.

{{% alert color="primary" %}}

func (instance *PivotField) IsMultipleItemSelectionAllowed() (bool, error)

func (instance *PivotField) SetIsMultipleItemSelectionAllowed(value bool) error

{{% /alert %}}

### **Adds and obsoletes some methods in PivotFieldCollection class.**

Add:

Adds a PivotField Object to the specific type PivotFields.

{{% alert color="primary" %}}

func (instance *PivotFieldCollection) Add_String(basefieldname string) (int32, error)

{{% /alert %}}

Moves the PivotField from current position to destination position

{{% alert color="primary" %}}

func (instance *PivotFieldCollection) MoveTo(currpos int32, destpos int32) error

{{% /alert %}}

Obsoletes:

Please use PivotField.MoveTo() method instead.

{{% alert color="primary" %}}

func (instance *PivotFieldCollection) Move(currPos int32, destPos int32) error

{{% /alert %}}

### **Adds two methods in PivotTableRefreshOption class.**

Gets and sets the type of significant digits for outputting numeric values in this workbook. Default value is CellsHelper.SignificantDigitsType.

{{% alert color="primary" %}}

func (instance *PivotTableRefreshOption) GetSignificantDigitsType() (SignificantDigitsType, error)

func (instance *PivotTableRefreshOption) SetSignificantDigitsType(value SignificantDigitsType) error

{{% /alert %}}

### **Adds two methods in Slicer class.**

Gets all labels of slicer items

{{% alert color="primary" %}}

func (instance *Slicer) GetAllItemLabels() ([]string, error)

{{% /alert %}}

Gets all labels of slicer items

{{% alert color="primary" %}}

func (instance *Slicer) GetItemLabel(index int32) (string, error)

{{% /alert %}}

### **Obsoletes one method in WorkbookSettings class.**

Please use WorkbookSettings.GetShapeDisplayType()/WorkbookSettings.SetShapeDisplayType(ShapeDisplayType) methods instead.

{{% alert color="primary" %}}

func (instance *WorkbookSettings) GetDisplayDrawingObjects() (DisplayDrawingObjects, error)

func (instance *WorkbookSettings) SetDisplayDrawingObjects(value DisplayDrawingObjects) error

{{% /alert %}}



