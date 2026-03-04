package pages;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.ChocolatePageLocators;
import utils.ReporterUtil;
import utils.WebDriverHelper;

/**
 * Class Name: ChocolatePageActions
 * Author: Nikitta Kuriakose
 * Description: Page Action class for handling user interactions on the Chocolate page.
 *              Uses WebDriverHelper for Selenium actions and ReporterUtil for reporting.
 */
public class ChocolatePageActions {

    WebDriverHelper helper;

    /**
     * Constructor Name: ChocolatePageActions
     * Author: Nikitta Kuriakose
     * Description: Initializes the ChocolatePageActions class with a WebDriverHelper instance.
     * Parameters:
     *   - WebDriver driver: Selenium WebDriver instance
     */
    public ChocolatePageActions(WebDriver driver) {
        this.helper = new WebDriverHelper(driver);
    }

    /**
     * Method Name: clickFirstChocolate
     * Author: Nikitta Kuriakose
     * Description: Highlights and clicks the first chocolate product, switches to the new window,
     *              and attaches a screenshot for reporting.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void clickFirstChocolate(ExtentTest test) {
        helper.highlightElement(ChocolatePageLocators.firstChocolate, "First chocolate product", test);
        helper.clickOnElement(ChocolatePageLocators.firstChocolate);
        helper.switchWindow();

        ReporterUtil.attachScreenshot("ClickFirstChocolate", test,
            "Clicked on first chocolate product", Status.INFO);
    }

    /**
     * Method Name: clickDescription
     * Author: Nikitta Kuriakose
     * Description: Clicks on the product description using JavaScript, hovers over it,
     *              highlights it, and attaches a screenshot.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void clickDescription(ExtentTest test) {
        helper.jsClick(ChocolatePageLocators.description);
        helper.hoverOverElement(ChocolatePageLocators.description);
        helper.highlightElement(ChocolatePageLocators.description, "Product description section", test);

        ReporterUtil.attachScreenshot("ClickDescription", test,
            "Clicked on product description", Status.INFO);
    }
    
    /**
     * Method Name: clickDeliveryInfo
     * Author: Nikitta Kuriakose
     * Description: Clicks on the delivery information using JavaScript, hovers over it,
     *              highlights it, and attaches a screenshot.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void clickDeliveryInfo(ExtentTest test) {
        helper.jsClick(ChocolatePageLocators.deliveryInfo);
        helper.hoverOverElement(ChocolatePageLocators.deliveryInfo);
        helper.highlightElement(ChocolatePageLocators.deliveryInfo, "Delivery info section", test);

        ReporterUtil.attachScreenshot("ClickDeliveryInfo", test,
            "Clicked on delivery information", Status.INFO);
    }
    
    /**
     * Method Name: clickInstructions
     * Author: Nikitta Kuriakose
     * Description: Clicks on the product instructions using JavaScript, hovers over them,
     *              highlights them, and attaches a screenshot.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void clickInstructions(ExtentTest test) {
        helper.jsClick(ChocolatePageLocators.instructions);
        helper.hoverOverElement(ChocolatePageLocators.instructions);
        helper.highlightElement(ChocolatePageLocators.instructions, "Product instructions section", test);

        ReporterUtil.attachScreenshot("ClickInstructions", test,
            "Clicked on product instructions", Status.INFO);
    }
    
    /**
     * Method Name: verifyDescription
     * Author: Nikitta Kuriakose
     * Description: Highlights and verifies that the product description text is displayed,
     *              attaches a screenshot, and performs assertion.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void verifyDescription(ExtentTest test) {
        helper.highlightElement(ChocolatePageLocators.descriptionText, "Product description text", test);
        helper.verifyIsDisplayed(ChocolatePageLocators.descriptionText);
        
        ReporterUtil.attachScreenshot("VerifyDescription", test,
            "Verified product description is displayed", Status.PASS);
        
        helper.assertAll();
    }

    /**
     * Method Name: verifyDelivery
     * Author: Nikitta Kuriakose
     * Description: Highlights and verifies that the delivery information text is displayed,
     *              attaches a screenshot, and performs assertion.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void verifyDelivery(ExtentTest test) {
        helper.highlightElement(ChocolatePageLocators.deliveryInfoText, "Delivery info text", test);
        helper.verifyIsDisplayed(ChocolatePageLocators.deliveryInfoText);
        
        ReporterUtil.attachScreenshot("VerifyDelivery", test,
            "Verified delivery information is displayed", Status.PASS);
        
        helper.assertAll();
    }

    /**
     * Method Name: verifyInstruction
     * Author: Nikitta Kuriakose
     * Description: Highlights and verifies that the product instructions text is displayed,
     *              attaches a screenshot, and performs assertion.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void verifyInstruction(ExtentTest test) {
        helper.highlightElement(ChocolatePageLocators.instructionsText, "Product instructions text", test);
        helper.verifyIsDisplayed(ChocolatePageLocators.instructionsText);
        
        ReporterUtil.attachScreenshot("VerifyInstruction", test,
            "Verified product instructions are displayed", Status.PASS);
        
        helper.assertAll();
    }
}