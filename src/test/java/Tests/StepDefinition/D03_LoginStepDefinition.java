package Tests.StepDefinition;

import Pages.P02_HomePage;
import Pages.P03_LoginPage;
import Utilities.DataUtils;
import Utilities.LogsUtils;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.io.IOException;

public class D03_LoginStepDefinition {
    private P03_LoginPage loginPage = D02_HomePageStepDefinition.loginPage;
    private P02_HomePage homePage;

    @When("User enters mobile number")
    public void userEntersMobileNumber() {
        long mobile = DataUtils.getJsonForNumber("ValidLogin", "mobile");
        loginPage.enterMobileNumber(String.valueOf(mobile));
        LogsUtils.info(" Entered mobile number: " + mobile);
    }

    @When("User enters password")
    public void userEntersPassword() {
        String password = DataUtils.getjsonData("ValidLogin", "password");
        loginPage.enterPassword(password);
        LogsUtils.info(" Entered password");
    }

    @When("User clicks on GoToMyAccount button")
    public void userClicksOnGoToMyAccountButton() {
        homePage = loginPage.clickGoToMyAccountButton();
        LogsUtils.info(" Clicked on GoToMyAccount button");
    }

    @Then("User should navigate to Home Page successfully")
    public void userShouldNavigateToHomePageSuccessfully() throws IOException {
        String expectedUrl = DataUtils.getPropertyValue("environment", "HOME_URL");

        Assert.assertTrue(
                homePage.assertCurrentUrlEqualToExpected(expectedUrl),
                " URL is incorrect! Expected: " + expectedUrl
        );

        LogsUtils.info(" Verified that HomePage is displayed");
    }
}
