---
id: "aspose-3d-for-net-26-12-release-notes"
slug: "aspose-3d-for-net-26-12-release-notes"
linktitle: "Aspose.3D for .NET 26.12 Release Notes"
title: "Aspose.3D for .NET 26.12 Release Notes"
weight: 4
description: "Aspose.3D for .NET 26.12 Release Notes ? the latest updates and fixes."
type: "repository"
layout: "release"
---

{{% alert color="primary" %}}

This page contains release notes information for Aspose.3D for .NET 26.12.

{{% /alert %}}

## **Improvements and Changes**

|**Key**|**Summary**|**Category**|
| :- | :- | :- |
| THREEDNET-1815 | Vulkan late-binding fails under NativeAOT (reflection-based binder init) | Bug |
| THREEDNET-1816 | Vulkan loader cannot be found on modern Linux (libdl.so / libvulkan.so missing) | Bug |
| THREEDNET-1817 | Add macOS binder for Vulkan library loading | Bug |
| THREEDNET-1801 | IFC import fails on real-world Revit files (house.ifc / house2.ifc): ImportException: Unexpected token found in the EXPRESS file | Bug |
| THREEDNET-1802 | NurbsSurface.ToMesh() throws IndexOutOfRangeException when knot vectors use the unique-knot + multiplicity form | Bug |
| THREEDNET-1804 | Sphere.ToMesh() produces a non-manifold mesh (duplicated seam and pole vertices) | Bug |
| THREEDNET-1805 | Box.ToMesh() with per-axis segments produces a non-manifold mesh (near-duplicate vertices across face boundaries) | Bug |
| THREEDNET-1803 | Audit ToMesh manifoldness of all built-in primitives and extrusion entities | Task |
| THREEDNET-1806 | USDA exporter writes ERROR placeholder for FVector list attributes and USD import crashes on primitive customData roundtrip | Bug |
| THREEDNET-1809 | IFC node transforms are implemented incorrectly (mapping target ignored, skewed cartesian transformation operator, degenerate axis placement) | Bug |
| THREEDNET-1810 | STEP import produces corrupted polygons for faces containing reversed oriented edges | Bug |
| THREEDNET-1807 | Improve STEP format import support | New Feature |
| THREEDNET-1808 | Harden the 2D polygon boolean engine (Utilities/Polygon.cs) | Improvement |
| THREEDNET-1795 | Mesh.DoBoolean crashes for Intersect and Sub operations | Bug |
| THREEDNET-1796 | BooleanOperator(op, node, node) constructor crashes even for BooleanOperation.Add | Bug |
| THREEDNET-1797 | 3MF export crashes when node entity is a primitive instead of a mesh | Bug |
| THREEDNET-1798 | glTF 2.0 export silently drops skin deformers (no skins/JOINTS_0/WEIGHTS_0) | Bug |
| THREEDNET-1799 | PolygonModifier.Triangulate(Scene) corrupts polygon indices - every Scene.Save afterwards throws (Triangulate(Mesh) works) | Bug |

## API Changes ##

### Added new members in class Aspose.ThreeD.Entities.VertexElementUserData
{{< highlight csharp >}}
/// <summary>
/// Gets the user data as float values.
/// </summary>
float[] GetData()
void SetData(float[])
{{< /highlight >}}

### Removed members in class Aspose.ThreeD.FileFormat
{{< highlight csharp >}}
/// <summary>
/// Aspose.3D Web format.
/// </summary>
static readonly FileFormat Aspose3DWeb
{{< /highlight >}}

### Added new members in class Aspose.ThreeD.Metered
{{< highlight csharp >}}
/// <summary>
/// Returns the validated customer token for explicitly copying or saving it.
/// </summary>
string GetAccessToken()
string GetProductName()
/// <summary>
/// Tries online first, using the supplied token only during a service outage.
/// </summary>
void SetMeteredKey(string, string, string)
{{< /highlight >}}

### Added new members in class Aspose.ThreeD.Utilities.FVector4
{{< highlight csharp >}}
/// <summary>
/// Initializes a new instance of the FVector4.
/// </summary>
FVector4(Color)
{{< /highlight >}}
