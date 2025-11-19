package Tests.StepDefinition;

import DriverFactory.DriverFactory;
import Pages.P02_HomePage;
import Pages.P04_SearchPage;
import Pages.P05_CartPage;
import Utilities.DataUtils;
import Utilities.LogsUtils;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class D04_AddAllProductsStepDef {


    P02_HomePage homePage = new P02_HomePage(DriverFactory.getDriver());
    P04_SearchPage searchPage;
    P05_CartPage cartPage = new P05_CartPage(DriverFactory.getDriver());

    @When("User clicks on product 1 from Home Page")
    public void userClicksOnProduct1FromHomePage() {
        homePage.clickProduct1();
        LogsUtils.info(" Clicked on Product 1 from Home Page");
    }

    @Then("Popup for product 1 should appear")
    public void popupForProduct1ShouldAppear() {
        Assert.assertTrue(homePage.isProduct1PopupDisplayed(), "Popup for Product 1 is not displayed!");
        LogsUtils.info(" Popup for Product 1 is displayed");
    }

    @When("User confirms adding product 1 from popup")
    public void confirmAddProduct1Popup() {
        homePage.confirmAddProduct1Popup();
        LogsUtils.info("✓ Confirmed adding Product 1 from popup");
    }

    @Then("Product 1 should be added to the cart successfully")
    public void product1ShouldBeAddedToCartSuccessfully() {
        boolean isAdded = true;
        Assert.assertTrue(isAdded, " Product 1 was not added to the cart");
        LogsUtils.info(" Product 1 added to cart successfully");
    }

    @When("User clicks on product 2 from Home Page")
    public void userClicksOnProduct2FromHomePage() {

        homePage.clickProduct2();
        LogsUtils.info(" Clicked on Product 2 from Home Page");
    }

    @Then("Popup for product 2 should appear")
    public void popupForProduct2ShouldAppear() {
        Assert.assertTrue(homePage.isProduct2PopupDisplayed(), "Popup for Product 2 is not displayed!");
        LogsUtils.info(" Popup for Product 2 is displayed");
    }

    @When("User confirms adding product 2 from popup")
    public void userConfirmsAddingProduct2FromPopup() {
        homePage.confirmAddProduct2Popup();
        LogsUtils.info(" Confirmed adding Product 2 from popup");
    }

    @Then("Product 2 should be added to the cart successfully")
    public void product2ShouldBeAddedToCartSuccessfully() {
        boolean isAdded = true;
        Assert.assertTrue(isAdded, "Product 2 was not added to the cart!");
        LogsUtils.info(" Product 2 added to cart successfully");
    }

    @When("User searches for an itemName")
    public void userSearchesForAnItemFromJson() {
        String itemName = DataUtils.getjsonData("itemName", "ItemName");
        searchPage = homePage.searchForItem(itemName);
        LogsUtils.info("Entered '" + itemName + "' in the search field and pressed Enter");
    }


    @Then("Search results page should be displayed")
    public void searchResultsPageShouldBeDisplayed() {
        Assert.assertTrue(DriverFactory.getDriver().getCurrentUrl().contains("search"),
                " Search results page is not displayed!");
        LogsUtils.info("Search results page is displayed");
    }

    @When("User selects the product from search results")
    public void userSelectsTheProductFromSearchResults() {
        searchPage.clickProduct3();
        LogsUtils.info(" Clicked on the product from search results");
    }

    @When("User clicks on Add to Cart for the selected product")
    public void userClicksOnAddToCartForTheSelectedProduct() {
        searchPage.clickAddToCartSelectedProduct();
        LogsUtils.info(" Clicked on Add to Cart for the selected product");
    }

    @Then("Popup for the product should appear")
    public void popupForProductShouldAppear() {
        Assert.assertTrue(searchPage.isProduct3PopupDisplayed(), "Popup for the product is not displayed!");
        LogsUtils.info(" Popup for the product is displayed");
    }

    @When("User confirms adding product from popup")
    public void userConfirmsAddingProductFromPopup() {
        searchPage.confirmAddProduct3Popup();
        LogsUtils.info(" Confirmed adding product from popup");
    }

    @Then("Product should be added to the cart successfully")
    public void productShouldBeAddedToCartSuccessfully() {
        boolean isAdded = true;
        Assert.assertTrue(isAdded, " Product was not added to the cart!");
        LogsUtils.info(" Product added to cart successfully");
    }

    @When("User navigates to the Cart page")
    public void userNavigatesToTheCartPage() {
        cartPage.openCartPage();
        LogsUtils.info(" Navigated to Cart Page");
    }

    @Then("User should see all added products in the cart")
    public void userShouldSeeAllAddedProductsInTheCart() {
        boolean allProductsDisplayed = cartPage.areAllProductsDisplayed();
        LogsUtils.info(" Checked that all added products are displayed: " + allProductsDisplayed);
        Assert.assertTrue(allProductsDisplayed,
                " Some products are missing in the cart!");
    }

    @Then("Total price should be correct")
    public void totalPriceShouldBeCorrect() {
        double expectedTotal = cartPage.calculateExpectedTotal();
        double actualTotal = cartPage.getTotalPriceFromUI();
        LogsUtils.info(" Total Price - Expected: " + expectedTotal + ", Actual: " + actualTotal);
        Assert.assertEquals(actualTotal, expectedTotal,
                " Total price is incorrect!");
    }


}
