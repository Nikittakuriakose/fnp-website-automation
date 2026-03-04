package pages;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.HatkeGiftsPageLocators;
import utils.WebDriverHelper;
import utils.ReporterUtil;

/**
 * Class Name: HatkeGiftsPageActions
 * Author: Nikitta Kuriakose
 * Description: Page Action class for handling user interactions on the Hatke Gifts page.
 *              Uses WebDriverHelper for Selenium actions and ReporterUtil for reporting.
 */
public class HatkeGiftsPageActions {

    WebDriverHelper helper;

    /**
     * Constructor Name: HatkeGiftsPageActions
     * Author: Nikitta Kuriakose
     * Description: Initializes the HatkeGiftsPageActions class with a WebDriverHelper instance.
     * Return: null
     * Parameters:
     *   - WebDriver driver: Selenium WebDriver instance
     */
    public HatkeGiftsPageActions(WebDriver driver) {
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
        helper.highlightElement(HatkeGiftsPageLocators.sort, "Sort option", test);
        helper.clickOnElement(HatkeGiftsPageLocators.sort);

        ReporterUtil.attachScreenshot("ClickSort", test,
            "Clicked on Sort option", Status.INFO);
    }
    
    /**
     * Method Name: selectPriceRange
     * Author: Nikitta Kuriakose
     * Description: Highlights and selects the "Price Range" filter option.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void selectPriceRange(ExtentTest test) {
        helper.highlightElement(HatkeGiftsPageLocators.priceRange, "Price Range filter option", test);
        helper.clickOnElement(HatkeGiftsPageLocators.priceRange);

        ReporterUtil.attachScreenshot("SelectPriceRange", test,
            "Selected Price Range filter", Status.INFO);
    }
    
    /**
     * Method Name: verifyPriceRange
     * Author: Nikitta Kuriakose
     * Description: Verifies that the "Price Range" filter is displayed.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void verifyPriceRange(ExtentTest test) {
        helper.highlightElement(HatkeGiftsPageLocators.priceRange, "Price Range filter option", test);
        helper.verifyIsDisplayed(HatkeGiftsPageLocators.priceRange);

        ReporterUtil.attachScreenshot("VerifyPriceRange", test,
            "Verified Price Range filter is displayed", Status.PASS);

        helper.assertAll();
    }
}