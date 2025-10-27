package seleniumpractice.resources;

//import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {
	//ExtentReports extent;//decalred globally hence can be used in intialdemo method
	//@BeforeTest
public static ExtentReports getReportObject(){
		//extentreport,extentspark
		String path=System.getProperty("user.dir")+"\\reports\\index.html";
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);//with this class we set the path and basic config,now thses shud attach with main class extent report
		reporter.config().setReportName("Web Automation Result");
		reporter.config().setDocumentTitle("Test Results");
		ExtentReports extent=new ExtentReports();
	extent.attachReporter(reporter);
	extent.setSystemInfo("Tester","Mounika");
	return extent;}
}
