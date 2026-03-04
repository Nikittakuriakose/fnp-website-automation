package pages;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.SingaporePageLocators;
import utils.ConfigReaderUtil;
import utils.ExcelReaderUtil;
import utils.ReporterUtil;
import utils.WebDriverHelper;

/**
 * Class Name: SingaporePageActions
 * Author: Nikitta Kuriakose
 * Description: Page Action class for handling user interactions on the Singapore page.
 *              Uses WebDriverHelper for Selenium actions, ExcelReaderUtil for test data,
 *              and ReporterUtil for reporting.
 */
public class SingaporePageActions {

    WebDriverHelper helper;

    /**
     * Constructor Name: SingaporePageActions
     * Author: Nikitta Kuriakose
     * Description: Initializes the SingaporePageActions class with a WebDriverHelper instance.
     * Parameters:
     *   - WebDriver driver: Selenium WebDriver instance
     */
    public SingaporePageActions(WebDriver driver) {
        this.helper = new WebDriverHelper(driver);
    }

    /**
     * Method Name: hoverOverCombos
     * Author: Nikitta Kuriakose
     * Description: Highlights and hovers over the "Combos" section.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void hoverOverCombos(ExtentTest test) {
        helper.highlightElement(SingaporePageLocators.combos, "Combos section", test);
        helper.hoverOverElement(SingaporePageLocators.combos);

        ReporterUtil.attachScreenshot("HoverOverCombos", test,
            "Hovered over Combos section", Status.INFO);
    }

    /**
     * Method Name: clickAllGifts
     * Author: Nikitta Kuriakose
     * Description: Highlights and clicks on the "All Gifts" link.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void clickAllGifts(ExtentTest test) {
        helper.highlightElement(SingaporePageLocators.allGifts, "All Gifts link", test);
        helper.clickOnElement(SingaporePageLocators.allGifts);

        ReporterUtil.attachScreenshot("ClickAllGifts", test,
            "Clicked on All Gifts link", Status.INFO);
    }

    /**
     * Method Name: verifyGifts
     * Author: Nikitta Kuriakose
     * Description: Highlights the heading element and verifies its text against expected value from Excel data.
     *              Attaches a screenshot and performs assertion.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void verifyGifts(ExtentTest test) throws Exception {
        helper.highlightElement(SingaporePageLocators.heading, "Gifts heading text", test);
        helper.verifyText(
            SingaporePageLocators.heading,
            ExcelReaderUtil.readData(ConfigReaderUtil.getProperty("excel.path"),
                                     ConfigReaderUtil.getProperty("excel.sheet"), 14, 0)
        );
        ReporterUtil.attachScreenshot("VerifyGifts", test,
            "Verified gifts heading text matches expected value", Status.PASS);
        helper.assertAll();
    }
}