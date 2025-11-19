package Tests.StepDefinition;

import DriverFactory.DriverFactory;
import Pages.P01_LandingPage;
import Utilities.DataUtils;
import Utilities.LogsUtils;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.io.IOException;

public class D01_LandingPageStepDef {
    P01_LandingPage landingPage = new P01_LandingPage(DriverFactory.getDriver());

    @Given("User open Vodafone landingPage")
    public void userOpenVodafoneLandingPage() throws IOException {
        LogsUtils.info("User is on the Landing Page");
        String currentUrl = DriverFactory.getDriver().getCurrentUrl();
        LogsUtils.info("Current URL: " + currentUrl);
    }

    @When("User click on the HomePage button")
    public void userClickOnTheHomePageButton() {
        landingPage.ClickOnHomePageButton();
        LogsUtils.info("Clicked on HomePage button");
    }

    @Then("HomePage should be displayed")
    public void homePageShouldBeDisplayed() throws IOException {
        String expectedUrl = DataUtils.getPropertyValue("environment", "HOME_URL");
        Assert.assertTrue(landingPage.assertCurrentUrlEqualToExpected(expectedUrl),
                "URL is incorrect! Expected: " + expectedUrl);
        LogsUtils.info(" Verified that HomePage is displayed");
    }
}
