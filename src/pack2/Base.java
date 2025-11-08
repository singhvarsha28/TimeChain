package pack2;


 import org.openqa.selenium.WebDriver;
 import org.openqa.selenium.firefox.FirefoxDriver;

 public class Base {
	 
 public static WebDriver driver;

 public static void initializeDriver() {
 System.setProperty("webdriver.gecko.driver","C:\\Users\\Varsha\\Downloads\\geckodriver-v0.32.2-win64\\geckodriver.exe");
		            
 driver = new FirefoxDriver();
 driver.manage().window().maximize();
	}

   public static void quitDriver() {
		  if (driver != null) {
		    driver.quit();
		  }
	 }
}


