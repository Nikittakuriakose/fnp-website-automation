package pages;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.HomeDecorPageLocators;
import utils.WebDriverHelper;
import utils.ConfigReaderUtil;
import utils.ExcelReaderUtil;
import utils.ReporterUtil;

/**
 * Class Name: HomeDecorPageActions
 * Author: Nikitta Kuriakose
 * Description: Page Action class for handling user interactions on the Home Decor page.
 *              Uses WebDriverHelper for Selenium actions, ExcelReaderUtil for test data,
 *              and ReporterUtil for reporting.
 */
public class HomeDecorPageActions {

    WebDriverHelper helper;

    /**
     * Constructor Name: HomeDecorPageActions
     * Author: Nikitta Kuriakose
     * Description: Initializes the HomeDecorPageActions class with a WebDriverHelper instance.
     * Return: null
     * Parameters:
     *   - WebDriver driver: Selenium WebDriver instance
     */
    public HomeDecorPageActions(WebDriver driver) {
        this.helper = new WebDriverHelper(driver);
    }
    
    /**
     * Method Name: clickBestSellerProduct
     * Author: Nikitta Kuriakose
     * Description: Highlights and clicks the "Best Seller" product, switches to the new window,
     *              and attaches a screenshot for reporting.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void clickBestSellerProduct(ExtentTest test) {
        helper.highlightElement(HomeDecorPageLocators.bestSeller, "Best Seller product", test);
        helper.clickOnElement(HomeDecorPageLocators.bestSeller);
        helper.switchWindow();

        ReporterUtil.attachScreenshot("ClickBestSellerProduct", test,
            "Clicked on Best Seller product and switched window", Status.INFO);
    }
    
    /**
     * Method Name: verifyBestSeller
     * Author: Nikitta Kuriakose
     * Description: Verifies that the "Best Seller" text matches the expected value from Excel data,
     *              attaches a screenshot, and performs assertion.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     * Throws:
     *   - Exception if Excel data cannot be read
     */
    public void verifyBestSeller(ExtentTest test) throws Exception {
        helper.highlightElement(HomeDecorPageLocators.text, "Best Seller text element", test);
        helper.verifyText(HomeDecorPageLocators.text,
            ExcelReaderUtil.readData(ConfigReaderUtil.getProperty("excel.path"),
                                     ConfigReaderUtil.getProperty("excel.sheet"), 17, 0));

        ReporterUtil.attachScreenshot("VerifyBestSeller", test,
            "Verified Best Seller text", Status.PASS);

        helper.assertAll();
    }
}