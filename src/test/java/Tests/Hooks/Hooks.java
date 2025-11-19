package Tests.Hooks;

import DriverFactory.DriverFactory;
import Utilities.DataUtils;
import Utilities.LogsUtils;
import Utilities.Utility;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import java.io.IOException;
import java.time.Duration;

import static DriverFactory.DriverFactory.getDriver;
import static DriverFactory.DriverFactory.setupDriver;

public class Hooks {

    @Before
    public void setup() throws IOException {
        setupDriver(DataUtils.getPropertyValue("environment", "Browser"));
        getDriver().get(DataUtils.getPropertyValue("environment", "BASE_URL"));
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        LogsUtils.info("Driver Setup and URL Opened: " + DataUtils.getPropertyValue("environment", "BASE_URL"));
    }

    @After
    public void tearDown(Scenario scenario) {

        if (scenario.isFailed()) {
            LogsUtils.error("Scenario Failed: " + scenario.getName());
            Utility.takeScreenshot(getDriver(), scenario.getName());
        }

        DriverFactory.quitDriver();
        LogsUtils.info("Driver Closed and Scenario Finished: " + scenario.getName());
    }
}