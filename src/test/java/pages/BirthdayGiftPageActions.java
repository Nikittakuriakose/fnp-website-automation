package pages;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.BirthdayGiftPageLocators;
import utils.WebDriverHelper;
import utils.ConfigReaderUtil;
import utils.ExcelReaderUtil;
import utils.ReporterUtil;

/**
 * Class Name: BirthdayGiftPageActions
 * Author: Nikitta Kuriakose
 * Description: Page Action class for handling user interactions on the Birthday Gift page.
 *              Uses WebDriverHelper for Selenium actions and ReporterUtil for reporting.
 */
public class BirthdayGiftPageActions {

    WebDriverHelper helper;

    /**
     * Constructor Name: BirthdayGiftPageActions
     * Author: Nikitta Kuriakose
     * Description: Initializes the BirthdayGiftPageActions class with a WebDriverHelper instance.
     * Parameters:
     *   - WebDriver driver: Selenium WebDriver instance
     */
    public BirthdayGiftPageActions(WebDriver driver) {
        this.helper = new WebDriverHelper(driver);
    }
    
    /**
     * Method Name: clickFirstProduct
     * Author: Nikitta Kuriakose
     * Description: Highlights and clicks the first product with short delivery,
     *              switches to the new window, and attaches a screenshot.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void clickFirstProduct(ExtentTest test) {
        helper.highlightElement(BirthdayGiftPageLocators.firstProductWithShortDelivery, 
                                "First Birthday Gift product with short delivery", test);
        helper.clickOnElement(BirthdayGiftPageLocators.firstProductWithShortDelivery);
        helper.switchWindow();

        ReporterUtil.attachScreenshot("ClickFirstBirthdayGift", test,
            "Clicked on first Birthday Gift product with short delivery and switched window", Status.INFO);
    }
    
    /**
     * Method Name: verifyDeliveryTime
     * Author: Nikitta Kuriakose
     * Description: Highlights and verifies the delivery time text using data from Excel,
     *              attaches a screenshot, and performs assertion.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     * Throws: Exception if Excel data cannot be read
     */
    public void verifyDeliveryTime(ExtentTest test) throws Exception {
        helper.highlightElement(BirthdayGiftPageLocators.textOfDelivery, 
                                "Delivery time text", test);
        helper.verifyText(BirthdayGiftPageLocators.textOfDelivery,
            ExcelReaderUtil.readData(ConfigReaderUtil.getProperty("excel.path"),  
                                     ConfigReaderUtil.getProperty("excel.sheet"), 15, 0));

        ReporterUtil.attachScreenshot("VerifyDeliveryTime", test,
            "Verified delivery time as 30-60 minutes", Status.PASS);
        
        helper.assertAll();
    }
}