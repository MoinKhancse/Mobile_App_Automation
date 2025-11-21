package Drivers;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import org.openqa.selenium.remote.DesiredCapabilities;
import io.appium.java_client.android.AndroidDriver;

public class BaseDriver {
	public AndroidDriver driver;
	
	@SuppressWarnings("deprecation")
	
	public AndroidDriver startApplication() throws MalformedURLException {
		//File f = new File("src\test\resources");
		//File general_store_apk = new File(f,"General-Store.apk");
		
		DesiredCapabilities desiredCapabilities = new DesiredCapabilities ();
		desiredCapabilities.setCapability("platformName", "android");
		desiredCapabilities.setCapability("appium:automationName", "UiAutomator2");
		desiredCapabilities.setCapability("appium:deviceName", "local");
		desiredCapabilities.setCapability("appium:udid", "emulator-5554");
		desiredCapabilities.setCapability("appium:appPackage", "com.androidsample.generalstore");
		desiredCapabilities.setCapability("appium:appActivity", "com.androidsample.generalstore.SplashActivity");
		
		//desiredCapabilities.setCapability("appium:app",general_store_apk.getAbsolutePath()); 
		
		URL remoteUrl = new URL("http://127.0.0.1:4723");
		driver = new AndroidDriver(remoteUrl, desiredCapabilities);
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	    return driver;
	}
	

	public void quitApplication() {
		//driver.removeApp("com.androidsample.generalstore");
		driver.quit();
	}

}
