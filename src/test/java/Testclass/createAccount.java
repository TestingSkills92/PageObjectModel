package Testclass;

import BaseClass.Baseclass;
import Locators.Create_Account;
import driver.WebDriverClass;
import org.openqa.selenium.WebDriver;

public class createAccount extends Baseclass {
    Create_Account createAccount;

    public createAccount(WebDriver driver) {
        super(driver);
        createAccount = new Create_Account(driver);
    }
    public void createAccount(){
        launchUrl("https://www.facebook.com/r.php?entry_point=login");
        createAccount.enterFirstName();
        createAccount.enterdayofBirth(4, "Aug", "1992");



    }

    public static void main(String[] args) {
        driver = WebDriverClass.initatateDriver();
        createAccount ca = new createAccount(driver);
        ca.createAccount();
    }
}
