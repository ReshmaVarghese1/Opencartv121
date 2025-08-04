package testBase;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import java.net.URL;


import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.apache.logging.log4j.LogManager;


public class BaseClass {
	
	public static WebDriver driver;
	public Properties p;
	public Logger logger;
	@Parameters({"os","browser"})
	  @BeforeClass(groups="sanity")
		public void setup(String os, String br) throws Exception {
		p=new Properties();
		FileReader fp=new FileReader("./src//test//resources//config.properties");
		p.load(fp);
		logger=LogManager.getLogger(this.getClass());
		if(p.getProperty("Excecution_env").equalsIgnoreCase("remote")) {
			DesiredCapabilities capabilities=new DesiredCapabilities();
			if(os.equalsIgnoreCase("chrome")) {
				capabilities.setPlatform(Platform.WIN11);
			}
			else if(os.equalsIgnoreCase("mac")) {
				capabilities.setPlatform(Platform.WIN11);
			}
			else {
				System.out.println("no matching os");
			}
			switch(br.toLowerCase()){
			case "chrome": 	capabilities.setBrowserName("chrome");
			break;
			case "edge": 	capabilities.setBrowserName("MicrosoftEdge");
			break;
			default:System.out.println("invalid browser");
			return;
			}
			driver=new RemoteWebDriver(new URL("http://10.0.0.96:4444/wd/hub"),capabilities);
		}
		
		if(p.getProperty("Excecution_env").equalsIgnoreCase("local")) {
  System.out.println(p.getProperty("appURL"));
		switch(br.toLowerCase()) {
		case "chrome":driver=new ChromeDriver();
		break;
		case "edge":driver=new EdgeDriver();
		break;
		default:System.out.println("invalid browser");
		return;
		}
			
			
			driver.get(p.getProperty("appURL"));}
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
			
		}
	  @AfterClass(groups="sanity")
	    public void teardown() {
	    	driver.quit();
	    }
	  public String randomString() {
	    	String generatedString=RandomStringUtils.randomAlphabetic(5);
	    	return generatedString;
	    }
	    public String randomNumber() {
	    	String generatedNumber=RandomStringUtils.randomNumeric(9);
	    	return generatedNumber;
	    }
	    
	    public String randomAlphaNumeric() {
	    	String generatedString=RandomStringUtils.randomAlphabetic(5);
	    	String generatedNumber=RandomStringUtils.randomNumeric(9);

	    	return generatedString+"#"+generatedNumber;
	    }
	    
	    public String captureScreen(String tname) throws IOException{
	    	String timeStamp=new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
	    	TakesScreenshot takeScreenShot=(TakesScreenshot)driver;
	    	File sourceFile=takeScreenShot.getScreenshotAs(OutputType.FILE);
	    	String targetFilePath=System.getProperty("user.dir")+"\\Screenshots\\"+tname+"_"+timeStamp+".png";
	    	File targetFile=new File(targetFilePath);
	    	sourceFile.renameTo(targetFile);
	    	return targetFilePath;
	    }
	   
		
}
