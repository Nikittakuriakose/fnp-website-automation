package pages;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.LilyPageLocators;
import utils.ConfigReaderUtil;
import utils.ExcelReaderUtil;
import utils.ReporterUtil;
import utils.WebDriverHelper;

/**
 * Class Name: LilyPageActions
 * Author: Nikitta Kuriakose
 * Description: Page Action class for handling user interactions on the Lily page.
 *              Uses WebDriverHelper for Selenium actions, ExcelReaderUtil for test data,
 *              and ReporterUtil for reporting.
 */
public class LilyPageActions {

    WebDriverHelper helper;

    /**
     * Constructor Name: LilyPageActions
     * Author: Nikitta Kuriakose
     * Description: Initializes the LilyPageActions class with a WebDriverHelper instance.
     * Parameters:
     *   - WebDriver driver: Selenium WebDriver instance
     */
    public LilyPageActions(WebDriver driver) {
        this.helper = new WebDriverHelper(driver);
    }

    /**
     * Method Name: verifyHeading
     * Author: Nikitta Kuriakose
     * Description: Highlights the heading element and verifies that its text matches the expected value
     *              retrieved from Excel data. Attaches a screenshot and performs assertion.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     * @throws Exception 
     */
    public void verifyHeading(ExtentTest test) throws Exception {
        helper.highlightElement(LilyPageLocators.heading, "Lilies heading text", test);
        helper.verifyText(LilyPageLocators.heading,
            ExcelReaderUtil.readData(ConfigReaderUtil.getProperty("excel.path"),
                                     ConfigReaderUtil.getProperty("excel.sheet"), 18, 0));

        ReporterUtil.attachScreenshot("VerifyHeading", test,
            "Verified heading as 'Lilies'", Status.PASS);

        helper.assertAll();
    }
}