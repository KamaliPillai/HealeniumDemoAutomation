package utils;

import com.epam.healenium.SelfHealingDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {
    public static SelfHealingDriver createDriver() {
        WebDriverManager.chromedriver().setup();
        WebDriver delegate = new ChromeDriver();
        SelfHealingDriver healingDriver = SelfHealingDriver.create(delegate);
        healingDriver.manage().window().maximize();

        return healingDriver;
    }
}
