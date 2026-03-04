package pages;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.CorporatePageLocators;
import utils.WebDriverHelper;
import utils.ConfigReaderUtil;
import utils.ExcelReaderUtil;
import utils.ReporterUtil;
import utils.ScreenshotUtil;

public class CorporatePageActions {

    WebDriverHelper helper;

    /**
     * Constructor Name: CorporatePageActions
     * Author: Nikitta Kuriakose
     * Description: Initializes the CorporatePageActions class with a WebDriverHelper instance.
     * Parameters:
     *   - WebDriver driver: Selenium WebDriver instance
     */
    public CorporatePageActions(WebDriver driver) {
        this.helper = new WebDriverHelper(driver);
    }

    /**
     * Method Name: scrollToEnquireNow
     * Author: Nikitta Kuriakose
     * Description: Highlights and hovers over the "Enquire Now" section, then attaches a screenshot.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void scrollToEnquireNow(ExtentTest test) {
        helper.highlightElement(CorporatePageLocators.enquire, "Enquire Now section", test);
        helper.hoverOverElement(CorporatePageLocators.enquire);

        ReporterUtil.attachScreenshot("ScrollToEnquireNow", test,
            "Scrolled to Enquire Now section", Status.INFO);
    }

    /**
     * Method Name: clickEnquire
     * Author: Nikitta Kuriakose
     * Description: Highlights and clicks the "Enquire Now" button, then attaches a screenshot.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void clickEnquire(ExtentTest test) {
        helper.highlightElement(CorporatePageLocators.enquire, "Enquire Now button", test);
        helper.clickOnElement(CorporatePageLocators.enquire);

        ReporterUtil.attachScreenshot("ClickEnquireNow", test,
            "Clicked on Enquire Now", Status.INFO);
    }

    /**
     * Method Name: enterName
     * Author: Nikitta Kuriakose
     * Description: Reads name from Excel, highlights the input field, enters the name,
     *              and attaches a screenshot.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     * Throws: Exception if Excel data cannot be read
     */
    public void enterName(ExtentTest test) throws Exception {
        String name = ExcelReaderUtil.readData(
            ConfigReaderUtil.getProperty("excel.path"),  
            ConfigReaderUtil.getProperty("excel.sheet"), 1, 0);

        helper.highlightElement(CorporatePageLocators.name, "Name input field", test);
        helper.sendKeys(CorporatePageLocators.name, name);

        ReporterUtil.attachScreenshot("EnterName", test,
            "Entered Name: " + name, Status.INFO);
    }

    /**
     * Method Name: enterInvalidPhoneNumber
     * Author: Nikitta Kuriakose
     * Description: Reads invalid phone number from Excel, enters it into the phone number field,
     *              and attaches a screenshot.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     * Throws: Exception if Excel data cannot be read
     */
    public void enterInvalidPhoneNumber(ExtentTest test) throws Exception {
        String phoneNumber = ExcelReaderUtil.readData(
            ConfigReaderUtil.getProperty("excel.path"),  
            ConfigReaderUtil.getProperty("excel.sheet"), 1, 1);

        helper.highlightElement(CorporatePageLocators.phoneNumber, "Phone number input field", test);
        helper.sendKeys(CorporatePageLocators.phoneNumber, phoneNumber);

        ReporterUtil.attachScreenshot("EnterPhoneNumber", test,
            "Entered Invalid Phone Number", Status.INFO);
    }

    /**
     * Method Name: enterEmail
     * Author: Nikitta Kuriakose
     * Description: Reads email from Excel, enters it into the email field,
     *              and attaches a screenshot.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     * Throws: Exception if Excel data cannot be read
     */
    public void enterEmail(ExtentTest test) throws Exception {
        String email = ExcelReaderUtil.readData(
            ConfigReaderUtil.getProperty("excel.path"),  
            ConfigReaderUtil.getProperty("excel.sheet"), 1, 2);

        helper.highlightElement(CorporatePageLocators.email, "Email input field", test);
        helper.secureSendKeys(CorporatePageLocators.email, email);

        ReporterUtil.attachScreenshot("EnterEmail", test,
            "Entered Email", Status.INFO);
    }

    /**
     * Method Name: enterQuantity
     * Author: Nikitta Kuriakose
     * Description: Reads quantity from Excel, enters it into the quantity field,
     *              and attaches a screenshot.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     * Throws: Exception if Excel data cannot be read
     */
    public void enterQuantity(ExtentTest test) throws Exception {
        String quantity = ExcelReaderUtil.readData(
            ConfigReaderUtil.getProperty("excel.path"),  
            ConfigReaderUtil.getProperty("excel.sheet"), 1, 4);

        helper.highlightElement(CorporatePageLocators.quantity, "Quantity input field", test);
        helper.sendKeys(CorporatePageLocators.quantity, quantity);

        ReporterUtil.attachScreenshot("EnterQuantity", test,
            "Entered Quantity", Status.INFO);
    }

    /**
     * Method Name: enterCompany
     * Author: Nikitta Kuriakose
     * Description: Reads company name from Excel, enters it into the company field,
     *              and attaches a screenshot.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     * Throws: Exception if Excel data cannot be read
     */
    public void enterCompany(ExtentTest test) throws Exception {
        String company = ExcelReaderUtil.readData(
            ConfigReaderUtil.getProperty("excel.path"),  
            ConfigReaderUtil.getProperty("excel.sheet"), 1, 5);

        helper.highlightElement(CorporatePageLocators.company, "Company input field", test);
        helper.sendKeys(CorporatePageLocators.company, company);

        ReporterUtil.attachScreenshot("EnterCompany", test,
            "Entered Company Name", Status.INFO);
    }
    
