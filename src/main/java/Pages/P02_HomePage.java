package Pages;

import Utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class P02_HomePage {
    private final WebDriver driver;
    private final By popupContainer = By.cssSelector("div.variants-container");

    private final By loginLink = By.cssSelector("div.link p");
    private final By searchBox = By.id("searchInput");
    private final By HelloText = By.cssSelector("div h1 ");
    private final By acceptCookiesBtn = By.id("onetrust-accept-btn-handler");
    private final By product1Btn = By.cssSelector("button.cart[aria-label='Add iPhone 16 Plus to cart']");
    private final By product2Btn = By.cssSelector("button.cart[aria-label='Add iPhone Air to cart']");

    private final By product1PopupAddBtn = By.cssSelector(
            "button.add-to-cart");
    private final By product2PopupAddBtn = By.cssSelector(
            "button.add-to-cart");

    public P02_HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public P03_LoginPage ClickOnLoginLink() {
        Utility.acceptCookiesIfDisplayed(driver, acceptCookiesBtn);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Utility.clickingOnElement(driver, loginLink);
        return new P03_LoginPage(driver);
    }

    public boolean assertCurrentUrlEqualToExpected(String expectedUrl) {
        return driver.getCurrentUrl().equals(expectedUrl);
    }

    public void clickProduct1() {

        Utility.scrolling(driver, product1Btn);
        Utility.clickingOnElement(driver, product1Btn);
    }


    public boolean isProduct1PopupDisplayed() {
        try {
            return Utility.isElementDisplayed(driver, product1PopupAddBtn);
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public void confirmAddProduct1Popup() {
        Utility.clickingOnElement(driver, product1PopupAddBtn);

    }

    public void clickProduct2() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".variants-container")));


        Utility.scrolling(driver, product2Btn);

        Utility.clickingOnElement(driver, product2Btn);
    }

    public boolean isProduct2PopupDisplayed() {
        try {
            return Utility.isElementDisplayed(driver, product2PopupAddBtn);
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public void confirmAddProduct2Popup() {
        Utility.clickingOnElement(driver, product2PopupAddBtn);
    }

    public P04_SearchPage searchForItem(String itemName) {

        Utility.sendData(driver, searchBox, itemName);
        driver.findElement(searchBox).sendKeys(Keys.ENTER);

        return new P04_SearchPage(driver);
    }

    public P03_LoginPage HelloTextDisplayed() {
        Utility.getText(driver, HelloText);
        return new P03_LoginPage(driver);

    }
}





