package utilities;


import java.awt.Desktop;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testBase.BaseClass;



public class ExtentReportManager implements ITestListener {
	
	public ExtentSparkReporter sparkReporter; //UI of the report
	public ExtentReports extent; //Populate common info on the report
	public ExtentTest test; //Creating test case entries and update status of test methods
	String repName;
	
	public void onStart(ITestContext testContext) {
		
		String timestamp=new SimpleDateFormat("yyyy.MM.dd.HH.ss").format(new Date());
		
		repName="Test-Report-" +timestamp+ ".html";
		
		File reportDir = new File(System.getProperty("user.dir") + "\\reports");
		if (!reportDir.exists()) {
		    reportDir.mkdirs();
		}

		sparkReporter=new ExtentSparkReporter(".\\reports\\" +repName);
		sparkReporter.config().setDocumentTitle("OpenCart Automation Report");
		sparkReporter.config().setReportName("OpenCart Functional Testing");
		sparkReporter.config().setTheme(Theme.DARK);
	
		extent=new ExtentReports();
		extent.attachReporter(sparkReporter);
		
		extent.setSystemInfo("Application", "OpenCart");
		extent.setSystemInfo("Module", "Admin");
		extent.setSystemInfo("User Name", System.getProperty("user.name"));
		extent.setSystemInfo("ComputerName", "LocalHost");
		extent.setSystemInfo("Environment", "QA");
		
		
		String os=testContext.getCurrentXmlTest().getParameter("os");
		extent.setSystemInfo("OS", os);
		
		String browser=testContext.getCurrentXmlTest().getParameter("browser");
		extent.setSystemInfo("Browser", browser);
		
		List<String> includedGroups = testContext.getCurrentXmlTest().getIncludedGroups();
		if(!includedGroups.isEmpty()) {
			extent.setSystemInfo("Groups", includedGroups.toString());
		}	
	
	}
	
	public void onTestSuccess(ITestResult testResult) {
		test=extent.createTest(testResult.getName());
		test.assignCategory(testResult.getMethod().getGroups());
		test.log(Status.PASS,testResult.getName()+"Got Successfully Executed");
		
	}
	
	public void onTestFailure(ITestResult testResult) {
		test=extent.createTest(testResult.getName());
		test.assignCategory(testResult.getMethod().getGroups());
		test.log(Status.FAIL, testResult.getName()+"Got Failed");
		test.log(Status.FAIL,testResult.getThrowable().getMessage());
		
		try {
			String imgPath= new BaseClass().captureScreen(testResult.getName());
			test.addScreenCaptureFromPath(imgPath);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	
}
	
	public void onTestSkipped(ITestResult testResult) {
		test=extent.createTest(testResult.getName());
		test.assignCategory(testResult.getMethod().getGroups());
		test.log(Status.SKIP, testResult.getName()+"Got Skipped");
		test.log(Status.SKIP,testResult.getThrowable().getMessage());
		
	}
	
	public void onFinish(ITestContext context) {
		extent.flush();
		String pathofExtentReport=System.getProperty("user.dir")+"\\reports\\" +repName;
		File extentReport=new File(pathofExtentReport);
		
		try {
			Desktop.getDesktop().browse(extentReport.toURI());
		} catch(Exception e) {
			e.printStackTrace();
		}
		
	}

}
