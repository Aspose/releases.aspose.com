---
id: "aspose-gis-for-net-26-12-release-notes"
slug: "aspose-gis-for-net-26-12-release-notes"
linktitle: "Aspose.GIS for .NET 26.12 Release Notes"
title: "Aspose.GIS for .NET 26.12 Release Notes"
weight: 2612
description: "Aspose.GIS for .NET 26.12 Release Notes – the latest updates and fixes."
type: "repository"
layout: "release"
hideChildren: false
toc: false
family_listing_page_title: "Aspose.GIS for .NET 26.12 Release Notes"
menuItemWithNoContent: false
---

{{% alert color="primary" %}}

This page contains release notes information for [Aspose.GIS for .NET 26.12](https://www.nuget.org/packages/Aspose.GIS/26.12.0).

{{% /alert %}}


## **Full List of Issues Covering all Changes in this Release**

|**Key**    |**Summary**                                                                        |**Category**|
|:--------- |:----------------------------------------------------------------------------------|:-----------|
GISNET-2244|Improve OsmXml |Bug         |
GISNET-2245|CSV Improvement |Bug         |
GISNET-2228|Support New Gdb Fields (GdbFieldType from 13-16) |Bug         |
GISNET-2206|Fix For Incorrect 'osm_id' and Refactoring OsmXmlWriteLayer |Bug         |


## **Public API and Backward Incompatible Changes**
Following members have been added:

F:Aspose.Gis.AttributeDataType.DateTimeWithOffset
P:Aspose.Gis.Formats.FileGdb.FileGdbOptions.Version
T:Aspose.Gis.Formats.FileGdb.FileGdbVersion
F:Aspose.Gis.Formats.FileGdb.FileGdbVersion.Classic
F:Aspose.Gis.Formats.FileGdb.FileGdbVersion.Extended



Following members have been removed:

* None



# **Usage examples:**

**GISNET-2244: Improve OsmXml**
{{< highlight csharp >}}
None
{{< /highlight >}}

**GISNET-2245: CSV Improvement**
{{< highlight csharp >}}
None
{{< /highlight >}}

**GISNET-2228: Support New Gdb Fields (GdbFieldType from 13-16)**
{{< highlight csharp >}}
String pathToFile = "sample.gdb"; ; // set path to dataset
using (var dataset = Dataset.Create(pathToFile, Drivers.FileGdb))
{
	//Use new FileGdbVersion.Extended option to write new GdbFieldType
	using (VectorLayer layer = dataset.CreateLayer(pathToFile, new FileGdbOptions { Version = FileGdbVersion.Extended }))
	{
		// now we write AttributeDataType.Long as Long
		layer.Attributes.Add(new FeatureAttribute("biginteger", AttributeDataType.Long));
		// now we write AttributeDataType.Date as Date
		layer.Attributes.Add(new FeatureAttribute("dateOnlyField", AttributeDataType.Date));
		// now we write AttributeDataType.Time as Time
		layer.Attributes.Add(new FeatureAttribute("timeOnlyField", AttributeDataType.Time));
		// DateTimeWithOffset is new field type
		layer.Attributes.Add(new FeatureAttribute("dtOffsetField", AttributeDataType.DateTimeWithOffset));

		Feature feature = layer.ConstructFeature();
		feature.SetValue("biginteger", 9999999999L);
		// DateOnly and TimeOnly were introduced only in .NET 6.
		feature.SetValue("dateOnlyField", new DateOnly(2026, 11, 27));
		feature.SetValue("timeOnlyField", new TimeOnly(14, 30, 15));
		feature.SetValue("dtOffsetField", new DateTimeOffset(2026, 11, 27, 9, 30, 0, TimeSpan.FromHours(3)));
		layer.Add(feature);
	}

	using (VectorLayer layer = dataset.OpenLayer("layer"))
	{
		// we can read these field
		long biginteger = layer[0].GetValue<long>("biginteger");
		// DateOnly and TimeOnly were introduced only in .NET 6.
		DateOnly dateOnlyField = layer[0].GetValue<DateOnly>("dateOnlyField");
		TimeOnly timeOnlyField = layer[0].GetValue<TimeOnly>("timeOnlyField");
		DateTimeOffset actual = layer[0].GetValue<DateTimeOffset>("dtOffsetField");
	}
}
{{< /highlight >}}

**GISNET-2206: Fix For Incorrect 'osm_id' and Refactoring OsmXmlWriteLayer**
{{< highlight csharp >}}
string pathToFile = "sample.osm"; ; // set path to file
var point1 = new Point(10, 20);
var point2 = new Point(20, 10);
var line = new LineString(new[] { point1, point2 });

using (VectorLayer layer = VectorLayer.Create(pathToFile, Drivers.OsmXml))
{
	layer.Attributes.Add(new FeatureAttribute("osm_id", AttributeDataType.Integer));

	Feature feature = layer.ConstructFeature();
	var geometry = new MultiLineString();
	// empty line will skip
	geometry.Add(new LineString());
	// osm_id for point will generate correctly
	geometry.Add(line);
	feature.Geometry = geometry;
	feature.SetValue("osm_id", 1);
	layer.Add(feature);
}
{{< /highlight >}}



