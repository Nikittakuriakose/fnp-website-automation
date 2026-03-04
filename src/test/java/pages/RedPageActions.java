package pages;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.RedPageLocators;
import utils.ConfigReaderUtil;
import utils.ExcelReaderUtil;
import utils.ReporterUtil;
import utils.WebDriverHelper;

/**
 * Class Name: RedPageActions
 * Author: Nikitta Kuriakose
 * Description: Page Action class for handling user interactions on the Red Flowers page.
 *              Uses WebDriverHelper for Selenium actions, ExcelReaderUtil for test data,
 *              and ReporterUtil for reporting.
 */
public class RedPageActions {

    WebDriverHelper helper;

    /**
     * Constructor Name: RedPageActions
     * Author: Nikitta Kuriakose
     * Description: Initializes the RedPageActions class with a WebDriverHelper instance.
     * Parameters:
     *   - WebDriver driver: Selenium WebDriver instance
     */
    public RedPageActions(WebDriver driver) {
        this.helper = new WebDriverHelper(driver);
    }

    /**
     * Method Name: clickSort
     * Author: Nikitta Kuriakose
     * Description: Highlights and clicks the "Sort" option.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void clickSort(ExtentTest test) {
        helper.highlightElement(RedPageLocators.sort, "Sort option", test);
        helper.clickOnElement(RedPageLocators.sort);

        ReporterUtil.attachScreenshot("ClickSort", test,
            "Clicked on Sort option", Status.INFO);
    }

    /**
     * Method Name: clickNew
     * Author: Nikitta Kuriakose
     * Description: Highlights and clicks the "New" filter option.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void clickNew(ExtentTest test) {
        helper.highlightElement(RedPageLocators.newFilter, "New filter option", test);
        helper.clickOnElement(RedPageLocators.newFilter);

        ReporterUtil.attachScreenshot("ClickNew", test,
            "Clicked on New filter", Status.INFO);
    }

    /**
     * Method Name: getList
     * Author: Nikitta Kuriakose
     * Description: Retrieves the list of flowers, calculates its size, and attaches a screenshot.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void getList(ExtentTest test) {
        List<WebElement> list = helper.getList(RedPageLocators.listOfFlowers);
        int size = list.size();

        ReporterUtil.attachScreenshot("GetList", test,
            "Fetched list of flowers. Count: " + size, Status.INFO);
    }

    /**
     * Method Name: verifyHeading
     * Author: Nikitta Kuriakose
     * Description: Highlights the heading element and verifies its text against expected value from Excel data.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void verifyHeading(ExtentTest test) throws Exception {
        helper.highlightElement(RedPageLocators.heading, "Red Flowers heading", test);
        helper.verifyText(RedPageLocators.heading,
            ExcelReaderUtil.readData(ConfigReaderUtil.getProperty("excel.path"),
                                     ConfigReaderUtil.getProperty("excel.sheet"), 20, 0));

        ReporterUtil.attachScreenshot("VerifyHeading", test,
            "Verified heading contains text: Red", Status.PASS);

        helper.assertAll();
    }
}