package pages;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.VisionAndMissionPageLocators;
import utils.ConfigReaderUtil;
import utils.ExcelReaderUtil;
import utils.ReporterUtil;
import utils.WebDriverHelper;

/**
 * Class Name: VisionAndMissionPageActions
 * Author: Nikitta Kuriakose
 * Description: Page Action class for handling user interactions on the Vision and Mission page.
 *              Uses WebDriverHelper for Selenium actions, ExcelReaderUtil for test data,
 *              and ReporterUtil for reporting.
 */
public class VisionAndMissionPageActions {

    WebDriverHelper helper;

    /**
     * Constructor Name: VisionAndMissionPageActions
     * Author: Nikitta Kuriakose
     * Description: Initializes the VisionAndMissionPageActions class with a WebDriverHelper instance.
     * Parameters:
     *   - WebDriver driver: Selenium WebDriver instance
     */
    public VisionAndMissionPageActions(WebDriver driver) {
        this.helper = new WebDriverHelper(driver);
    }

    /**
     * Method Name: verifyHeading
     * Author: Nikitta Kuriakose
     * Description: Highlights the heading element and verifies its text against the expected value
     *              retrieved from Excel data. Attaches a screenshot and performs assertion.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void verifyHeading(ExtentTest test) throws Exception {
        String expectedHeading = ExcelReaderUtil.readData(
                ConfigReaderUtil.getProperty("excel.path"),
                ConfigReaderUtil.getProperty("excel.sheet"),
                11,
                0
        );

        helper.highlightElement(VisionAndMissionPageLocators.heading, "Vision and Mission heading text", test);
        helper.verifyText(VisionAndMissionPageLocators.heading, expectedHeading);
        helper.assertAll();

        ReporterUtil.attachScreenshot("VerifyHeading", test,
            "Verified heading is " + expectedHeading, Status.PASS);
    }
}