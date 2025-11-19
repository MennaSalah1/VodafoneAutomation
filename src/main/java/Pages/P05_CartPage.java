package Pages;

import Utilities.LogsUtils;
import Utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class P05_CartPage {

    private final WebDriver driver;
    private final By cartButton = By.cssSelector("button.cart-btn[id^='sl-nav-bar-btn']");

    private final By cartProducts = By.cssSelector(".cart-card");
    private final By productPrice = By.cssSelector(".cartProduct-price");
    private final By totalPriceLocator = By.cssSelector(".data-block-content");

    public P05_CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openCartPage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".variants-container")));
        Utility.clickingOnElement(driver, cartButton);
        LogsUtils.info("Clicked on Cart button to open Cart page");
    }

    public boolean areAllProductsDisplayed() {
        List<WebElement> products = driver.findElements(cartProducts);
        boolean allDisplayed = !products.isEmpty();
        LogsUtils.info("Number of products displayed in cart: " + products.size());
        return allDisplayed;
    }

    private double cleanAndParsePrice(String priceString) {
        if (priceString == null || priceString.trim().isEmpty()) {
            LogsUtils.error("Cannot parse empty or null price string.");
            return 0.0;
        }

        try {
            String cleanString = priceString
                    .replaceAll("EGP", "")
                    .replaceAll(",", "")
                    .trim();


            if (cleanString.contains(" ")) {
                cleanString = cleanString.split(" ")[0];
            }

            return Double.parseDouble(cleanString);

        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    public double calculateExpectedTotal() {
        double total = 0.0;

        List<WebElement> prices = driver.findElements(productPrice);

        for (WebElement priceElement : prices) {
            String priceText = priceElement.getText();

            double price = cleanAndParsePrice(priceText);
            total += price;
        }
        System.out.println("Expected calculated total (Dynamic Sum): " + total);
        return total;
    }


    public double getTotalPriceFromUI() {
        WebElement total = driver.findElement(totalPriceLocator);
        String totalText = total.getText().replaceAll("[^\\d.]", "");
        double totalValue = totalText.isEmpty() ? 0 : Double.parseDouble(totalText);
        LogsUtils.info("Actual total price displayed in cart: " + totalValue);
        return totalValue;
    }
}
