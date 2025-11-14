package Testclass;

import BaseClass.Baseclass;
import driver.WebDriverClass;
import org.openqa.selenium.WebDriver;

public class demoframes extends Baseclass {
     static Locators.frames fr;

    public demoframes(WebDriver driver) {
        super(driver);
        fr = new Locators.frames(driver);

    }

    public void switchframes(){
        launchUrl("https://demo.automationtesting.in/Frames.html");
        fr.fillData();
    }

    public static void main(String[] args) {
        driver = WebDriverClass.initatateDriver();
        demoframes d = new demoframes(driver);
       d.switchframes();

    }
}
