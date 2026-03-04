package pages;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.CarnationPageLocators;
import utils.WebDriverHelper;
import utils.ConfigReaderUtil;
import utils.ExcelReaderUtil;
import utils.ReporterUtil;

/**
 * Class Name: CarnationPageActions
 * Author: Nikitta Kuriakose
 * Description: Page Action class for handling user interactions on the Carnation page.
 *              Uses WebDriverHelper for Selenium actions and ReporterUtil for reporting.
 */
public class CarnationPageActions {

    WebDriverHelper helper;

    /**
     * Constructor Name: CarnationPageActions
     * Author: Nikitta Kuriakose
     * Description: Initializes the CarnationPageActions class with a WebDriverHelper instance.
     * Parameters:
     *   - WebDriver driver: Selenium WebDriver instance
     */
    public CarnationPageActions(WebDriver driver) {
        this.helper = new WebDriverHelper(driver);
    }

    /**
     * Method Name: navigateBack
     * Author: Nikitta Kuriakose
     * Description: Highlights the heading element, navigates back to the previous page,
     *              and attaches a screenshot for reporting.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void navigateBack(ExtentTest test) {
        helper.highlightElement(CarnationPageLocators.heading, "Carnation page heading", test);
        helper.navigateBack();

        ReporterUtil.attachScreenshot("NavigateBack", test,
            "Navigated back from Carnation page", Status.INFO);
    }
    
    /**
     * Method Name: verifyHeading
     * Author: Nikitta Kuriakose
     * Description: Highlights and verifies the heading text using data from Excel,
     *              attaches a screenshot, and performs assertion.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     * Throws: Exception if Excel data cannot be read
     */
    public void verifyHeading(ExtentTest test) throws Exception {
        helper.highlightElement(CarnationPageLocators.heading, "Carnation page heading", test);
        helper.verifyText(CarnationPageLocators.heading,
            ExcelReaderUtil.readData(ConfigReaderUtil.getProperty("excel.path"),  
                                     ConfigReaderUtil.getProperty("excel.sheet"), 16, 0));

        ReporterUtil.attachScreenshot("VerifyHeading", test,
            "Verified heading as Carnations", Status.PASS);
        
        helper.assertAll();
    }
}