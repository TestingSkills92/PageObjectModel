package Testclass;

import BaseClass.Baseclass;
import Locators.Sign_in;
import driver.WebDriverClass;
import org.openqa.selenium.WebDriver;

public class facebook extends Baseclass {
    Sign_in sign;
    String text;
    String fbtt;
    public facebook(WebDriver driver) {
        super(driver);
        sign = new Sign_in(driver);
    }



    public void createAccount(){
        launchUrl("https://www.facebook.com/");
        text= sign.getEmailText("aria-label"); // getAttribute
        System.out.println(text);
        fbtt= sign.getfbText();
        System.out.println(fbtt);
        sign.enterEmail();
        sign.enterPassword();


    }

    public static void main(String[] args) {
        driver = WebDriverClass.initatateDriver();
        facebook fb = new facebook(driver);
        fb.createAccount();
    }
}
