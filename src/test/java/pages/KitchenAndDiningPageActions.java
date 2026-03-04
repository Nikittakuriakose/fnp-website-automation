package pages;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.KitchenAndDiningPageLocators;
import utils.ConfigReaderUtil;
import utils.ExcelReaderUtil;
import utils.ReporterUtil;
import utils.WebDriverHelper;

/**
 * Class Name: KitchenAndDiningPageActions
 * Author: Nikitta Kuriakose
 * Description: Page Action class for handling user interactions on the Kitchen & Dining page.
 *              Uses WebDriverHelper for Selenium actions, ExcelReaderUtil for test data,
 *              and ReporterUtil for reporting.
 */
public class KitchenAndDiningPageActions {

    WebDriverHelper helper;

    /**
     * Constructor Name: KitchenAndDiningPageActions
     * Author: Nikitta Kuriakose
     * Description: Initializes the KitchenAndDiningPageActions class with a WebDriverHelper instance.
     * Parameters:
     *   - WebDriver driver: Selenium WebDriver instance
     */
    public KitchenAndDiningPageActions(WebDriver driver) {
        this.helper = new WebDriverHelper(driver);
    }

    /**
     * Method Name: clickProduct
     * Author: Nikitta Kuriakose
     * Description: Highlights and clicks on a Kitchen & Dining product, then switches to the new window.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void clickProduct(ExtentTest test) {
        helper.highlightElement(KitchenAndDiningPageLocators.kitchenProduct, "Kitchen & Dining product", test);
        helper.clickOnElement(KitchenAndDiningPageLocators.kitchenProduct);
        helper.switchWindow();

        ReporterUtil.attachScreenshot("ClickKitchenProduct", test,
            "Clicked on Kitchen & Dining product", Status.INFO);
    }

    /**
     * Method Name: clickHome
     * Author: Nikitta Kuriakose
     * Description: Highlights and clicks on the "Home" link.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void clickHome(ExtentTest test) {
        helper.highlightElement(KitchenAndDiningPageLocators.home, "Home link", test);
        helper.clickOnElement(KitchenAndDiningPageLocators.home);

        ReporterUtil.attachScreenshot("ClickHome", test,
            "Clicked on Home link", Status.INFO);
    }

    /**
     * Method Name: verifyUrl
     * Author: Nikitta Kuriakose
     * Description: Verifies that the current URL matches the expected URL from Excel data.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void verifyUrl(ExtentTest test) throws Exception {
        String expectedUrl = ExcelReaderUtil.readData(
                ConfigReaderUtil.getProperty("excel.path"),
                ConfigReaderUtil.getProperty("excel.sheet"), 4, 0);

        helper.verifyUrl(expectedUrl);
        helper.assertAll();

        ReporterUtil.attachScreenshot("VerifyUrl", test,
            "Verified URL is " + expectedUrl, Status.PASS);

        helper.assertAll();
    }
}