package pages;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.CartPageLocators;
import uistore.FirstExoticFlowerPageLocators;
import utils.WebDriverHelper;
import utils.ReporterUtil;

/**
 * Class Name: CartPageActions
 * Author: Nikitta Kuriakose
 * Description: Page Action class for handling user interactions on the Cart page.
 *              Uses WebDriverHelper for Selenium actions and ReporterUtil for reporting.
 */
public class CartPageActions {

    WebDriverHelper helper;

    /**
     * Constructor Name: CartPageActions
     * Author: Nikitta Kuriakose
     * Description: Initializes the CartPageActions class with a WebDriverHelper instance.
     * Parameters:
     *   - WebDriver driver: Selenium WebDriver instance
     */
    public CartPageActions(WebDriver driver) {
        this.helper = new WebDriverHelper(driver);
    }

    /**
     * Method Name: clickAdd
     * Author: Nikitta Kuriakose
     * Description: Highlights and clicks the "Add" button, then attaches a screenshot for reporting.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void clickAdd(ExtentTest test) {
        helper.highlightElement(CartPageLocators.add, "Add button", test);
        helper.clickOnElement(CartPageLocators.add);

        ReporterUtil.attachScreenshot("ClickAdd", test,
            "Clicked on Add button", Status.INFO);
    }

    /**
     * Method Name: clickConfirm
     * Author: Nikitta Kuriakose
     * Description: Highlights and clicks the "Confirm" button, then attaches a screenshot for reporting.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void clickConfirm(ExtentTest test) {
        helper.highlightElement(CartPageLocators.confirmButton, "Confirm button", test);
        helper.clickOnElement(CartPageLocators.confirmButton);

        ReporterUtil.attachScreenshot("ClickConfirm", test,
            "Clicked on Confirm button", Status.INFO);
    }

    /**
     * Method Name: verifyCart
     * Author: Nikitta Kuriakose
     * Description: Highlights and verifies that the cart icon is displayed,
     *              performs assertion, and attaches a screenshot for reporting.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void verifyCart(ExtentTest test) {
        helper.highlightElement(FirstExoticFlowerPageLocators.cart, "Cart icon", test);
        helper.verifyIsDisplayed(FirstExoticFlowerPageLocators.cart);
        
        helper.assertAll();
        
        ReporterUtil.attachScreenshot("VerifyCart", test,
            "Verified cart icon is displayed", Status.PASS);
        
        helper.assertAll();
    }
}