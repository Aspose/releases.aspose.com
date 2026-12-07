---
id: "aspose-psd-for-net-26-12-release-notes"
slug: "aspose-psd-for-net-26-12-release-notes"
linktitle: "Aspose.PSD for .NET 26.12 - Release Notes"
title: "Aspose.PSD for .NET 26.12 - Release Notes"
weight: -12
description: "Aspose.PSD for .NET 26.12 - Release Notes – the latest updates and fixes."
type: "repository"
layout: "release"
hideChildren: false
toc: false
family_listing_page_title: "Aspose.PSD for .NET 26.12 - Release Notes"
menuItemWithNoContent: false
---

{{% alert color="primary" %}}

This page contains release notes for [Aspose.PSD for .NET 26.12](https://www.nuget.org/packages/Aspose.PSD/)

{{% /alert %}}

| **Key**     | **Summary**                                                                               | **Category** |
|:------------|:------------------------------------------------------------------------------------------|:-------------|
| PSDNET-2919 | Implement rendering functionality for Emboss smart filter.                                | Feature |
| PSDNET-2885 | Add support for Contour element for Bevel&Emboss effect.                                  | Feature |
| PSDNET-2902 | Add support for Texture element for Bevel&Emboss effect.                                  | Feature |
| PSDNET-950 | Add cancellation token support to the Load and Save Options.                              | Feature |
| PSDNET-1899 | The specified combination of color mode and compression method are not supported.         | Bug |


## **Public API Changes**
# **Added APIs:**
- T:Aspose.PSD.CancelToken
- M:Aspose.PSD.CancelToken.#ctor
- P:Aspose.PSD.CancelToken.IsCancellationRequested
- M:Aspose.PSD.CancelToken.Cancel
- M:Aspose.PSD.CancelToken.ThrowIfCancellationRequested
- P:Aspose.PSD.ImageOptionsBase.CancelToken
- P:Aspose.PSD.LoadOptions.CancelToken
- T:Aspose.PSD.CoreExceptions.CancelRequestedException
- M:Aspose.PSD.CoreExceptions.CancelRequestedException.#ctor(System.String)
- M:Aspose.PSD.CoreExceptions.CancelRequestedException.#ctor(System.String,System.Exception)

# **Removed APIs:**
- None


## **Usage examples:**

**PSDNET-2919. Implement rendering functionality for Emboss smart filter.**

{{< highlight csharp >}}
string sourceFile = Path.Combine(baseFolder, "no_filter.psd");
string outputFile = Path.Combine(outputFolder, "output_no_filter.png");

using (var image = (PsdImage)Image.Load(sourceFile, new PsdLoadOptions { LoadEffectsResource = true }))
{
    SmartObjectLayer smartObj = (SmartObjectLayer)image.Layers[1];

    EmbossSmartFilter emboss = new EmbossSmartFilter
    {
        Angle = 45,
        Height = 2,
        Amount = 70
    };

    emboss.Apply(smartObj);
    smartObj.SmartFilters.UpdateResourceValues();
    smartObj.UpdateModifiedContent();

    image.Save(outputFile, new PngOptions { ColorType = PngColorType.TruecolorWithAlpha });
}
{{< /highlight >}}

**PSDNET-2885. Add support for Contour element for Bevel&Emboss effect.**

{{< highlight csharp >}}
string sourceFile = Path.Combine(baseFolder, "file_ringdouble.psd");
string outputFilePng = Path.Combine(outputFolder, "output_ringdouble.png");

using (var psdImage = (PsdImage)Image.Load(sourceFile, new PsdLoadOptions { LoadEffectsResource = true }))
{
    psdImage.Save(outputFilePng, new PngOptions { ColorType = PngColorType.TruecolorWithAlpha });
}
{{< /highlight >}}

**PSDNET-2902. Add support for Texture element for Bevel&Emboss effect.**

{{< highlight csharp >}}
string sourceFile = Path.Combine(baseFolder, "file.psd");
string outputFilePng = Path.Combine(outputFolder, "output.png");

using (var psdImage = (PsdImage)Image.Load(sourceFile, new PsdLoadOptions { LoadEffectsResource = true }))
{
    psdImage.Save(outputFilePng, new PngOptions { ColorType = PngColorType.TruecolorWithAlpha });
}
{{< /highlight >}}

**PSDNET-1899. The specified combination of color mode and compression method are not supported.**

{{< highlight csharp >}}
var bits = new short[]
{
   8,
   16
};

foreach (var bit in bits)
{
    string sourceFile = Path.Combine(baseFolder, "0479pr-1Color-" + bit + "bit.psd");
    string outputFile = Path.Combine(outputFolder, "output_PSDNET1899_" + bit + "bit.png");
    string outputFilePsd = Path.Combine(outputFolder, "output_PSDNET1899_" + bit + "bit.psd");

    // Test loading and saving with default options
    using (Image image = Image.Load(sourceFile))
    {
        // Conversion to Png
        image.Save(outputFile, new PngOptions() { ColorType = PngColorType.TruecolorWithAlpha });

        // Conversion to PSD with RGB mode
        image.Save(outputFilePsd, new PsdOptions() { ColorMode = ColorModes.Rgb, ChannelBitsCount = bit });
    }            
}
{{< /highlight >}}

**PSDNET-950. Add cancellation token support to the Load and Save Options.**

{{< highlight csharp >}}

public static void LoadCancelToken()
{
	// Please note, using of Thread in this test is not good solution.
	// Thread is used for our internal pipelines. You can use any other implementation.
	string sourceZip = Path.Combine(baseFolder, "PRUEBA_PSB_COMPRESSED.zip");
	var folder = Path.GetDirectoryName(sourceZip);

	using (var archive = new Aspose.Zip.ZipFile(sourceZip))
	{
		archive.ExtractAll(folder, true);
	}

	string sourceFile = Path.Combine(baseFolder, "PRUEBA_PSB_COMPRESSED.psb");

	var loadLog = new StringBuilder();
	var loadToken = new CancelToken();
	var loadOpt = new PsdLoadOptions() { CancelToken = loadToken };

	var loadStarted = new ManualResetEvent(false);
	var loadCanceled = new ManualResetEvent(false);
	var loadExceptionObtainedOrLoadingComplete = new ManualResetEvent(false);

	PsdImage loadedImage = null;
	bool loadCancelRequestedExceptionThrown = false;
	string errorMessage = string.Empty;

	// Thread 1: Opens the file
	var loadThread = new Thread(new ThreadStart(() =>
	{
		try
		{
			loadStarted.Set();
			loadLog.AppendLine("Starting load...");

			using (loadedImage = (PsdImage)Image.Load(sourceFile, loadOpt))
			{
				loadCancelRequestedExceptionThrown = false;
				loadLog.AppendLine("Loading is complete");
			}
			loadExceptionObtainedOrLoadingComplete.Set();
		}
		catch (Exception e)
		{
			loadCancelRequestedExceptionThrown = true;
			loadLog.AppendLine("Loading exception thrown");
			loadExceptionObtainedOrLoadingComplete.Set();

			var ex = FindCancelRequestedException(e);
			if (ex == null)
			{
				errorMessage = "Test failed not with Cancel Exception";
			}

			if (!ex.Message.Contains("Loading"))
			{
				errorMessage = "Test with Cancel request Exception, but with the incorrect message";
			}
		}
	}));

	// Thread 2: Cancels the opening
	var cancelLoadThread = new Thread(new ThreadStart(() =>
	{
		loadStarted.WaitOne();
		loadLog.AppendLine("Cancelling load...");
		loadToken.Cancel();
		loadLog.AppendLine("Loading has been canceled");
		loadCanceled.Set();
	}));


	cancelLoadThread.Start();
	loadThread.Start();

	loadCanceled.WaitOne();
	loadExceptionObtainedOrLoadingComplete.WaitOne();
	Console.WriteLine(loadLog.ToString());

	if (!loadCancelRequestedExceptionThrown)
	{
		throw new Exception("Loading of file was completed, but should be thrown CancelRequestedException");
	}

	if (!string.IsNullOrEmpty(errorMessage))
	{
		throw new Exception(errorMessage);
	}

	// These files are not needed. The input zip-archive stays
	File.Delete(sourceFile);
}	

public static void SaveCancelToken() 
{
	// Please note, using of Thread in this test is not good solution.
	// Thread is used for our internal pipelines. You can use any other implementation.
	string sourceZip = Path.Combine(baseFolder, "PRUEBA_PSB_COMPRESSED.zip");
	var folder = Path.GetDirectoryName(sourceZip);

	using (var archive = new Aspose.Zip.ZipFile(sourceZip))
	{
		archive.ExtractAll(folder, true);
	}

	string sourceFile = Path.Combine(baseFolder, "PRUEBA_PSB_COMPRESSED.psb");
	string outputFile = Path.Combine(outputFolder, "PRUEBA_PSB_COMPRESSED.psb");

	// Testing of Cancellation on Saving of PSD
	var saveLog = new StringBuilder();
	var saveToken = new CancelToken();
	bool saveCancelRequestedExceptionThrown = false;

	var saveStarted = new ManualResetEvent(false);
	var saveCanceled = new ManualResetEvent(false);
	var fileClosed = new ManualResetEvent(false);
	var saveExceptionObtainedOrSavingComplete = new ManualResetEvent(false);
	string errorMessage = string.Empty;

	// Thread 1: Saves the file 
	var saveThread = new Thread(new ThreadStart(() =>
	{
		using (PsdImage loadedImage = (PsdImage)Image.Load(sourceFile))
		{
			try
			{
				saveLog.AppendLine("Starting saving");
				saveStarted.Set();
				loadedImage.Save(outputFile, new PsdOptions() { PsdVersion = PsdVersion.Psb, CancelToken = saveToken });
				saveLog.AppendLine("Saving completed");
				saveCancelRequestedExceptionThrown = false;
				saveExceptionObtainedOrSavingComplete.Set();
			}
			catch (Exception e)
			{
				saveCancelRequestedExceptionThrown = true;
				saveLog.AppendLine("Saving exception thrown");
				saveExceptionObtainedOrSavingComplete.Set();

				var ex = FindCancelRequestedException(e);
				if (ex == null)
				{
					errorMessage = "Test failed not with Cancel Exception";
					return;
				}

				if (!ex.Message.Contains("Saving/Export"))
				{
					errorMessage = "Test with Cancel request Exception, but with the incorrect message";
					return;
				}
			}
		}

		fileClosed.Set();
	}));

	// Thread 2: Cancels the saving
	var cancelSaveThread = new Thread(new ThreadStart(() =>
	{
		saveStarted.WaitOne();

		// Saving takes a long time, so we can add sleep
		Thread.Sleep(1000);
		saveLog.AppendLine("Cancelling save...");
		saveToken.Cancel();
		saveLog.AppendLine("Saving cancelled");
		saveCanceled.Set();

	}));
	cancelSaveThread.Start();
	saveThread.Start();

	saveCanceled.WaitOne();
	saveExceptionObtainedOrSavingComplete.WaitOne();

	Console.WriteLine(saveLog.ToString());
	if (!saveCancelRequestedExceptionThrown)
	{
		throw new Exception("Saving of file was completed, but should be thrown CancelRequestedException");
	}

	if (!string.IsNullOrEmpty(errorMessage))
	{
		throw new Exception(errorMessage);
	}

	fileClosed.WaitOne();
	// These files are not needed. The input zip-archive stays
	File.Delete(outputFile);
	File.Delete(sourceFile);
}

 public static CancelRequestedException FindCancelRequestedException(Exception ex)
 {
     while (ex != null)
     {
         var cre = ex as CancelRequestedException;
         if (cre != null)
         {
             return cre;
         }

         ex = ex.InnerException;
     }
     return null;
 }
{{< /highlight >}}
