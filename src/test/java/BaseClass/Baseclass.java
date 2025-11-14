package BaseClass;

import driver.WebDriverClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class Baseclass {
    public static WebDriver driver;
    static String value;
    static String attribute;
    static String text;

    public Baseclass(WebDriver driver) {
        Baseclass.driver = driver;
    }


    public static void launchUrl(String url){
    //  driver =  WebDriverClass.initatateDriver();
        driver.get(url);
    }

    public static void launchUrl1(WebDriver driver,String url){
        driver.get(url);
    }

    public static void switchTo(WebDriver driver,String a){
        driver.navigate().to(a);
    }

    public static void back(){

        driver.navigate().back();
    }

    public static void forward(){

        driver.navigate().forward();
    }
    public static void refresh(){

        driver.navigate().refresh();
    }

    public static void close(){

        driver.close();
    }

    public static void quit(){
        driver.quit();
    }

    public static void sleep(int timeouts){
        try {
            Thread.sleep(timeouts);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static String readTestData(String path, String key)  {
        Properties p = new Properties();
        FileInputStream fileInputStream = null;
        try {
            fileInputStream = new FileInputStream("E://karthika//praveenautomation//src//test//resources//testdata//"+path);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        try {
            p.load(fileInputStream);
            value=   p.getProperty(key);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return value;
    }



    public static void entertext(WebElement element, String testdata){
        element.sendKeys(testdata);
    }

    public static String getAttribute(WebElement element, String key){
       attribute= element.getDomAttribute(key);
       return attribute;
    }

    public static String getText(WebElement element){
        text= element.getText();
        return text;
    }

    public static void selectByIndex(WebElement element, int value){
        Select select = new Select(element);
        select.selectByIndex(value);
    }

    public static void selectByVisibleText(WebElement element, String value){
        Select select = new Select(element);
        select.selectByVisibleText(value);
    }

    public static void selectByValue(WebElement element, String value){
        Select select = new Select(element);
        select.selectByValue(value);
    }

    public static void switchToFramesByidorName(String id){
        driver.switchTo().frame(id);
    }

    public static void switchToFramesByindex(int index){
        driver.switchTo().frame(index);
    }

    public static void switchToFramesByWebElement(WebElement element){
        driver.switchTo().frame(element);
    }

    public static void switchToDefaultContent(){
        driver.switchTo().defaultContent();
    }

}
