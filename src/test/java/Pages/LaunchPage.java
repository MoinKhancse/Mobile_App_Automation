package Pages;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class LaunchPage {
	
	public AndroidDriver driver;
	ExtentTest test;
	
	
	public LaunchPage(AndroidDriver driver, ExtentTest test) {
		this.driver = driver;
		this.test = test;
	}
	
	public void passCase(String message) {
		test.pass("<p style=\"color:#85BC63; font-size:13px\"><b>"+ message+ "</b><p/>");
	}
	public void passCaseWithSC(String message, String scName) throws IOException {
		test.pass("<p style=\"color:#85BC63; font-size:13px\"><b>"+ message+"</b><p/>");
		File Screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		File targetFile = new File("Screenshots/"+scName+".png");
		FileUtils.copyFile(Screenshot, targetFile);
	    String dest = System.getProperty("user.dir")+"/Screenshots/" + ""+scName+".png";
		test.pass(MediaEntityBuilder.createScreenCaptureFromPath(dest).build());
	}

	public void failCaseWithSC(String message, String scName) throws IOException {
		test.pass("<p style=\"color:#85BC63; font-size:13px\"><b>"+ message+ "</b><p/>");
		Throwable t = new InterruptedException("Exception");
		test.fail(t);
		File Screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		File targetFile = new File("Screenshots/"+scName+".png");
		FileUtils.copyFile(Screenshot, targetFile);
		String dest = System.getProperty("user.dir")+"/ScreenShots/" + ""+scName+".png";
		test.fail(MediaEntityBuilder.createScreenCaptureFromPath(dest).build());		
	}



	public void testGeneralStoreAPK() throws InterruptedException, IOException {
		driver.findElement(By.id("com.androidsample.generalstore:id/spinnerCountry")).click();
		WebElement bd_option = driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true).instance(0)).scrollIntoView(new UiSelector().text(\"Bangladesh\"))"));
		bd_option.click();
		//driver.findElement(By.xpath("//*[@text='Angola']")).click();
		driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("adb");
		test.pass("User Name Success");
		driver.findElement(By.id("com.androidsample.generalstore:id/radioFemale")).click();
		driver.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();
		passCase("Loging Success");
		test.pass("Login Test Completed");
		Thread.sleep(5000);
		driver.findElement(By.xpath("(//android.widget.TextView[@resource-id=\"com.androidsample.generalstore:id/productAddCart\"])[1]")).click();
		driver.findElement(By.xpath("//android.widget.ImageButton[@resource-id=\"com.androidsample.generalstore:id/appbar_btn_cart\"]")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//android.widget.CheckBox[@text=\"Send me e-mails on discounts related to selected products in future\"]")).click();
		passCaseWithSC("You have successfully click","Chack Out");
		driver.findElement(By.xpath("//android.widget.Button[@resource-id=\"com.androidsample.generalstore:id/btnProceed\"]")).click();	
	}

}
