---
id: "aspose-3d-for-java-26-12-release-notes"
slug: "aspose-3d-for-java-26-12-release-notes"
linktitle: "Aspose.3D for Java 26.12 Release Notes"
title: "Aspose.3D for Java 26.12 Release Notes"
weight: 4
description: "Aspose.3D for Java 26.12 Release Notes ? the latest updates and fixes."
type: "repository"
layout: "release"
---

{{% alert color="primary" %}}

This page contains release notes information for Aspose.3D for Java 26.12.

{{% /alert %}}

## **Improvements and Changes**

|**Key**|**Summary**|**Category**|
| :- | :- | :- |
| THREEDNET-1815 | Vulkan late-binding fails under NativeAOT (reflection-based binder init) | Bug |
| THREEDNET-1816 | Vulkan loader cannot be found on modern Linux (libdl.so / libvulkan.so missing) | Bug |
| THREEDNET-1817 | Add macOS binder for Vulkan library loading | Bug |
| THREEDJAVA-413 | Plane(double,double) constructor has private access in the Java jar - public on .NET/Python, ported samples do not compile | Bug |
| THREEDJAVA-414 | Java glTF save ignores SaveOptions.FileSystem - buffer.bin leaks to disk despite MemoryFileSystem (.NET captures it) | Bug |
| THREEDJAVA-412 | LWJGL dependency guidance: 26.11 pairs with LWJGL 3.4.1 (resolved there); stale 3.2.1 pin in build scripts + undocumented LWJGL requirement remain | Bug |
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

### Added new class com.aspose.threed.MeteredAPIException

### Added new members in class com.aspose.threed.AxisSystem
{{< highlight java >}}
/**
 * Constructs a new axis system
 * @param up The up vector of the axis system
 * @param front The front vector of the axis system
 */
com.aspose.threed.AxisSystem(com.aspose.threed.Axis, com.aspose.threed.Axis)
/**
 * Constructs a new axis system
 * @param coordinateSystem The coordinate system used in this axis system
 * @param up The up vector of the axis system
 */
com.aspose.threed.AxisSystem(com.aspose.threed.CoordinateSystem, com.aspose.threed.Axis)
{{< /highlight >}}

### Added new members in class com.aspose.threed.BindPoint
{{< highlight java >}}
/**
 * Initializes a new instance of the BindPoint class.
 * @param scene The scene that contains the animation.
 * @param prop Property.
 */
com.aspose.threed.BindPoint(com.aspose.threed.Scene, com.aspose.threed.Property)
{{< /highlight >}}

### Added new members in class com.aspose.threed.BooleanOperator
{{< highlight java >}}
/**
 * Constructs a new instance of BooleanOperator with two operands
 * @param operation Boolean operation kind
 * @param first Instance of IMeshConvertible, HalfSpace or Node
 * @param second Instance of IMeshConvertible, HalfSpace or Node
 */
com.aspose.threed.BooleanOperator(com.aspose.threed.BooleanOperation, com.aspose.threed.A3DObject, com.aspose.threed.A3DObject)
{{< /highlight >}}

### Added new members in class com.aspose.threed.BoundingBox2D
{{< highlight java >}}
/**
 * Initialize a finite bounding box with given minimum and maximum corner
 * @param minimum The minimum corner
 * @param maximum The maximum corner
 */
com.aspose.threed.BoundingBox2D(com.aspose.threed.Vector2, com.aspose.threed.Vector2)
{{< /highlight >}}

### Added new members in class com.aspose.threed.Box
{{< highlight java >}}
/**
 * Initializes a new instance of the Box class.
 * @param name Name of the box.
 * @param length Length of the box aligned in z-axis.
 * @param width Width of the box aligned in x-axis.
 * @param height Height of the box aligned in y-axis.
 * @param lengthSegments Length segments.
 * @param widthSegments Width segments.
 * @param heightSegments Height segments.
 */
com.aspose.threed.Box(String, double, double, double, int, int, int)
{{< /highlight >}}

### Added new members in class com.aspose.threed.Camera
{{< highlight java >}}
/**
 * Initializes a new instance of the Camera class.
 * @param projectionType Projection type.
 */
com.aspose.threed.Camera(com.aspose.threed.ProjectionType)
/**
 * Initializes a new instance of the Camera class.
 * @param name Name.
 * @param projectionType Projection type.
 */
