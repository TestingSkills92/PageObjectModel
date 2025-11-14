package Locators;

import BaseClass.Baseclass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class frames extends Baseclass {

    private WebElement frames;
    public  By email;
    public  WebElement text;
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    public frames(WebDriver driver) {
        super(driver);
    }

    public void fillData(){
        email = By.id("singleframe");
      //  text = driver.findElement(By.xpath("//input[@type='text']"));
        switchToFramesByWebElement(driver.findElement(email));
        this.text = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='text']")));
        entertext(text,"hi");
    }
}