    /**
     * Method Name: clickSubmit
     * Author: Nikitta Kuriakose
     * Description: Highlights and clicks the Submit button, then attaches a screenshot.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void clickSubmit(ExtentTest test) {
        helper.highlightElement(CorporatePageLocators.submit, "Submit button", test);
        helper.clickOnElement(CorporatePageLocators.submit);

        ReporterUtil.attachScreenshot("ClickSubmit", test,
            "Clicked Submit button", Status.INFO);
    }

    /**
     * Method Name: verifyHeading
     * Author: Nikitta Kuriakose
     * Description: Highlights and retrieves the heading text, attaches a screenshot,
     *              and captures failure screenshot for invalid entry.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void verifyHeading(ExtentTest test) {
        helper.highlightElement(CorporatePageLocators.heading, "Heading text", test);
        String message = helper.getText(CorporatePageLocators.heading);

        ReporterUtil.attachScreenshot("GetHeading", test,
            "Captured heading: " + message, Status.FAIL);
        ScreenshotUtil.takeScreenshot("Failed test case for invalid entry");
    }

    /**
     * Method Name: hoverOverAboutUs
     * Author: Nikitta Kuriakose
     * Description: Highlights and hovers over the "About Us" section, then attaches a screenshot.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void hoverOverAboutUs(ExtentTest test) {
        helper.highlightElement(CorporatePageLocators.aboutUs, "About Us section", test);
        helper.hoverOverElement(CorporatePageLocators.aboutUs);

        ReporterUtil.attachScreenshot("HoverAboutUs", test,
            "Hovered over About Us", Status.INFO);
    }

    /**
     * Method Name: clickVisionAndMission
     * Author: Nikitta Kuriakose
     * Description: Highlights and clicks the "Vision and Mission" section, then attaches a screenshot.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
    public void clickVisionAndMission(ExtentTest test) {
        helper.highlightElement(CorporatePageLocators.visionAndMission, "Vision and Mission section", test);
        helper.clickOnElement(CorporatePageLocators.visionAndMission);

        ReporterUtil.attachScreenshot("ClickVisionAndMission", test,
            "Clicked on Vision and Mission", Status.INFO);
    }

    /**
     * Method Name: verifyNameCannotBeEmptyMessage
     * Author: Nikitta Kuriakose
     * Description: Verifies that the "Name cannot be empty" warning message matches the expected text
     *              retrieved from Excel. Highlights the warning element, performs assertion, and attaches
     *              a screenshot for reporting.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     * Throws:
     *   - Exception if Excel data cannot be read
     */
    public void verifyNameCannotBeEmptyMessage(ExtentTest test) throws Exception {
        String expectedMessage = ExcelReaderUtil.readData(
                ConfigReaderUtil.getProperty("excel.path"),  
                ConfigReaderUtil.getProperty("excel.sheet"), 12, 0);

        helper.highlightElement(CorporatePageLocators.warning, "Warning message", test);
        helper.verifyText(CorporatePageLocators.warning, expectedMessage);
        helper.assertAll();

        ReporterUtil.attachScreenshot("VerifyNameCannotBeEmptyMessage", test,
            "Verified warning message is " + expectedMessage, Status.PASS);

        helper.assertAll();
    }

    /**
     * Method Name: enterPhoneNumber
     * Author: Nikitta Kuriakose
     * Description: Reads a valid phone number from Excel, highlights the phone number field,
     *              enters the value, and attaches a screenshot for reporting.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     * Throws:
     *   - Exception if Excel data cannot be read
     */
    public void enterPhoneNumber(ExtentTest test) throws Exception {
        String phoneNumber = ExcelReaderUtil.readData(
                ConfigReaderUtil.getProperty("excel.path"),  
                ConfigReaderUtil.getProperty("excel.sheet"), 13, 0);

        helper.highlightElement(CorporatePageLocators.phoneNumber, "Phone number input field", test);
        helper.secureSendKeys(CorporatePageLocators.phoneNumber, phoneNumber);

        ReporterUtil.attachScreenshot("EnterPhoneNumber", test,
            "Entered Phone Number: " + phoneNumber, Status.INFO);
    }
    
    /**
     * Method Name: enterInvalidEmail
     * Author: Nikitta Kuriakose
     * Description: Reads an invalid email address from Excel, highlights the email field,
     *              enters the value, and attaches a screenshot for reporting.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     * Throws:
     *   - Exception if Excel data cannot be read
     */
    public void enterInvalidEmail(ExtentTest test) throws Exception {
        String invalidEmail = ExcelReaderUtil.readData(
                ConfigReaderUtil.getProperty("excel.path"),  
                ConfigReaderUtil.getProperty("excel.sheet"), 13, 1);

        helper.highlightElement(CorporatePageLocators.email, "Email input field", test);
        helper.sendKeys(CorporatePageLocators.email, invalidEmail);

        ReporterUtil.attachScreenshot("EnterInvalidEmail", test,
            "Entered Invalid Email: " + invalidEmail, Status.INFO);
    }
}