package pages;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.RosesPageLocators;
import utils.ConfigReaderUtil;
import utils.ExcelReaderUtil;
import utils.ReporterUtil;
import utils.WebDriverHelper;

/**
 * Class Name: RosesPageActions
 * Author: Nikitta Kuriakose
 * Description: Page Action class for handling user interactions on the Roses page.
 *              Uses WebDriverHelper for Selenium actions, ExcelReaderUtil for test data,
 *              and ReporterUtil for reporting.
 */
public class RosesPageActions {

    WebDriverHelper helper;

    /**
     * Constructor Name: RosesPageActions
     * Author: Nikitta Kuriakose
     * Description: Initializes the RosesPageActions class with a WebDriverHelper instance.
     * Parameters:
     *   - WebDriver driver: Selenium WebDriver instance
     */
    public RosesPageActions(WebDriver driver) {
        this.helper = new WebDriverHelper(driver);
    }

    /**
     * Method Name: clickMinimum
     * Author: Nikitta Kuriakose
     * Description: Highlights and clicks on the "Minimum" field.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void clickMinimum(ExtentTest test) {
        helper.highlightElement(RosesPageLocators.minimum, "Minimum price field", test);
        helper.clickOnElement(RosesPageLocators.minimum);

        ReporterUtil.attachScreenshot("ClickMinimum", test,
            "Clicked on Minimum field", Status.INFO);
    }

    /**
     * Method Name: sendMinimumValue
     * Author: Nikitta Kuriakose
     * Description: Sends a minimum value to the "Minimum" field using Excel test data.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void sendMinimumValue(ExtentTest test) throws Exception {
        helper.highlightElement(RosesPageLocators.minimum, "Minimum price field", test);
        helper.sendKeys(
            RosesPageLocators.minimum,
            ExcelReaderUtil.readData(ConfigReaderUtil.getProperty("excel.path"),
                                     ConfigReaderUtil.getProperty("excel.sheet"), 6, 0)
        );

        ReporterUtil.attachScreenshot("SendMinimumValue", test,
            "Entered minimum value", Status.INFO);
    }

    /**
     * Method Name: enterMinimumValue
     * Author: Nikitta Kuriakose
     * Description: Performs an Enter action on the "Minimum" field.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void enterMinimumValue(ExtentTest test) {
        helper.highlightElement(RosesPageLocators.minimum, "Minimum price field", test);
        helper.enterAction(RosesPageLocators.minimum);

        ReporterUtil.attachScreenshot("EnterMinimumValue", test,
            "Performed Enter action on Minimum field", Status.INFO);
    }

    /**
     * Method Name: verifyPrice
     * Author: Nikitta Kuriakose
     * Description: Highlights and verifies that the price element is displayed, fetches its text,
     *              and attaches a screenshot.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void verifyPrice(ExtentTest test) {
        helper.hoverOverElement(RosesPageLocators.price);
        helper.highlightElement(RosesPageLocators.price, "Product price element", test);
        helper.verifyIsDisplayed(RosesPageLocators.price);
        
        String price = helper.getText(RosesPageLocators.price);

        ReporterUtil.attachScreenshot("VerifyPrice", test,
            "Price of Product: " + price, Status.PASS);
        
        helper.assertAll();
    }
}