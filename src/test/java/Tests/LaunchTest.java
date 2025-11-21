package Tests;

import java.io.IOException;
import java.net.MalformedURLException;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import Drivers.BaseDriver;
import Pages.LaunchPage;
import Utilities.ExtentFactory;

public class LaunchTest extends BaseDriver{
	ExtentReports report;
	ExtentTest parentTest;
	ExtentTest childTest;
	
	@BeforeClass
	public void openUrl() throws MalformedURLException {
		report = ExtentFactory.getInstance();
		parentTest = report.createTest("<p style=\"color:#FF6000; font-size:13px\"><b> General App </b></p>").assignAuthor("SQA Team").assignDevice("Android");
		startApplication();
	}
	
	@Test
	public void buyTicket() throws InterruptedException, IOException {
		childTest = parentTest.createNode("<p style=\"color:#FF6000; font-size:13px\"><b> Buy Product </b></p>");
		LaunchPage buyProduct=new LaunchPage(driver, childTest);
		buyProduct.testGeneralStoreAPK();
		
	}
	
	@AfterClass
	public void afterClass() {
		//quitApplication();
		report.flush();
	}

}
