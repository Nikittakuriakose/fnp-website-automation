package pages;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.FlowerBestSellerPageLocators;
import utils.WebDriverHelper;
import utils.ReporterUtil;

/**
 * Class Name: FlowerBestSellersPageActions
 * Author: Nikitta Kuriakose
 * Description: Page Action class for handling user interactions on the Flower Best Sellers page.
 *              Uses WebDriverHelper for Selenium actions and ReporterUtil for reporting.
 */
public class FlowerBestSellersPageActions {

    WebDriverHelper helper;

    /**
     * Constructor Name: FlowerBestSellersPageActions
     * Author: Nikitta Kuriakose
     * Description: Initializes the FlowerBestSellersPageActions class with a WebDriverHelper instance.
     * Return: null
     * Parameters:
     *   - WebDriver driver: Selenium WebDriver instance
     */
    public FlowerBestSellersPageActions(WebDriver driver) {
        this.helper = new WebDriverHelper(driver);
    }

    /**
     * Method Name: selectGiftType
     * Author: Nikitta Kuriakose
     * Description: Scrolls to and clicks the "Gift Type (+)" button.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void selectGiftType(ExtentTest test) {
        helper.jsScroll(FlowerBestSellerPageLocators.plusButton);
        helper.highlightElement(FlowerBestSellerPageLocators.plusButton, "Gift Type (+) button", test);
        helper.clickOnElement(FlowerBestSellerPageLocators.plusButton);

        ReporterUtil.attachScreenshot("SelectGiftType", test,
            "Clicked on Gift Type (+) button", Status.INFO);
    }

    /**
     * Method Name: selectFirstOption
     * Author: Nikitta Kuriakose
     * Description: Selects the first option in the gift type list.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void selectFirstOption(ExtentTest test) {
        helper.highlightElement(FlowerBestSellerPageLocators.firstOption, "First option in gift type list", test);
        helper.clickOnElement(FlowerBestSellerPageLocators.firstOption);

        ReporterUtil.attachScreenshot("SelectFirstOption", test,
            "Selected the first option", Status.INFO);
    }

    /**
     * Method Name: scrollToClearButton
     * Author: Nikitta Kuriakose
     * Description: Scrolls to and hovers over the "Clear All" button.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void scrollToClearButton(ExtentTest test) {
        helper.jsScroll(FlowerBestSellerPageLocators.clearAll);
        helper.highlightElement(FlowerBestSellerPageLocators.clearAll, "Clear All button", test);
        helper.hoverOverElement(FlowerBestSellerPageLocators.clearAll);

        ReporterUtil.attachScreenshot("ScrollToClearButton", test,
            "Scrolled to Clear All button", Status.INFO);
    }

    /**
     * Method Name: clickClearAll
     * Author: Nikitta Kuriakose
     * Description: Clicks the "Clear All" button.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void clickClearAll(ExtentTest test) {
        helper.highlightElement(FlowerBestSellerPageLocators.clearAll, "Clear All button", test);
        helper.clickOnElement(FlowerBestSellerPageLocators.clearAll);

        ReporterUtil.attachScreenshot("ClickClearAll", test,
            "Clicked on Clear All button", Status.INFO);
    }

    /**
     * Method Name: verifyUnchecked
     * Author: Nikitta Kuriakose
     * Description: Verifies that the first option checkbox is unchecked.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void verifyUnchecked(ExtentTest test) {
        helper.highlightElement(FlowerBestSellerPageLocators.firstOption, "First option checkbox", test);
        helper.verifyUnchecked(FlowerBestSellerPageLocators.firstOption);

        ReporterUtil.attachScreenshot("VerifyUnchecked", test,
            "Verified checkbox is unchecked", Status.PASS);

        helper.assertAll();
    }

    /**
     * Method Name: clickFirstProduct
     * Author: Nikitta Kuriakose
     * Description: Clicks on the first product and switches to the new window.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void clickFirstProduct(ExtentTest test) {
        helper.highlightElement(FlowerBestSellerPageLocators.firstProduct, "First product", test);
        helper.clickOnElement(FlowerBestSellerPageLocators.firstProduct);
        helper.switchWindow();

        ReporterUtil.attachScreenshot("ClickFirstProduct", test,
            "Clicked on first product and switched window", Status.INFO);
    }

    /**
     * Method Name: scrollToOffers
     * Author: Nikitta Kuriakose
     * Description: Scrolls to the offers section.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void scrollToOffers(ExtentTest test) {
        helper.jsScroll(FlowerBestSellerPageLocators.offersAvailable);
        helper.highlightElement(FlowerBestSellerPageLocators.offersAvailable, "Offers section", test);

        ReporterUtil.attachScreenshot("ScrollToOffers", test,
            "Scrolled to offers section", Status.INFO);
    }

    /**
     * Method Name: verifyList
     * Author: Nikitta Kuriakose
     * Description: Verifies that the list of offers is displayed and logs the count.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void verifyList(ExtentTest test) {
        helper.verifyIsDisplayed(FlowerBestSellerPageLocators.listOfOffers);
        int offers = helper.getList(FlowerBestSellerPageLocators.listOfOffers).size();

        ReporterUtil.attachScreenshot("GetList", test,
            "Fetched list of offers, count: " + offers, Status.PASS);

        helper.assertAll();
    }

    /**
     * Method Name: clickImage
     * Author: Nikitta Kuriakose
     * Description: Clicks on the product image.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void clickImage(ExtentTest test) {
        helper.highlightElement(FlowerBestSellerPageLocators.image, "Product image", test);
        helper.clickOnElement(FlowerBestSellerPageLocators.image);

        ReporterUtil.attachScreenshot("ClickImage", test,
            "Clicked on product image", Status.INFO);
    }

    /**
     * Method Name: verifyCloseButton
     * Author: Nikitta Kuriakose
     * Description: Verifies that the close button is displayed.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void verifyCloseButton(ExtentTest test) {
        helper.highlightElement(FlowerBestSellerPageLocators.closeButton, "Close button", test);
        helper.verifyIsDisplayed(FlowerBestSellerPageLocators.closeButton);

        ReporterUtil.attachScreenshot("VerifyCloseButton", test,
            "Verified close button is displayed", Status.PASS);

        helper.assertAll();
    }
}