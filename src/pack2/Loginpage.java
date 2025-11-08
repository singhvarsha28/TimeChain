package pack2;


	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;

	public class Loginpage {
	    WebDriver driver;

	    // Locators
	    By emailInput = By.xpath("//input[@name='email']");
	    By nextButton = By.xpath("/html/body/div/div[1]/div/div[2]/form/button");

	    // Constructor
	    public Loginpage(WebDriver driver) {
	        this.driver = driver;
	    }

	    // Actions
	    public void enterEmail(String email) {
	        driver.findElement(emailInput).sendKeys(email);
	    }

	    public void clickNext() {
	        driver.findElement(nextButton).click();
	    }
	}


