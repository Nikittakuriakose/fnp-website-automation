package pages;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.MixedFlowerPageLocators;
import utils.ReporterUtil;
import utils.WebDriverHelper;

/**
 * Class Name: MixedFlowerPageActions
 * Author: Nikitta Kuriakose
 * Description: Page Action class for handling user interactions on the Mixed Flower page.
 *              Uses WebDriverHelper for Selenium actions and ReporterUtil for reporting.
 */
public class MixedFlowerPageActions {

    WebDriverHelper helper;

    /**
     * Constructor Name: MixedFlowerPageActions
     * Author: Nikitta Kuriakose
     * Description: Initializes the MixedFlowerPageActions class with a WebDriverHelper instance.
     * Parameters:
     *   - WebDriver driver: Selenium WebDriver instance
     */
    public MixedFlowerPageActions(WebDriver driver) {
        this.helper = new WebDriverHelper(driver);
    }

    /**
     * Method Name: clickFirstFlower
     * Author: Nikitta Kuriakose
     * Description: Highlights and clicks on the first flower product, then switches to the new window.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void clickFirstFlower(ExtentTest test) {
        helper.highlightElement(MixedFlowerPageLocators.firstFlower, "First flower product", test);
        helper.clickOnElement(MixedFlowerPageLocators.firstFlower);
        helper.switchWindow();

        ReporterUtil.attachScreenshot("ClickFirstFlower", test,
            "Clicked on first flower product", Status.INFO);
    }

    /**
     * Method Name: scrollToTimeLeft
     * Author: Nikitta Kuriakose
     * Description: Scrolls to and hovers over the "Time Left" section.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void scrollToTimeLeft(ExtentTest test) {
        helper.highlightElement(MixedFlowerPageLocators.timeLeft, "Time Left section", test);
        helper.hoverOverElement(MixedFlowerPageLocators.timeLeft);

        ReporterUtil.attachScreenshot("ScrollToTimeLeft", test,
            "Scrolled/hovered to Time Left section", Status.INFO);
    }

    /**
     * Method Name: veirfyTimeLeft
     * Author: Nikitta Kuriakose
     * Description: Highlights and verifies that the "Time Left" section is displayed,
     *              fetches its text, and attaches a screenshot.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void veirfyTimeLeft(ExtentTest test) {
        helper.highlightElement(MixedFlowerPageLocators.timeLeft, "Time Left section", test); 
        helper.verifyIsDisplayed(MixedFlowerPageLocators.timeLeft);
        
        String time = helper.getText(MixedFlowerPageLocators.timeLeft);

        ReporterUtil.attachScreenshot("GetTimeLeft", test,
            "Fetched Time Left text: " + time, Status.PASS);
        
        helper.assertAll();
    }
}