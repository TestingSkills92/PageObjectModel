package Locators;

import BaseClass.Baseclass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Sign_in extends Baseclass {
    public WebElement emailid;
    public WebElement fbText;

    private By email = By.id("email");
    private By password = By.id("pass");
    private By facebooktext = By.xpath("//h2[@class='_8eso']");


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

    public String getEmailText(String key) {
        emailid =driver.findElement(email);
        return getAttribute(emailid,key);
    }

    public String getfbText() {
        fbText= driver.findElement(facebooktext);
        return getText(fbText);
    }


    }
