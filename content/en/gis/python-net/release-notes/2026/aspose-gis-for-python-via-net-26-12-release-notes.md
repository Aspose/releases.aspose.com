---
id: "aspose-gis-for-python-via-net-26-12-release-notes"
slug: "aspose-gis-for-python-via-net-26-12-release-notes"
linktitle: "Aspose.GIS for Python via .NET 26.12 Release Notes"
title: "Aspose.GIS for Python via .NET 26.12 Release Notes"
weight: 2612
description: "Aspose.GIS for Python via .NET 26.12 Release Notes – the latest updates and fixes."
type: "repository"
layout: "release"
hideChildren: false
toc: false
family_listing_page_title: "Aspose.GIS for Python via .NET 26.12 Release Notes"
menuItemWithNoContent: false
---

{{% alert color="primary" %}}

This page contains release notes information for [Aspose.GIS for Python via .NET 26.12](https://pypi.org/project/aspose-gis-net/).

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
from datetime import date, time, datetime, timedelta, timezone

from aspose.gis import Dataset, Drivers, FeatureAttribute, AttributeDataType
from aspose.gis.formats.filegdb import FileGdbOptions, FileGdbVersion

path_to_file = "sample.gdb"  # Set path to dataset

with Dataset.create(path_to_file, Drivers.file_gdb) as dataset:
    # Use the new FileGdbVersion.EXTENDED option to write new GdbFieldType values
    options = FileGdbOptions()
    options.version = FileGdbVersion.EXTENDED

    with dataset.create_layer("layer", options) as layer:
        # Now we write AttributeDataType.LONG as Long
        layer.attributes.add(FeatureAttribute("biginteger", AttributeDataType.LONG))

        # Now we write AttributeDataType.DATE as Date
        layer.attributes.add(FeatureAttribute("dateOnlyField", AttributeDataType.DATE))

        # Now we write AttributeDataType.TIME as Time
        layer.attributes.add(FeatureAttribute("timeOnlyField", AttributeDataType.TIME))

        # DATE_TIME_WITH_OFFSET is a new field type
        layer.attributes.add(
            FeatureAttribute("dtOffsetField", AttributeDataType.DATE_TIME_WITH_OFFSET)
        )

        feature = layer.construct_feature()

        feature.set_value("biginteger", 9999999999)
        feature.set_value("dateOnlyField", date(2026, 11, 27))
        feature.set_value("timeOnlyField", time(14, 30, 15))
        feature.set_value(
            "dtOffsetField",
            datetime(2026, 11, 27, 9, 30, 0, tzinfo=timezone(timedelta(hours=3)))
        )

        layer.add(feature)

    with dataset.open_layer("layer") as layer:
        # Read the newly supported fields
        feature = layer[0]

        biginteger: int = feature.get_value("biginteger")
        date_only_field: date = feature.get_value("dateOnlyField")
        time_only_field: time = feature.get_value("timeOnlyField")
        actual: datetime = feature.get_value("dtOffsetField")
{{< /highlight >}}

**GISNET-2206: Fix For Incorrect 'osm_id' and Refactoring OsmXmlWriteLayer**
{{< highlight csharp >}}
from aspose.gis import VectorLayer, Drivers, FeatureAttribute, AttributeDataType
from aspose.gis.geometries import Point, LineString, MultiLineString

path_to_file = "sample.osm"  # Set path to file

point1 = Point(10, 20)
point2 = Point(20, 10)
line = LineString([point1, point2])

with VectorLayer.create(path_to_file, Drivers.osm_xml) as layer:
    layer.attributes.add(FeatureAttribute("osm_id", AttributeDataType.INTEGER))

    feature = layer.construct_feature()
    geometry = MultiLineString()

    # Empty lines will be skipped
    geometry.add(LineString())

    # OSM IDs for points will be generated correctly
    geometry.add(line)

    feature.geometry = geometry
    feature.set_value("osm_id", 1)

    layer.add(feature)
{{< /highlight >}}



