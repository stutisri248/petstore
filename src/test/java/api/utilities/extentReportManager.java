package api.utilities;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class extentReportManager implements ITestListener {
	public ExtentSparkReporter sparkReporter;
	public ExtentReports report;
	public ExtentTest tests;
	String repname;
	
	public void onStart(ITestContext testContext){
	String timeStamp = new SimpleDateFormat("dd").format(new Date());
	repname = "Test-report"+timeStamp+".html";
	
	sparkReporter = new ExtentSparkReporter(repname);
	sparkReporter.config().setDocumentTitle("Automation");
	sparkReporter.config().setReportName("title");
	sparkReporter.config().setTheme(Theme.DARK);
	report = new ExtentReports();
	
	report.attachReporter(sparkReporter);
	report.setSystemInfo("Application", "Pet store API Test");
	report.setSystemInfo("Operating System", System.getProperty("os.name"));
	report.setSystemInfo("UserName", System.getProperty("user.name"));
	report.setSystemInfo("Enviornment", "QA");
	report.setSystemInfo("User", "Stuti");
	
	}
	public void onTestSuccess(ITestResult result) {
		tests = report.createTest(result.getName());
		tests.assignCategory(result.getMethod().getGroups());
		tests.createNode(result.getName());
		tests.log(Status.PASS,"TEST PASSED");
	}
	public void onTestFail(ITestResult result) {
		tests = report.createTest(result.getName());
		tests.assignCategory(result.getMethod().getGroups());
		tests.createNode(result.getName());
		tests.log(Status.FAIL,"TEST failed");
		tests.log(Status.FAIL, result.getThrowable().getMessage());
	}
	
	public void onTestSkipped(ITestResult result) {
		tests = report.createTest(result.getName());
		tests.assignCategory(result.getMethod().getGroups());
		tests.createNode(result.getName());
		tests.log(Status.SKIP,"TEST failed");
		tests.log(Status.SKIP, result.getThrowable().getMessage());
	}
	public void onTestFinish(ITestContext testContext) {
		report.flush();
	}
	

}
