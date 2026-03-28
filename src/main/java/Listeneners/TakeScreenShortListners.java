package Listeneners;


import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import BaseClass.BaseClass1;

public class TakeScreenShortListners extends BaseClass1 implements ITestListener{

	@Override
	public void onTestStart(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestStart(result);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSuccess(result);
	}

	@Override
	public void onTestFailure(ITestResult result) {
		
		System.out.println("hey.....");
		TakesScreenshot as = (TakesScreenshot)driver;
		File from = as.getScreenshotAs(OutputType.FILE);
		String date = LocalDateTime.now().toString().replace(":", "_");
		File to = new File("C:\\Users\\harsh\\eclipse-workspace\\com.crm.SeleniumE6\\src\\test\\resources\\Screenshorts"+date+".png");
		try {
			
			FileHandler.copy(from, to);
			Thread.sleep(1000);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSkipped(result);
	}

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onStart(context);
	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onFinish(context);
	}

	
}
