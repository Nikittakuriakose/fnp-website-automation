package utils;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

/**
 * Class Name: Base
 * Author: Nikitta Kuriakose
 * Description: Base utility class for initializing WebDriver and loading configuration properties.
 *              Supports Chrome, Edge, and Firefox browsers with custom options.
 */
public class Base {
    
    public static WebDriver driver;
    public static Properties prop;

    /**
     * Method Name: loadProperties
     * Author: Nikitta Kuriakose
     * Description: Loads configuration properties from the config.properties file.
     * Return Type: void
     */
    public static void loadProperties() {
        try {
            FileInputStream file = new FileInputStream("./config/config.properties");
            prop = new Properties();
            prop.load(file);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Method Name: openBrowser
     * Author: Nikitta Kuriakose
     * Description: Opens the browser specified in the config.properties file and navigates to the application URL.
     *              Supports Chrome, Edge, and Firefox with options like disabling notifications and maximizing window.
     * Return Type: void
     */
    public static void openBrowser() {
        loadProperties();

        String browserName = prop.getProperty("browser").toLowerCase();
        String appUrl = prop.getProperty("appurl");

        try {
            switch (browserName) {
                case "chrome":
                    ChromeOptions chromeOptions = new ChromeOptions();
                    chromeOptions.addArguments("--disable-notifications");
                    chromeOptions.addArguments("--start-maximized");
                    driver = new ChromeDriver(chromeOptions);
                    break;

                case "edge":
                    EdgeOptions edgeOptions = new EdgeOptions();
                    edgeOptions.addArguments("--disable-notifications");
                    edgeOptions.addArguments("--start-maximized");
                    driver = new EdgeDriver(edgeOptions);
                    break;

                case "firefox":
                    FirefoxOptions firefoxOptions = new FirefoxOptions();
                    driver = new FirefoxDriver(firefoxOptions);
                    driver.manage().window().maximize();
                    break;

                default:
                    throw new IllegalArgumentException("Browser not supported: " + browserName);
            }

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(15));
            driver.get(appUrl);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}