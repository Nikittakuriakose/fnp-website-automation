package utils;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Class Name: BaseParallel
 * Author: Nikitta Kuriakose
 * Description: Base utility class for parallel test execution using ThreadLocal WebDriver.
 *              Provides methods to load configuration, open browser instances,
 *              retrieve driver objects, and quit browsers safely.
 */
public class BaseParallel {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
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
     * Description: Opens a Chrome browser with specified options and navigates to the application URL.
     *              Initializes ThreadLocal WebDriver for parallel execution.
     * Return Type: void
     */
    public static void openBrowser() {
        loadProperties();
        String appUrl = prop.getProperty("appurl");

        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--disable-notifications");
        chromeOptions.addArguments("--start-maximized");

        WebDriver localDriver = new ChromeDriver(chromeOptions);
        localDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        localDriver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(15));
        localDriver.get(appUrl);

        driver.set(localDriver);
    }

    /**
     * Method Name: getDriver
     * Author: Nikitta Kuriakose
     * Description: Retrieves the ThreadLocal WebDriver instance for the current thread.
     * Return Type: WebDriver
     */
    public static WebDriver getDriver() {
        return driver.get();
    }

    /**
     * Method Name: quitBrowser
     * Author: Nikitta Kuriakose
     * Description: Quits the browser instance associated with the current thread and removes it from ThreadLocal.
     * Return Type: void
     */
    public static void quitBrowser() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}