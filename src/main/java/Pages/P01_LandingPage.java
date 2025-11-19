package Pages;

import Utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class P01_LandingPage {
    private final WebDriver driver;
    private final By homePageButton = By.id("home-button-1");


    public P01_LandingPage(WebDriver driver) {
        this.driver = driver;
    }

    public P02_HomePage ClickOnHomePageButton() {
        Utility.clickingOnElement(driver, homePageButton);
        return new P02_HomePage(driver);
    }


    public boolean assertCurrentUrlEqualToExpected(String expectedUrl) {
        return driver.getCurrentUrl().equals(expectedUrl);
    }
}