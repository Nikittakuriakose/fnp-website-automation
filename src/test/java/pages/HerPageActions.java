package pages;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.HerPageLocators;
import utils.WebDriverHelper;
import utils.ReporterUtil;

/**
 * Class Name: HerPageActions
 * Author: Nikitta Kuriakose
 * Description: Page Action class for handling user interactions on the "Her" page.
 *              Uses WebDriverHelper for Selenium actions and ReporterUtil for reporting.
 */
public class HerPageActions {

    WebDriverHelper helper;

    /**
     * Constructor Name: HerPageActions
     * Author: Nikitta Kuriakose
     * Description: Initializes the HerPageActions class with a WebDriverHelper instance.
     * Return: null
     * Parameters:
     *   - WebDriver driver: Selenium WebDriver instance
     */
    public HerPageActions(WebDriver driver) {
        this.helper = new WebDriverHelper(driver);
    }

    /**
     * Method Name: clickBrand
     * Author: Nikitta Kuriakose
     * Description: Scrolls to and clicks the "Brand" filter option.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void clickBrand(ExtentTest test) {
        helper.jsScroll(HerPageLocators.brand);
        helper.highlightElement(HerPageLocators.brand, "Brand filter option", test);
        helper.clickOnElement(HerPageLocators.brand);

        ReporterUtil.attachScreenshot("ClickBrand", test,
            "Clicked on Brand filter", Status.INFO);
    }

    /**
     * Method Name: selectFirstOption
     * Author: Nikitta Kuriakose
     * Description: Selects the first option under the "Brand" filter.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void selectFirstOption(ExtentTest test) {
        helper.highlightElement(HerPageLocators.firstOption, "First option under Brand filter", test);
        helper.clickOnElement(HerPageLocators.firstOption);

        ReporterUtil.attachScreenshot("SelectFirstOption", test,
            "Selected the first option under Brand filter", Status.INFO);
    }

    /**
     * Method Name: selectSecondOption
     * Author: Nikitta Kuriakose
     * Description: Selects the second option under the "Brand" filter.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void selectSecondOption(ExtentTest test) {
        helper.highlightElement(HerPageLocators.secondOption, "Second option under Brand filter", test);
        helper.clickOnElement(HerPageLocators.secondOption);

        ReporterUtil.attachScreenshot("SelectSecondOption", test,
            "Selected the second option under Brand filter", Status.INFO);
    }

    /**
     * Method Name: verifyProductsSize
     * Author: Nikitta Kuriakose
     * Description: Verifies that the product list is displayed and logs its size.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void verifyProductsSize(ExtentTest test) {
        helper.verifyIsDisplayed(HerPageLocators.productList);
        int size = helper.getList(HerPageLocators.productList).size();

        ReporterUtil.attachScreenshot("GetProductsSize", test,
            "Fetched product list size: " + size, Status.PASS);

        helper.assertAll();
    }
}