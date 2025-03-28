package Locators;

import BaseClass.Baseclass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Sign_in extends Baseclass {
    public WebElement emailid;

    private By email = By.id("email");
    private By password = By.id("pass");


    public Sign_in(WebDriver driver){
        super(driver);


    }
    public void enterEmail(){
       // driver.findElement(email).sendKeys("hi");
        emailid =driver.findElement(email);
        entertext(emailid,"hi");

//        public static void entertext(WebElement element, String testdata){
//            element.sendKeys(testdata);
    }

    public void enterPassword(){
        driver.findElement(password).sendKeys("hi");

    }
}
