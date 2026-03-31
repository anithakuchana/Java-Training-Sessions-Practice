package WebDriverArch;

import ExceptionHandling.MyException;

public class AmazonTest {

	static WebDriver driver;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	//	ChromeDriver driver = new ChromeDriver();
	//	FirefoxDriver driver = new FirefoxDriver();
	//	EdgeDriver driver = new EdgeDriver();
	//	SafariDriver driver = new SafariDriver();
		
		
		
		String browser = "ie";
		
		switch(browser.toLowerCase().trim()) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
		case "safari":
			driver = new SafariDriver();
			break;
		default:
			System.out.println("Please pass the correct browser :"+ browser);
			throw new MyException("Invalid Browser Name");
		}
		
		
		
		driver.get("www.amazon.com");
		String title = driver.getTitle();
		System.out.println(title);
		driver.click("button");
		driver.findElement("Test");
		driver.findElements("Amazon elements");
		driver.sendKeys("Username", "Anitha");
		
		
		
		

	}

}