com.aspose.threed.Camera(String, com.aspose.threed.ProjectionType)
{{< /highlight >}}

### Added new members in class com.aspose.threed.CenterLineProfile
{{< highlight java >}}
/**
 * Constructs a new CenterLineProfile with specified curve as center line.
 * @param curve Center line curve
 */
com.aspose.threed.CenterLineProfile(com.aspose.threed.Curve)
{{< /highlight >}}

### Added new members in class com.aspose.threed.Circle
{{< highlight java >}}
/**
 * Constructor of Circle
 * @param radius The radius of the circle curve.
 */
com.aspose.threed.Circle(double)
{{< /highlight >}}

### Added new members in class com.aspose.threed.CircleShape
{{< highlight java >}}
/**
 * Construct a CircleShape profile with specified radius.
 * @param radius Radius of the circle
 */
com.aspose.threed.CircleShape(double)
{{< /highlight >}}

### Added new members in class com.aspose.threed.Cylinder
{{< highlight java >}}
/**
 * Initializes a new instance of the Cylinder class.
 * @param radiusTop Radius top.
 * @param radiusBottom Radius bottom.
 * @param height Height.
 */
com.aspose.threed.Cylinder(double, double, double)
/**
 * Initializes a new instance of the Cylinder class.
 * @param name The name of this object
 * @param radiusTop Radius of cylinder's top cap.
 * @param radiusBottom Radius of cylinder's bottom cap.
 * @param height Height of the cylinder.
 * @param radialSegments Radial segments of both top and bottom circles..
 * @param heightSegments Height segments.
 * @param openEnded If set to true the cylinder would have no bottom/top caps..
 * @param thetaStart Theta start.
 * @param thetaLength Theta length.
 */
com.aspose.threed.Cylinder(String, double, double, double, int, int, boolean, double, double)
{{< /highlight >}}

### Added new members in class com.aspose.threed.Dish
{{< highlight java >}}
/**
 * Create a new dish instance with specified radius and height
 * @param radius The radius of the dish
 * @param height The height of the dish
 */
com.aspose.threed.Dish(double, double)
{{< /highlight >}}

### Added new members in class com.aspose.threed.DriverException
{{< highlight java >}}
/**
 * Initialize an instance of DriverException with specified native driver error code and message.
 */
com.aspose.threed.DriverException(int, String)
{{< /highlight >}}

### Added new members in class com.aspose.threed.Ellipse
{{< highlight java >}}
/**
 * Constructor of Ellipse
 * @param semiAxis1 Length of the first semi axis
 * @param semiAxis2 Length of the second semi axis
 */
com.aspose.threed.Ellipse(double, double)
{{< /highlight >}}

### Added new members in class com.aspose.threed.FbxSaveOptions
{{< highlight java >}}
/**
 * Initialize a FbxSaveOptions using latest supported version.
 * @param contentType Binary or ASCII
 */
com.aspose.threed.FbxSaveOptions(com.aspose.threed.FileContentType)
{{< /highlight >}}

### Removed members in class com.aspose.threed.FileFormat
{{< highlight java >}}
/**
 * Deprecated.
 */
static final com.aspose.threed.FileFormat ASPOSE3D_WEB
{{< /highlight >}}

### Added new members in class com.aspose.threed.FileStream
{{< highlight java >}}
com.aspose.threed.FileStream(java.io.File, int, int)
{{< /highlight >}}

### Added new members in class com.aspose.threed.FMatrix4
{{< highlight java >}}
/**
 * Constructs matrix from 4 rows.
 * @param r0 R0.
 * @param r1 R1.
 * @param r2 R2.
 * @param r3 R3.
 */
com.aspose.threed.FMatrix4(com.aspose.threed.FVector4, com.aspose.threed.FVector4, com.aspose.threed.FVector4, com.aspose.threed.FVector4)
{{< /highlight >}}

### Added new members in class com.aspose.threed.FVector4
{{< highlight java >}}
/**
 * Initializes a new instance of the FVector4.
 */
com.aspose.threed.FVector4(com.aspose.threed.Vector3)
/**
 * Initializes a new instance of the FVector4.
 * @param x X component
 * @param y Y component
 * @param z Z component
 */
