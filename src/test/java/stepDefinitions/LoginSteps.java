package stepDefinitions;

import com.epam.healenium.SelfHealingDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import pages.LoginPage;
import utils.ConfigReader;
import utils.DriverFactory;

public class LoginSteps {

    private SelfHealingDriver driver;
    private LoginPage loginPage;

    @Before
    public void setUp() {
        driver = DriverFactory.createDriver();
        loginPage = new LoginPage(driver);
    }

    @Given("User is on login page")
    public void user_is_on_login_page() {
        String url = ConfigReader.getProperty("baseURL");
        loginPage.open(url);
    }

    @When("User enters username and password")
    public void user_enters_username_and_password() {
        String user = ConfigReader.getProperty("username");
        String pass = ConfigReader.getProperty("password");
        loginPage.enterUsername(user);
        loginPage.enterPassword(pass);
    }

    @Then("User click the login button")
    public void user_click_the_login_button() {
        loginPage.clickLogin();
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
