package pages;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.AustraliaPageLocators;
import utils.ConfigReaderUtil;
import utils.ExcelReaderUtil;
import utils.ReporterUtil;
import utils.WebDriverHelper;

/**
 * Class Name: AustraliaPageActions
 * Author: Nikitta Kuriakose
 * Description: Page Action class for handling user interactions on the Australia page.
 *              Uses WebDriverHelper for Selenium actions and ReporterUtil for reporting.
 */
public class AustraliaPageActions {

    WebDriverHelper helper;

    /**
     * Constructor Name: AustraliaPageActions
     * Author: Nikitta Kuriakose
     * Description: Initializes the AustraliaPageActions class with a WebDriverHelper instance.
     * Parameters:
     *   - WebDriver driver: Selenium WebDriver instance
     */
    public AustraliaPageActions(WebDriver driver) {
        this.helper = new WebDriverHelper(driver);
    }

    public void clickWhereToDeliver(ExtentTest test){
        helper.highlightElement(AustraliaPageLocators.whereToDeliver, "Where to Deliver link", test);
        helper.clickOnElement(AustraliaPageLocators.whereToDeliver);

        ReporterUtil.attachScreenshot("ClickWhereToDeliver", test,
            "Clicked on 'Where to Deliver' link", Status.INFO);
    }

    public void enterCity(ExtentTest test) throws Exception{
        helper.highlightElement(AustraliaPageLocators.city, "City input field", test);
        helper.clickOnElement(AustraliaPageLocators.city);

        helper.sendKeys(AustraliaPageLocators.city,
            ExcelReaderUtil.readData(ConfigReaderUtil.getProperty("excel.path"),
                                     ConfigReaderUtil.getProperty("excel.sheet"), 2, 0));
        helper.enterAction(AustraliaPageLocators.city);

        ReporterUtil.attachScreenshot("EnterCity", test,
            "Entered city in input field", Status.INFO);
    }

    public void clickLocation(ExtentTest test){
        helper.highlightElement(AustraliaPageLocators.location, "Location option", test);
        helper.hoverOverElement(AustraliaPageLocators.location);
        helper.clickOnElement(AustraliaPageLocators.location);

        ReporterUtil.attachScreenshot("ClickLocation", test,
            "Clicked on location", Status.INFO);
    }

    public void clickContinueShopping(ExtentTest test){
        helper.highlightElement(AustraliaPageLocators.continueShopping, "Continue Shopping button", test);
        helper.hoverOverElement(AustraliaPageLocators.continueShopping);
        helper.jsClick(AustraliaPageLocators.continueShopping);

        ReporterUtil.attachScreenshot("ClickContinueShopping", test,
            "Clicked on 'Continue Shopping' button", Status.INFO);
    }

    public void verifyWelcomeText(ExtentTest test) throws Exception {
        helper.highlightElement(AustraliaPageLocators.welcomeText, "Welcome text", test);
        helper.verifyText(
            AustraliaPageLocators.welcomeText,
            ExcelReaderUtil.readData(ConfigReaderUtil.getProperty("excel.path"),
                                     ConfigReaderUtil.getProperty("excel.sheet"), 21, 0)
        );
    }

    public void scrollToOccasion(ExtentTest test) {
        helper.highlightElement(AustraliaPageLocators.occasions, "Occasions section", test);
        helper.hoverOverElement(AustraliaPageLocators.occasions);

        ReporterUtil.attachScreenshot("ScrollToOccasion", test,
            "Scrolled to 'Occasions' section", Status.INFO);
    }

    public void clickOccasion(ExtentTest test) {
        helper.highlightElement(AustraliaPageLocators.occasions, "Occasions link", test);
        helper.clickOnElement(AustraliaPageLocators.occasions);

        ReporterUtil.attachScreenshot("ClickOccasion", test,
            "Clicked on 'Occasions' link", Status.INFO);
    }

    public void clickWedding(ExtentTest test) {
        helper.highlightElement(AustraliaPageLocators.wedding, "Wedding link", test);
        helper.clickOnElement(AustraliaPageLocators.wedding);

        ReporterUtil.attachScreenshot("ClickWedding", test,
            "Clicked on 'Wedding' link", Status.INFO);
    }

    public void clickFindGifts(ExtentTest test) {
        helper.highlightElement(AustraliaPageLocators.findButton, "Find Gifts button", test);
        helper.clickOnElement(AustraliaPageLocators.findButton);

        ReporterUtil.attachScreenshot("ClickFindGifts", test,
            "Clicked on 'Find Gifts' button", Status.INFO);
    }

    public void verifyHeading(ExtentTest test) throws Exception {
        helper.highlightElement(AustraliaPageLocators.weddingGiftHeading, "Wedding Gifts heading", test);
        helper.verifyText(AustraliaPageLocators.weddingGiftHeading,
            ExcelReaderUtil.readData(ConfigReaderUtil.getProperty("excel.path"),
                                     ConfigReaderUtil.getProperty("excel.sheet"), 3, 0));

        ReporterUtil.attachScreenshot("VerifyHeading", test,
            "Verified heading text: 'Wedding Gifts to Australia'", Status.PASS);

        helper.assertAll();
    }
}