package Pages;

import Utilities.Utility;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class P04_SearchPage {
    private final WebDriver driver;
    private final By product3PopupAddBtn =
            By.xpath("//div[@class='footer-section']//button[@class='add-to-cart' and contains(text(), 'Add To Cart')]");
    private final By product3Btn = By.cssSelector("button.cart[aria-label='Add Acer Nitro V15 - ANV15-51-93HS - Intel Core i9-13900H - 16GB RM  512GB SSD  RTX 4060 - 15.6\\\" FHD - Windows 11 - Black - 2 Year Warranty to cart']");

    public P04_SearchPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickProduct3() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".variants-container")));
        Utility.scrolling(driver, product3Btn);
        Utility.clickingOnElement(driver, product3Btn);
    }

    public boolean isProduct3PopupDisplayed() {
        try {
            return Utility.isElementDisplayed(driver, product3PopupAddBtn);
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public void clickAddToCartSelectedProduct() {
        Utility.generalWait(driver);
        WebElement addToCartBtn = driver.findElement(By.cssSelector("button.add-to-cart"));
        addToCartBtn.click();
    }

    public void confirmAddProduct3Popup() {
        Utility.isElementDisplayed(driver, product3PopupAddBtn);
        WebElement element = driver.findElement(product3PopupAddBtn);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);

    }
}