com.aspose.threed.FVector4(float, float, float)
/**
 * Initializes a new instance of the FVector4.
 */
com.aspose.threed.FVector4(java.awt.Color)
{{< /highlight >}}

### Added new members in class com.aspose.threed.HalfSpace
{{< highlight java >}}
/**
 * Constructs a new instance of HalfSpace with given normal vector and a position on the cutter plane;
 */
com.aspose.threed.HalfSpace(com.aspose.threed.Vector3, com.aspose.threed.Vector3)
{{< /highlight >}}

### Added new members in class com.aspose.threed.Int2D
{{< highlight java >}}
/**
 * Construct a 2D int array with given data
 * @param rows Number of rows of the 2D array
 * @param columns Number of columns of the 2D array
 * @param data Array to wrap, Float2D will use this array internally.
 */
com.aspose.threed.Int2D(int, int, int[])
{{< /highlight >}}

### Added new members in class com.aspose.threed.KeyFrame
{{< highlight java >}}
/**
 * Create a new key frame on specified curve
 * @param curve The curve that the key frame will be created on
 * @param time The time position of the key frame
 */
com.aspose.threed.KeyFrame(com.aspose.threed.KeyframeSequence, double)
{{< /highlight >}}

### Added new members in class com.aspose.threed.Matrix4
{{< highlight java >}}
/**
 * Construct Matrix4 from an FMatrix4 instance
 */
com.aspose.threed.Matrix4(com.aspose.threed.FMatrix4)
{{< /highlight >}}

### Added new members in class com.aspose.threed.Metered
{{< highlight java >}}
/**
 * Returns the validated customer token for explicitly copying or saving it.
 */
String getAccessToken()
/**
 * Gets Product name
 * @return Product name
 */
String getProductName()
/**
 * Tries online first, using the supplied token only during a service outage.
 */
void setMeteredKey(String, String, String)
{{< /highlight >}}

### Added new members in class com.aspose.threed.MirroredProfile
{{< highlight java >}}
/**
 * Construct a new MirroredProfile from an existing profile.
 * @param baseProfile The base profile to be mirrored.
 */
com.aspose.threed.MirroredProfile(com.aspose.threed.Profile)
{{< /highlight >}}

### Added new members in class com.aspose.threed.Plane
{{< highlight java >}}
/**
 * Initializes a new instance of the Plane.
 * @param length Length of the plane.
 * @param width Width of the plane.
 */
com.aspose.threed.Plane(double, double)
/**
 * Initializes a new instance of the Plane.
 * @param name Name.
 * @param length Length of the plane.
 * @param width Width of the plane.
 * @param lengthSegments Length segments.
 * @param widthSegments Width segments.
 */
com.aspose.threed.Plane(String, double, double, int, int)
{{< /highlight >}}

### Added new members in class com.aspose.threed.Pyramid
{{< highlight java >}}
/**
 * Construct a new pyramid instance with specified bottom area
 * @param xbottom The x-direction length of the bottom
 * @param ybottom The y-direction length of the bottom
 * @param height The height of the pyramid
 */
com.aspose.threed.Pyramid(double, double, double)
/**
 * Construct a new pyramid instance with specified bottom area and top area and height.
 * @param name The name of the pyramid
 * @param xbottom The x-direction length of the bottom area
 * @param ybottom The y-direction length of the bottom area
 * @param xtop The x-direction length of the top area
 * @param ytop The y-direction length of the top area
 * @param height The height of the pyramid
 */
com.aspose.threed.Pyramid(String, double, double, double, double, double)
{{< /highlight >}}

### Added new members in class com.aspose.threed.RectangleShape
{{< highlight java >}}
/**
 * Constructor of RectangleShape with specified dimension on x and y axis.
 */
com.aspose.threed.RectangleShape(double, double)
{{< /highlight >}}

### Added new members in class com.aspose.threed.RectangularTorus
{{< highlight java >}}
/**
 * Constructor of RectangularTorus
 */
com.aspose.threed.RectangularTorus(String)
{{< /highlight >}}

### Added new members in class com.aspose.threed.RelativeRectangle
{{< highlight java >}}
/**
 * Construct a RelativeRectangle
 */
com.aspose.threed.RelativeRectangle(int, int, int, int)
{{< /highlight >}}

