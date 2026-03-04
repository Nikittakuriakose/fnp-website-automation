package pages;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.BridePageLocators;
import utils.ConfigReaderUtil;
import utils.ExcelReaderUtil;
import utils.ReporterUtil;
import utils.WebDriverHelper;

/**
 * Class Name: BridePageActions
 * Author: Nikitta Kuriakose
 * Description: Page Action class for handling user interactions on the Bride page.
 *              Uses WebDriverHelper for Selenium actions and ReporterUtil for reporting.
 */
public class BridePageActions {

    WebDriverHelper helper;

    /**
     * Constructor Name: BridePageActions
     * Author: Nikitta Kuriakose
     * Description: Initializes the BridePageActions class with a WebDriverHelper instance.
     * Parameters:
     *   - WebDriver driver: Selenium WebDriver instance
     */
    public BridePageActions(WebDriver driver) {
        this.helper = new WebDriverHelper(driver);
    }

    /**
     * Method Name: clickFirstProduct
     * Author: Nikitta Kuriakose
     * Description: Highlights and clicks the first product, switches to the new window,
     *              and attaches a screenshot for reporting.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void clickFirstProduct(ExtentTest test) {
        helper.highlightElement(BridePageLocators.firstProduct, "First product", test);
        helper.clickOnElement(BridePageLocators.firstProduct);
        helper.switchWindow();

        ReporterUtil.attachScreenshot("ClickFirstProduct", test,
            "Clicked on first product and switched window", Status.INFO);
    }

    /**
     * Method Name: clickBuyNow
     * Author: Nikitta Kuriakose
     * Description: Highlights and clicks the "Buy Now" button, then attaches a screenshot.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void clickBuyNow(ExtentTest test) {
        helper.highlightElement(BridePageLocators.buyNow, "Buy Now button", test);
        helper.clickOnElement(BridePageLocators.buyNow);

        ReporterUtil.attachScreenshot("ClickBuyNow", test,
            "Clicked on Buy Now button", Status.INFO);
    }

    /**
     * Method Name: verifyWarning
     * Author: Nikitta Kuriakose
     * Description: Highlights and verifies the warning text using data from Excel,
     *              attaches a screenshot, and performs assertion.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     * Throws: Exception if Excel data cannot be read
     */
    public void verifyWarning(ExtentTest test) throws Exception {
        String expectedText = ExcelReaderUtil.readData(
            ConfigReaderUtil.getProperty("excel.path"),  
            ConfigReaderUtil.getProperty("excel.sheet"),
            8,
            0
        );

        helper.highlightElement(BridePageLocators.warning, "Warning message", test);
        helper.verifyText(BridePageLocators.warning, expectedText);

        ReporterUtil.attachScreenshot("VerifyWarning", test,
            "Verified warning text: " + expectedText, Status.PASS);

        helper.assertAll();
    }
}