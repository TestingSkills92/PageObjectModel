package Locators;

import BaseClass.Baseclass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Create_Account extends Baseclass {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    private WebElement firstname;
    private WebElement day;
    private WebElement month;
    private WebElement year;
    public Create_Account(WebDriver driver) {
        super(driver);

    }

    public void enterFirstName(){

        this.firstname = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='firstname']")));
        entertext(firstname, "hi");
    }

    public void enterdayofBirth(int date, String mm , String yyyy){
     WebElement day=   driver.findElement(By.id("day"));
        WebElement month=   driver.findElement(By.id("month"));
        WebElement year=   driver.findElement(By.id("year"));
        selectByIndex(day,date);
        selectByVisibleText(month,mm);
        selectByValue(year,yyyy);

    }



}