### Added new members in class com.aspose.threed.RenderParameters
{{< highlight java >}}
/**
 * Initialize an instance of PixelFormat
 */
com.aspose.threed.RenderParameters(boolean, int, int, int)
/**
 * Initialize an instance of PixelFormat
 */
com.aspose.threed.RenderParameters(boolean, int, int)
/**
 * Initialize an instance of PixelFormat
 */
com.aspose.threed.RenderParameters(boolean, int)
/**
 * Initialize an instance of PixelFormat
 */
com.aspose.threed.RenderParameters(boolean)
{{< /highlight >}}


### Added new members in class com.aspose.threed.ShaderException
{{< highlight java >}}
/**
 * Constructor of ShaderException
 */
com.aspose.threed.ShaderException(String)
{{< /highlight >}}

### Added new members in class com.aspose.threed.ShaderVariable
{{< highlight java >}}
/**
 * Constructor of ShaderVariable
 * @param shaderStage Which shader stage will this variable be used
 */
com.aspose.threed.ShaderVariable(String, int)
/**
 * Constructor of ShaderVariable
 */
com.aspose.threed.ShaderVariable(String)
{{< /highlight >}}

### Added new members in class com.aspose.threed.Sphere
{{< highlight java >}}
/**
 * Initializes a new instance of the Sphere class with specified radius, width segments and height segments.
 * @param radius Radius of the sphere.
 * @param widthSegments Width segments.
 * @param heightSegments Height segments.
 */
com.aspose.threed.Sphere(double, int, int)
/**
 * Initializes a new instance of the Sphere class.
 * @param name Name.
 * @param radius Radius of the sphere.
 * @param widthSegments Width segments.
 * @param heightSegments Height segments.
 * @param phiStart Phi start.
 * @param phiLength Phi length.
 * @param thetaStart Theta start.
 * @param thetaLength Theta length.
 */
com.aspose.threed.Sphere(String, double, int, int, double, double, double, double)
{{< /highlight >}}

### Added new members in class com.aspose.threed.Torus
{{< highlight java >}}
/**
 * Initializes a new instance of the Torus class.
 * @param radius The radius of the torus.
 * @param tube The radius of the torus' tube.
 * @param arc Arc.
 */
com.aspose.threed.Torus(double, double, double)
/**
 * Initializes a new instance of the Torus class.
 * @param radius The radius of the torus.
 * @param tube The radius of the torus' tube.
 */
com.aspose.threed.Torus(double, double)
{{< /highlight >}}

### Added new members in class com.aspose.threed.TransformBuilder
{{< highlight java >}}
/**
 * Construct a TransformBuilder with initial transform matrix and specified compose order
 */
com.aspose.threed.TransformBuilder(com.aspose.threed.Matrix4, com.aspose.threed.ComposeOrder)
{{< /highlight >}}

### Added new members in class com.aspose.threed.UsdSaveOptions
{{< highlight java >}}
/**
 * Initialize a new UsdSaveOptions with specified USD/USDZ format.
 */
com.aspose.threed.UsdSaveOptions(com.aspose.threed.FileFormat)
{{< /highlight >}}

### Added new members in class com.aspose.threed.Vector2
{{< highlight java >}}
/**
 * Initializes a new instance of the Vector2 struct.
 * @param s S.
 */
com.aspose.threed.Vector2(com.aspose.threed.Vector3)
/**
 * Initializes a new instance of the Vector2 struct.
 * @param s S.
 */
com.aspose.threed.Vector2(double)
{{< /highlight >}}

### Added new members in class com.aspose.threed.Version
{{< highlight java >}}
com.aspose.threed.Version(int, int, int)
{{< /highlight >}}

### Added new members in class com.aspose.threed.VertexElementUserData
{{< highlight java >}}
/**
 * Gets the user data as float values.
 * @return The stored float values, or null if the user data is not a float array
 */
float[] getData2()
/**
 * Sets the user data as float values.
 *   This is the recommended way for scripting languages like Python to attach user
 *   data, because the object-typed getData() property cannot round-trip
 *   values there; the glTF exporter needs a float array to emit the
 *   EXT_mesh_features extension.
 * @param data The float values to store as user data
 */
void setData(float[])
{{< /highlight >}}
