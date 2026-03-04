package pages;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.OrchidsPageLocators;
import utils.WebDriverHelper;
import utils.ConfigReaderUtil;
import utils.ExcelReaderUtil;
import utils.ReporterUtil;

/**
 * Class Name: OrchidsPageActions
 * Author: Nikitta Kuriakose
 * Description: Page Action class for handling user interactions on the Orchids page.
 *              Uses WebDriverHelper for Selenium actions, ExcelReaderUtil for test data,
 *              and ReporterUtil for reporting.
 */
public class OrchidsPageActions {

    WebDriverHelper helper;

    /**
     * Constructor Name: OrchidsPageActions
     * Author: Nikitta Kuriakose
     * Description: Initializes the OrchidsPageActions class with a WebDriverHelper instance.
     * Parameters:
     *   - WebDriver driver: Selenium WebDriver instance
     */
    public OrchidsPageActions(WebDriver driver) {
        this.helper = new WebDriverHelper(driver);
    }
    
    /**
     * Method Name: clickFirstOrchid
     * Author: Nikitta Kuriakose
     * Description: Highlights and clicks on the first Orchid product, then switches to the new window.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void clickFirstOrchid(ExtentTest test) {
        helper.highlightElement(OrchidsPageLocators.firstProduct, "First Orchid product", test);
        helper.clickOnElement(OrchidsPageLocators.firstProduct);
        helper.switchWindow();

        ReporterUtil.attachScreenshot("ClickFirstOrchid", test,
            "Clicked on first Orchid product and switched window", Status.INFO);
    }
    
    /**
     * Method Name: scrollToReviews
     * Author: Nikitta Kuriakose
     * Description: Scrolls to and highlights the Reviews section.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void scrollToReviews(ExtentTest test) {
        helper.highlightElement(OrchidsPageLocators.reviews, "Reviews section", test);
        helper.moveToElement(OrchidsPageLocators.reviews);

        ReporterUtil.attachScreenshot("ScrollToReviews", test,
            "Scrolled to Reviews section", Status.INFO);
    }
    
    /**
     * Method Name: verifyText
     * Author: Nikitta Kuriakose
     * Description: Highlights the Reviews section and verifies its text against expected value from Excel data.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     * @throws Exception 
     */
    public void verifyText(ExtentTest test) throws Exception {
        helper.highlightElement(OrchidsPageLocators.reviews, "Reviews section text", test);
        helper.verifyText(OrchidsPageLocators.reviews,
            ExcelReaderUtil.readData(ConfigReaderUtil.getProperty("excel.path"),
                                     ConfigReaderUtil.getProperty("excel.sheet"), 19, 0));

        ReporterUtil.attachScreenshot("VerifyReviewsText", test,
            "Verified Reviews text", Status.PASS);
        
        helper.assertAll();
    }
}