package pages;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.FirstExoticFlowerPageLocators;
import utils.ReporterUtil;
import utils.WebDriverHelper;

/**
 * Class Name: FirstExoticFlowerPageActions
 * Author: Nikitta Kuriakose
 * Description: Page Action class for handling user interactions on the First Exotic Flower page.
 *              Uses WebDriverHelper for Selenium actions and ReporterUtil for reporting.
 */
public class FirstExoticFlowerPageActions {

    WebDriverHelper helper;

    /**
     * Constructor Name: FirstExoticFlowerPageActions
     * Author: Nikitta Kuriakose
     * Description: Initializes the FirstExoticFlowerPageActions class with a WebDriverHelper instance.
     * Return: null
     * Parameters:
     *   - WebDriver driver: Selenium WebDriver instance
     */
    public FirstExoticFlowerPageActions(WebDriver driver) {
        this.helper = new WebDriverHelper(driver);
    }

    /**
     * Method Name: selectTomorrow
     * Author: Nikitta Kuriakose
     * Description: Highlights and selects the "Tomorrow" delivery date option.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void selectTomorrow(ExtentTest test) {
        helper.highlightElement(FirstExoticFlowerPageLocators.tommorow, "Tomorrow delivery option", test);
        helper.jsClick(FirstExoticFlowerPageLocators.tommorow);

        ReporterUtil.attachScreenshot("TomorrowDelivery", test,
            "Selected Tomorrow delivery date", Status.INFO);
    }

    /**
     * Method Name: selectDeliveryType
     * Author: Nikitta Kuriakose
     * Description: Highlights and selects the "Express Delivery" option.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void selectDeliveryType(ExtentTest test) {
        helper.highlightElement(FirstExoticFlowerPageLocators.expressDelivery, "Express Delivery option", test);
        helper.jsClick(FirstExoticFlowerPageLocators.expressDelivery);

        ReporterUtil.attachScreenshot("ExpressDelivery", test,
            "Selected Express Delivery", Status.INFO);
    }

    /**
     * Method Name: selectTimeSlot
     * Author: Nikitta Kuriakose
     * Description: Highlights and selects a delivery time slot.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void selectTimeSlot(ExtentTest test) {
        helper.highlightElement(FirstExoticFlowerPageLocators.timeSlot, "Delivery time slot", test);
        helper.jsClick(FirstExoticFlowerPageLocators.timeSlot);

        ReporterUtil.attachScreenshot("TimeSlot", test,
            "Selected Time Slot", Status.INFO);
    }

    /**
     * Method Name: clickAddToCart
     * Author: Nikitta Kuriakose
     * Description: Highlights and clicks the "Add to Cart" button.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void clickAddToCart(ExtentTest test) {
        helper.highlightElement(FirstExoticFlowerPageLocators.addToCart, "Add to Cart button", test);
        helper.clickOnElement(FirstExoticFlowerPageLocators.addToCart);

        ReporterUtil.attachScreenshot("AddToCart", test,
            "Clicked Add to Cart", Status.INFO);
    }

    /**
     * Method Name: clickContinue
     * Author: Nikitta Kuriakose
     * Description: Highlights and clicks the "Continue" button.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void clickContinue(ExtentTest test) {
        helper.highlightElement(FirstExoticFlowerPageLocators.continueButton, "Continue button", test);
        helper.clickOnElement(FirstExoticFlowerPageLocators.continueButton);

        ReporterUtil.attachScreenshot("ContinueButton", test,
            "Clicked Continue button", Status.INFO);
    }
    
    /**
     * Method Name: verifyCart
     * Author: Nikitta Kuriakose
     * Description: Highlights and verifies that the cart icon is displayed.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void verifyCart(ExtentTest test) {
        helper.highlightElement(FirstExoticFlowerPageLocators.cart, "Cart icon", test);
        helper.verifyIsDisplayed(FirstExoticFlowerPageLocators.cart);

        ReporterUtil.attachScreenshot("VerifyCart", test,
            "Verified cart icon is displayed", Status.PASS);

        helper.assertAll();
    }
}