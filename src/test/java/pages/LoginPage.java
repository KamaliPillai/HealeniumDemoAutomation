package pages;

import com.epam.healenium.SelfHealingDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class LoginPage {

    private final SelfHealingDriver driver;
    private final By usernameField = By.id("//input[@id=\"input28\"]");
    private final By passwordField = By.id("//input[@id=\"input36\"]");
    private final By loginButton = By.id("//input[@type=\"submit\"]");

    public LoginPage(SelfHealingDriver driver) {
        this.driver = driver;
    }

    public void open(String url) {
        driver.get(url);
    }

    public void enterUsername(String user) {
        WebElement el = driver.findElement(usernameField);
        el.clear();
        el.sendKeys(user);
    }

    public void enterPassword(String pass) {
        WebElement el = driver.findElement(passwordField);
        el.clear();
        el.sendKeys(pass);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }
}
