package pack2;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OTPpage {
    WebDriver driver;

    By otp0 = By.id("otp-0");
    By otp1 = By.id("otp-1");
    By otp2 = By.id("otp-2");
    By otp3 = By.id("otp-3");

    public OTPpage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterOtp(String otp) {
        driver.findElement(otp0).sendKeys(String.valueOf(otp.charAt(0)));
        driver.findElement(otp1).sendKeys(String.valueOf(otp.charAt(1)));
        driver.findElement(otp2).sendKeys(String.valueOf(otp.charAt(2)));
        driver.findElement(otp3).sendKeys(String.valueOf(otp.charAt(3)));
    }
}

