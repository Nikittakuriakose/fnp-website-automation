package pages;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import utils.ConfigReaderUtil;
import utils.ExcelReaderUtil;
import utils.ReporterUtil;
import uistore.SunFlowerPageLocators;
import utils.WebDriverHelper;

/**
 * Class Name: SunFlowersPageActions
 * Author: Nikitta Kuriakose
 * Description: Page Action class for handling user interactions on the Sunflowers page.
 *              Uses WebDriverHelper for Selenium actions, ExcelReaderUtil for test data,
 *              and ReporterUtil for reporting.
 */
public class SunFlowersPageActions {

    WebDriverHelper helper;

    /**
     * Constructor Name: SunFlowersPageActions
     * Author: Nikitta Kuriakose
     * Description: Initializes the SunFlowersPageActions class with a WebDriverHelper instance.
     * Parameters:
     *   - WebDriver driver: Selenium WebDriver instance
     */
    public SunFlowersPageActions(WebDriver driver) {
        this.helper = new WebDriverHelper(driver);
    }

    /**
     * Method Name: clickFirstProduct
     * Author: Nikitta Kuriakose
     * Description: Highlights and clicks on the first product, then switches to the new window.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void clickFirstProduct(ExtentTest test) {
        helper.highlightElement(SunFlowerPageLocators.firstProduct, "First sunflower product", test);
        helper.clickOnElement(SunFlowerPageLocators.firstProduct);
        helper.switchWindow();

        ReporterUtil.attachScreenshot("ClickFirstProduct", test,
            "Clicked on first product and switched window", Status.INFO);
    }

    /**
     * Method Name: scrollToSimilarProducts
     * Author: Nikitta Kuriakose
     * Description: Scrolls down the page and highlights the "Similar Products" section.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void scrollToSimilarProducts(ExtentTest test) {
        helper.jsScrollByPixel(0, 1500);
        helper.hoverOverElement(SunFlowerPageLocators.similarProducts);
        helper.highlightElement(SunFlowerPageLocators.similarProducts, "Similar Products section", test);

        ReporterUtil.attachScreenshot("ScrollToSimilarProducts", test,
            "Scrolled to Similar Products section", Status.INFO);
    }

    /**
     * Method Name: verifyText
     * Author: Nikitta Kuriakose
     * Description: Verifies that the text in the "Similar Products" section matches the expected value from Excel data.
     *              Attaches a screenshot and performs assertion.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void verifyText(ExtentTest test) throws Exception {
        String expectedText = ExcelReaderUtil.readData(
                ConfigReaderUtil.getProperty("excel.path"),
                ConfigReaderUtil.getProperty("excel.sheet"),
                7,
                0
        );

        helper.highlightElement(SunFlowerPageLocators.similarProducts, "Similar Products section text", test);
        helper.verifyText(SunFlowerPageLocators.similarProducts, expectedText);

        ReporterUtil.attachScreenshot("VerifyText", test,
            "Verified text for Similar Products: " + expectedText, Status.PASS);

        helper.assertAll();
    }
}