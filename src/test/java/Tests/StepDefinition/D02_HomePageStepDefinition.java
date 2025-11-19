package Tests.StepDefinition;

import DriverFactory.DriverFactory;
import Pages.P02_HomePage;
import Pages.P03_LoginPage;
import Utilities.LogsUtils;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class D02_HomePageStepDefinition {

    public static P03_LoginPage loginPage;
    P02_HomePage homePage = new P02_HomePage(DriverFactory.getDriver());

    @When("User clicks on Login link")
    public void userClicksOnLoginLink() {

        loginPage = homePage.ClickOnLoginLink();
        LogsUtils.info(" Clicked on Login link on HomePage");
    }

    @Then("Login page should be displayed")
    public void loginPageShouldBeDisplayed() {
        LogsUtils.info("Verifying Login Page is displayed...");
        homePage.HelloTextDisplayed();
    }

}
