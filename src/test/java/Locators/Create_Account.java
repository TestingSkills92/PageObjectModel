package Locators;

import BaseClass.Baseclass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Create_Account extends Baseclass {

    private WebElement firstname;
    public Create_Account(WebDriver driver) {
        super(driver);

    }

    public void enterFirstName(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.firstname = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='firstname']")));
        entertext(firstname, "hi");
    }

}
