package Pages;

import Utilities.LogsUtils;
import Utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class P03_LoginPage {
    private final WebDriver driver;
    private final By MobileNumber = By.id("username");
    private final By Password = By.id("password");
    private final By GoToMyAccountButton = By.id("submitBtn");


    private final By goToMyAccountBtn = By.id("loginButtonId");

    public P03_LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public P03_LoginPage enterMobileNumber(String mobile) {
        Utility.sendData(driver, MobileNumber, mobile);
        LogsUtils.info("Entered mobile number: " + mobile);
        return this;
    }

    public P03_LoginPage enterPassword(String passwordText) {
        Utility.sendData(driver, Password, passwordText);
        LogsUtils.info("Entered password: " + passwordText);
        return this;
    }

    public P02_HomePage clickGoToMyAccountButton() {
        Utility.clickingOnElement(driver, GoToMyAccountButton);
        LogsUtils.info("Clicked on 'Go to My Account' button");
        return new P02_HomePage(driver);
    }

    public String getGoToMyAccountButtonText() {
        return driver.findElement(GoToMyAccountButton).getText();
    }


}
