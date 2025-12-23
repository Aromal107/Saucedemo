package BasePkg;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import PagePkg.CartPage;
import PagePkg.FormFill;
import PagePkg.HomePage;
import PagePkg.LoginPage;


public class BaseCls {
	public static WebDriver driver;
	public static LoginPage lp;
	public static HomePage hp;
	public static CartPage cp;
	public static FormFill ff;
	public static ExtentSparkReporter reporter;
	public static ExtentTest test;
	public static ExtentReports extent;
	
	@BeforeTest
	public void setUp() {
		reporter= new ExtentSparkReporter("./Report/myreport1.html");
		reporter.config().setDocumentTitle("Saucedemo Report");
		reporter.config().setReportName("Aromal Dileep");
		reporter.config().setTheme(Theme.DARK);
		extent= new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("Host Name", "Local Host");
		extent.setSystemInfo("OS","Windows 11");
		extent.setSystemInfo("Tester Name","Aromal Dileep");
		extent.setSystemInfo("Browser Name","Chrome");
		driver= new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		
	}
	
	@BeforeMethod
	public void perform() {
		lp=new LoginPage(driver);
		hp=new HomePage(driver); 
		cp=new CartPage(driver);
		ff=new FormFill(driver);
	}
	
	@AfterMethod
	public void browserClose(ITestResult result) throws Exception{
		if(result.getStatus()== ITestResult.FAILURE) {
			test.log(Status.FAIL,"testcase failed is " +result.getName());
			test.log(Status.FAIL,"testcase failed is "+result.getThrowable());
		}
		else if(result.getStatus()==ITestResult.SKIP) {
			test.log(Status.SKIP,"testcase skipped is"+result.getName());
		}
		else {
			test.log(Status.PASS,"testcase passed is" +result.getName());
		}
	}
	@AfterTest
	public void kill() {
		extent.flush();
		driver.close();
	}
	
	public String screenshotMethod(WebDriver driver, String screenshotName) throws IOException {
		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		String destination ="./Screenshot/"+screenshotName+".jpeg";
		
		FileHandler.copy(src, new File(destination));
		
		return destination;
		
	}
	

}
