package steps;

import base.BaseTest;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import utils.ConfigReader;

public class LoginSteps {
    private WebDriver driver;
    private LoginPage loginPage;

    @Before
    public void setUpScenario() {
        BaseTest.initializeDriver();
        this.driver = BaseTest.getDriver();
        loginPage = new LoginPage(driver);
    }

    @Given("User is on the login page")
    public void user_is_on_the_login_page() {
        // Reads from JSON file dynamically
        driver.get(ConfigReader.getConfig().getUrl());
    }

    @When("User enters environmental credentials")
    public void user_enters_environmental_credentials() {
        String username = ConfigReader.getConfig().getLoginForm().getUsername();
        String password = ConfigReader.getConfig().getLoginForm().getPassword();
        loginPage.enterCredentials(username, password);
    }

    @And("User clicks on the login button")
    public void user_clicks_on_the_login_button() {
        loginPage.clickLogin();
    }

    @After
    public void tearDownScenario() {
        BaseTest.quitDriver();
    }
}