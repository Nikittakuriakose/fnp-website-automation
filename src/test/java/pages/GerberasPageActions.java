package pages;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.GerberasPageLocators;
import utils.ConfigReaderUtil;
import utils.ExcelReaderUtil;
import utils.ReporterUtil;
import utils.WebDriverHelper;

/**
 * Class Name: GerberasPageActions
 * Author: Nikitta Kuriakose
 * Description: Page Action class for handling user interactions on the Gerberas page.
 *              Uses WebDriverHelper for Selenium actions, ExcelReaderUtil for test data,
 *              and ReporterUtil for reporting.
 */
public class GerberasPageActions {

    WebDriverHelper helper;

    /**
     * Constructor Name: GerberasPageActions
     * Author: Nikitta Kuriakose
     * Description: Initializes the GerberasPageActions class with a WebDriverHelper instance.
     * Return: null
     * Parameters:
     *   - WebDriver driver: Selenium WebDriver instance
     */
    public GerberasPageActions(WebDriver driver) {
        this.helper = new WebDriverHelper(driver);
    }

    /**
     * Method Name: clickArrangement
     * Author: Nikitta Kuriakose
     * Description: Scrolls to and clicks the "Arrangement" option.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void clickArrangement(ExtentTest test) {
        helper.jsScroll(GerberasPageLocators.arrangeMent);
        helper.highlightElement(GerberasPageLocators.arrangeMent, "Arrangement option", test);
        helper.clickOnElement(GerberasPageLocators.arrangeMent);

        ReporterUtil.attachScreenshot("ClickArrangement", test,
            "Clicked on Arrangement option", Status.INFO);
    }

    /**
     * Method Name: clickBouquet
     * Author: Nikitta Kuriakose
     * Description: Clicks on the first bouquet arrangement.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void clickBouquet(ExtentTest test) {
        helper.highlightElement(GerberasPageLocators.firstArrangement, "First bouquet arrangement", test);
        helper.clickOnElement(GerberasPageLocators.firstArrangement);

        ReporterUtil.attachScreenshot("ClickBouquet", test,
            "Clicked on first Bouquet arrangement", Status.INFO);
    }

    /**
     * Method Name: verifyUrl
     * Author: Nikitta Kuriakose
     * Description: Verifies that the current URL matches the expected URL from Excel data.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     * Throws:
     *   - Exception if Excel data cannot be read
     */
    public void verifyUrl(ExtentTest test) throws Exception {
        String expectedUrl = ExcelReaderUtil.readData(
                ConfigReaderUtil.getProperty("excel.path"),  
                ConfigReaderUtil.getProperty("excel.sheet"), 9, 0);

        helper.verifyUrl(expectedUrl);

        ReporterUtil.attachScreenshot("VerifyUrl", test,
            "Verified URL matches expected: " + expectedUrl, Status.PASS);

        helper.assertAll();
    }

    /**
     * Method Name: clickColor
     * Author: Nikitta Kuriakose
     * Description: Scrolls to and clicks the "Color" filter option.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void clickColor(ExtentTest test) {
        helper.jsScroll(GerberasPageLocators.color);
        helper.highlightElement(GerberasPageLocators.color, "Color filter option", test);
        helper.clickOnElement(GerberasPageLocators.color);

        ReporterUtil.attachScreenshot("ClickColor", test,
            "Clicked on Color filter", Status.INFO);
    }

    /**
     * Method Name: selectPink
     * Author: Nikitta Kuriakose
     * Description: Selects the "Pink" color option.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void selectPink(ExtentTest test) {
        helper.highlightElement(GerberasPageLocators.pinkColor, "Pink color option", test);
        helper.clickOnElement(GerberasPageLocators.pinkColor);

        ReporterUtil.attachScreenshot("SelectPink", test,
            "Selected Pink color option", Status.INFO);
    }

    /**
     * Method Name: verifyUrlForColor
     * Author: Nikitta Kuriakose
     * Description: Verifies that the current URL matches the expected URL for the color filter from Excel data.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     * Throws:
     *   - Exception if Excel data cannot be read
     */
    public void verifyUrlForColor(ExtentTest test) throws Exception {
        String expectedUrl = ExcelReaderUtil.readData(
                ConfigReaderUtil.getProperty("excel.path"),  
                ConfigReaderUtil.getProperty("excel.sheet"), 10, 0);

        helper.verifyUrl(expectedUrl);

        ReporterUtil.attachScreenshot("VerifyUrlForColor", test,
            "Verified URL for color filter matches expected: " + expectedUrl, Status.PASS);

        helper.assertAll();
    }
}