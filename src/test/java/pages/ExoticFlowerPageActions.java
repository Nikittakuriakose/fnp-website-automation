package pages;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.ExoticFlowerPageLocators;
import utils.ReporterUtil;
import utils.WebDriverHelper;

/**
 * Class Name: ExoticFlowerPageActions
 * Author: Nikitta Kuriakose
 * Description: Page Action class for handling user interactions on the Exotic Flower page.
 *              Uses WebDriverHelper for Selenium actions and ReporterUtil for reporting.
 */
public class ExoticFlowerPageActions {

    WebDriverHelper helper;
    
    /**
     * Constructor Name: ExoticFlowerPageActions
     * Author: Nikitta Kuriakose
     * Description: Initializes the ExoticFlowerPageActions class with a WebDriverHelper instance.
     * Return: null
     * Parameters:
     *   - WebDriver driver: Selenium WebDriver instance
     */
    public ExoticFlowerPageActions(WebDriver driver) {
        this.helper = new WebDriverHelper(driver);
    }
    
    /**
     * Method Name: clickOnFirstFlower
     * Author: Nikitta Kuriakose
     * Description: Highlights and clicks the first flower product, switches to the new window,
     *              and attaches a screenshot for reporting.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void clickOnFirstFlower(ExtentTest test) {
        helper.highlightElement(ExoticFlowerPageLocators.firstProduct, "First flower product", test);
        helper.clickOnElement(ExoticFlowerPageLocators.firstProduct);
        helper.switchWindow();

        ReporterUtil.attachScreenshot("ClickFirstFlower", test,
            "Clicked on first flower product", Status.INFO);
    }
}