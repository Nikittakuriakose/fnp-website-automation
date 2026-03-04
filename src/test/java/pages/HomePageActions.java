package pages;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.HomePageLocators;
import utils.ConfigReaderUtil;
import utils.ExcelReaderUtil;
import utils.ReporterUtil;
import utils.WebDriverHelper;

public class HomePageActions {
	
	WebDriverHelper helper;
	
	public HomePageActions(WebDriver driver) {
		
		helper=new WebDriverHelper(driver);
	}
	
	 /**
     * Method Name: close_popUps
     * Author: Nikitta Kuriakose
     * Description: Closes the popup by clicking on the "No Thanks" button.
     * Return Type: void
     * Parameters:
     *   - ExtentTest test: ExtentTest instance for reporting
     */
	public void close_popUps(ExtentTest test){
	    helper.highlightElement(HomePageLocators.noThanks, "No Thanks popup button", test);
	    helper.clickOnElement(HomePageLocators.noThanks);

	    ReporterUtil.attachScreenshot("ClosedPopup", test, "Closed popup", Status.INFO);
	}

	/**
	 * Method Name: clickWhereToDeliver
	 * Author: Nikitta Kuriakose
	 * Description: Clicks on the "Where to Deliver" option.
	 * Return Type: void
	 * Parameters:
	 *   - ExtentTest test: ExtentTest instance for reporting
	 */
	public void clickWhereToDeliver(ExtentTest test){
	    helper.highlightElement(HomePageLocators.whereToDeliver, "Where to Deliver option", test);
	    helper.clickOnElement(HomePageLocators.whereToDeliver);

	    ReporterUtil.attachScreenshot("ClickWhereToDeliver", test, "Clicked on 'Where to Deliver'", Status.INFO);
	}

	/**
	 * Method Name: enterPincode
	 * Author: Nikitta Kuriakose
	 * Description: Enters the pincode value retrieved from Excel data.
	 * Return Type: void
	 * Parameters:
	 *   - ExtentTest test: ExtentTest instance for reporting
	 * Throws:
	 *   - Exception if Excel data cannot be read
	 */
	public void enterPincode(ExtentTest test) throws Exception{
	    helper.highlightElement(HomePageLocators.pincodeDiv, "Pincode input field", test);
	    helper.sendKeys(HomePageLocators.pincode,
	        ExcelReaderUtil.readData(ConfigReaderUtil.getProperty("excel.path"),
	                                 ConfigReaderUtil.getProperty("excel.sheet"), 0, 0));

	    ReporterUtil.attachScreenshot("EnterPincode", test, "Entered pincode", Status.INFO);
	}

	/**
	 * Method Name: clickLocation
	 * Author: Nikitta Kuriakose
	 * Description: Selects a location from the dropdown list.
	 * Return Type: void
	 * Parameters:
	 *   - ExtentTest test: ExtentTest instance for reporting
	 */
	public void clickLocation(ExtentTest test){
	    helper.highlightElement(HomePageLocators.dropDownDiv, "Location dropdown", test);
	    helper.hoverOverElement(HomePageLocators.location);
	    helper.clickOnElement(HomePageLocators.location);

	    ReporterUtil.attachScreenshot("ClickLocation", test, "Clicked on location", Status.INFO);
	}

	/**
	 * Method Name: clickContinueShopping
	 * Author: Nikitta Kuriakose
	 * Description: Clicks on the "Continue Shopping" button.
	 * Return Type: void
	 * Parameters:
	 *   - ExtentTest test: ExtentTest instance for reporting
	 */
	public void clickContinueShopping(ExtentTest test){
	    helper.highlightElement(HomePageLocators.continueShopping, "Continue Shopping button", test);
	    helper.hoverOverElement(HomePageLocators.continueShopping);
	    helper.jsClick(HomePageLocators.continueShopping);

	    ReporterUtil.attachScreenshot("ClickContinueShopping", test, "Clicked on 'Continue Shopping'", Status.INFO);
	}

	/**
	 * Method Name: hoverOverFlowers
	 * Author: Nikitta Kuriakose
	 * Description: Hovers over the "Flowers" menu.
	 * Return Type: void
	 * Parameters:
	 *   - ExtentTest test: ExtentTest instance for reporting
	 */
	public void hoverOverFlowers(ExtentTest test) {
	    helper.highlightElement(HomePageLocators.flowers, "Flowers menu", test);
	    helper.hoverOverElement(HomePageLocators.flowers);

	    ReporterUtil.attachScreenshot("FlowersMenuHover", test, "Hovered over Flowers menu", Status.INFO);
	}

	/**
	 * Method Name: clickExoticFlowers
	 * Author: Nikitta Kuriakose
	 * Description: Clicks on the "Exotic Flowers" option.
	 * Return Type: void
	 * Parameters:
	 *   - ExtentTest test: ExtentTest instance for reporting
	 */
	public void clickExoticFlowers(ExtentTest test) {
	    helper.highlightElement(HomePageLocators.exoticFlowers, "Exotic Flowers option", test);
	    helper.clickOnElement(HomePageLocators.exoticFlowers);

	    ReporterUtil.attachScreenshot("ClickExoticFlowers", test, "Clicked on Exotic Flowers", Status.INFO);
	}

	/**
	 * Method Name: clickCorporate
	 * Author: Nikitta Kuriakose
	 * Description: Clicks on the "Corporate" option.
	 * Return Type: void
	 * Parameters:
	 *   - ExtentTest test: ExtentTest instance for reporting
	 */
	public void clickCorporate(ExtentTest test) {
	    helper.highlightElement(HomePageLocators.corporate, "Corporate option", test);
	    helper.jsClick(HomePageLocators.corporate);

	    ReporterUtil.attachScreenshot("ClickCorporate", test, "Clicked on Corporate", Status.INFO);
	}

	/**
	 * Method Name: scrollToQuirkyCelebrations
	 * Author: Nikitta Kuriakose
	 * Description: Scrolls to the "Quirky Celebrations" section.
	 * Return Type: void
	 * Parameters:
	 *   - ExtentTest test: ExtentTest instance for reporting
	 */
	public void scrollToQuirkyCelebrations(ExtentTest test) {
	    helper.highlightElement(HomePageLocators.quirkyCelebrations, "Quirky Celebrations section", test);
	    helper.moveToElement(HomePageLocators.quirkyCelebrations);

	    ReporterUtil.attachScreenshot("ScrollToQuirkyCelebrations", test,
	        "Moved to Quirky Celebrations", Status.INFO);
	}

	/**
	 * Method Name: clickHatkeGifts
	 * Author: Nikitta Kuriakose
	 * Description: Clicks on the "Hatke Gifts" option.
	 * Return Type: void
	 * Parameters:
	 *   - ExtentTest test: ExtentTest instance for reporting
	 */
	public void clickHatkeGifts(ExtentTest test) {
	    helper.highlightElement(HomePageLocators.hatkeGifts, "Hatke Gifts option", test);
	    helper.clickOnElement(HomePageLocators.hatkeGifts);

	    ReporterUtil.attachScreenshot("ClickHatkeGifts", test,
	        "Clicked on Hatke Gifts", Status.INFO);
	}

	/**
	 * Method Name: scrollToPickFlowers
	 * Author: Nikitta Kuriakose
	 * Description: Scrolls to the "Pick Flowers" section.
	 * Return Type: void
	 * Parameters:
	 *   - ExtentTest test: ExtentTest instance for reporting
	 */
	public void scrollToPickFlowers(ExtentTest test) {
	    helper.highlightElement(HomePageLocators.pickFlowers, "Pick Flowers section", test);
	    helper.moveToElement(HomePageLocators.pickFlowers);

	    ReporterUtil.attachScreenshot("ScrollToPickFlowers", test,
	        "Moved to Pick Flowers", Status.INFO);
	}

	/**
	 * Method Name: clickOrchids
	 * Author: Nikitta Kuriakose
	 * Description: Clicks on the "Orchids" option.
	 * Return Type: void
	 * Parameters:
	 *   - ExtentTest test: ExtentTest instance for reporting
	 */
	public void clickOrchids(ExtentTest test) {
	    helper.highlightElement(HomePageLocators.orchids, "Orchids option", test);
	    helper.clickOnElement(HomePageLocators.orchids);

	    ReporterUtil.attachScreenshot("ClickOrchids", test,
	        "Clicked on Orchids", Status.INFO);
	}
	
	/**
	 * Method Name: scrollToHomeAndLivingGifts
	 * Author: Nikitta Kuriakose
	 * Description: Scrolls to the "Home and Living Gifts" section.
	 * Return Type: void
	 * Parameters:
	 *   - ExtentTest test: ExtentTest instance for reporting
	 */
	public void scrollToHomeAndLivingGifts(ExtentTest test) {
	    helper.highlightElement(HomePageLocators.homeAndLivingGifts, "Home and Living Gifts section", test);
	    helper.moveToElement(HomePageLocators.homeAndLivingGifts);

	    ReporterUtil.attachScreenshot("ScrollToHomeAndLivingGifts", test,
	        "Moved to Home and Living Gifts", Status.INFO);
	}

	/**
	 * Method Name: clickHomeDecor
	 * Author: Nikitta Kuriakose
	 * Description: Clicks on the "Home Decor" option.
	 * Return Type: void
	 * Parameters:
	 *   - ExtentTest test: ExtentTest instance for reporting
	 */
	public void clickHomeDecor(ExtentTest test) {
	    helper.highlightElement(HomePageLocators.homeDecor, "Home Decor option", test);
	    helper.clickOnElement(HomePageLocators.homeDecor);

	    ReporterUtil.attachScreenshot("ClickHomeDecor", test,
	        "Clicked on Home Decor", Status.INFO);
	}

	/**
	 * Method Name: clickBirthdayGift
	 * Author: Nikitta Kuriakose
	 * Description: Clicks on the "Birthday Gift" option.
	 * Return Type: void
	 * Parameters:
	 *   - ExtentTest test: ExtentTest instance for reporting
	 */
	public void clickBirthdayGift(ExtentTest test) {
	    helper.highlightElement(HomePageLocators.birthdayGift, "Birthday Gift option", test);
	    helper.clickOnElement(HomePageLocators.birthdayGift);

	    ReporterUtil.attachScreenshot("ClickBirthdayGift", test,
	        "Clicked on Birthday Gift", Status.INFO);
	}

	/**
	 * Method Name: scrollToSendGiftsAbroad
	 * Author: Nikitta Kuriakose
	 * Description: Scrolls to the "Send Gifts Abroad" section.
	 * Return Type: void
	 * Parameters:
	 *   - ExtentTest test: ExtentTest instance for reporting
	 */
	public void scrollToSendGiftsAbroad(ExtentTest test) {
	    helper.highlightElement(HomePageLocators.sendGiftsAbroad, "Send Gifts Abroad section", test);
	    helper.moveToElement(HomePageLocators.sendGiftsAbroad);

	    ReporterUtil.attachScreenshot("ScrollToSendGiftsAbroad", test,
	        "Moved to Send Gifts Abroad", Status.INFO);
	}

	/**
	 * Method Name: clickAustralia
	 * Author: Nikitta Kuriakose
	 * Description: Clicks on the "Australia" option under Send Gifts Abroad.
	 * Return Type: void
	 * Parameters:
	 *   - ExtentTest test: ExtentTest instance for reporting
	 */
	public void clickAustralia(ExtentTest test) {
	    helper.highlightElement(HomePageLocators.australia, "Australia option", test);
	    helper.clickOnElement(HomePageLocators.australia);

	    ReporterUtil.attachScreenshot("ClickAustralia", test,
	        "Clicked on Australia", Status.INFO);
	}

	/**
	 * Method Name: clickKitchenAndDining
	 * Author: Nikitta Kuriakose
	 * Description: Clicks on the "Kitchen and Dining" option.
	 * Return Type: void
	 * Parameters:
	 *   - ExtentTest test: ExtentTest instance for reporting
	 */
	public void clickKitchenAndDining(ExtentTest test) {
	    helper.highlightElement(HomePageLocators.kitchenAndDining, "Kitchen and Dining option", test);
	    helper.clickOnElement(HomePageLocators.kitchenAndDining);

	    ReporterUtil.attachScreenshot("ClickKitchenAndDining", test,
	        "Clicked on Kitchen and Dining", Status.INFO);
	}

	/**
	 * Method Name: hoverOverAnniversary
	 * Author: Nikitta Kuriakose
	 * Description: Hovers over the "Anniversary" menu.
	 * Return Type: void
	 * Parameters:
	 *   - ExtentTest test: ExtentTest instance for reporting
	 */
	public void hoverOverAnniversary(ExtentTest test) {
	    helper.highlightElement(HomePageLocators.anniversary, "Anniversary menu", test);
	    helper.hoverOverElement(HomePageLocators.anniversary);

	    ReporterUtil.attachScreenshot("AnniversaryMenuHover", test,
	        "Hovered over Anniversary menu", Status.INFO);
	}

	/**
	 * Method Name: clickChocolates
	 * Author: Nikitta Kuriakose
	 * Description: Clicks on the "Chocolates" option.
	 * Return Type: void
	 * Parameters:
	 *   - ExtentTest test: ExtentTest instance for reporting
	 */
	public void clickChocolates(ExtentTest test) {
	    helper.highlightElement(HomePageLocators.chocolates, "Chocolates option", test);
	    helper.clickOnElement(HomePageLocators.chocolates);

	    ReporterUtil.attachScreenshot("ClickChocolates", test,
	        "Clicked on Chocolates", Status.INFO);
	}

	/**
	 * Method Name: clickMixedFlowers
	 * Author: Nikitta Kuriakose
	 * Description: Clicks on the "Mixed Flowers" option.
	 * Return Type: void
	 * Parameters:
	 *   - ExtentTest test: ExtentTest instance for reporting
	 */
	public void clickMixedFlowers(ExtentTest test) {
	    helper.highlightElement(HomePageLocators.mixedFlowers, "Mixed Flowers option", test);
	    helper.clickOnElement(HomePageLocators.mixedFlowers);

	    ReporterUtil.attachScreenshot("ClickMixedFlowers", test,
	        "Clicked on Mixed Flowers", Status.INFO);
	}

	/**
	 * Method Name: clickRed
	 * Author: Nikitta Kuriakose
	 * Description: Clicks on the "Red" option.
	 * Return Type: void
	 * Parameters:
	 *   - ExtentTest test: ExtentTest instance for reporting
	 */
	public void clickRed(ExtentTest test) {
	    helper.highlightElement(HomePageLocators.red, "Red option", test);
	    helper.clickOnElement(HomePageLocators.red);

	    ReporterUtil.attachScreenshot("ClickRed", test,
	        "Clicked on Red", Status.INFO);
	}

	/**
	 * Method Name: clickCarnations
	 * Author: Nikitta Kuriakose
	 * Description: Clicks on the "Carnations" option.
	 * Return Type: void
	 * Parameters:
	 *   - ExtentTest test: ExtentTest instance for reporting
	 */
	public void clickCarnations(ExtentTest test) {
	    helper.highlightElement(HomePageLocators.carnations, "Carnations option", test);
	    helper.clickOnElement(HomePageLocators.carnations);

	    ReporterUtil.attachScreenshot("ClickCarnations", test,
	        "Clicked on Carnations", Status.INFO);
	}

	/**
	 * Method Name: sendLilies
	 * Author: Nikitta Kuriakose
	 * Description: Enters "Lilies" into the search bar using Excel data.
	 * Return Type: void
	 * Parameters:
	 *   - ExtentTest test: ExtentTest instance for reporting
	 * Throws:
	 *   - Exception if Excel data cannot be read
	 */
	public void sendLilies(ExtentTest test) throws Exception {
	    helper.highlightElement(HomePageLocators.searchBar, "Search bar", test);
	    helper.sendKeys(
	        HomePageLocators.searchBar,
	        ExcelReaderUtil.readData(ConfigReaderUtil.getProperty("excel.path"),
	                                 ConfigReaderUtil.getProperty("excel.sheet"), 5, 0)
	    );

	    ReporterUtil.attachScreenshot("SendLilies", test,
	        "Entered 'Lilies' in search bar", Status.INFO);
	}

	/**
	 * Method Name: enterActionOnSearch
	 * Author: Nikitta Kuriakose
	 * Description: Presses Enter on the search bar.
	 * Return Type: void
	 * Parameters:
	 *   - ExtentTest test: ExtentTest instance for reporting
	 */
	public void enterActionOnSearch(ExtentTest test) {
	    helper.enterAction(HomePageLocators.searchBar);

	    ReporterUtil.attachScreenshot("EnterActionOnSearch", test,
	        "Pressed Enter on search bar", Status.INFO);
	}

	/**
	 * Method Name: clickRoses
	 * Author: Nikitta Kuriakose
	 * Description: Clicks on the "Roses" option.
	 * Return Type: void
	 * Parameters:
	 *   - ExtentTest test: ExtentTest instance for reporting
	 */
	public void clickRoses(ExtentTest test) {
	    helper.highlightElement(HomePageLocators.roses, "Roses option", test);
	    helper.clickOnElement(HomePageLocators.roses);

	    ReporterUtil.attachScreenshot("ClickRoses", test,
	        "Clicked on Roses", Status.INFO);
	}
	
	/**
	 * Method Name: clickFlowerBestSellers
	 * Author: Nikitta Kuriakose
	 * Description: Clicks on the "Flower Best Sellers" option.
	 * Return Type: void
	 * Parameters:
	 *   - ExtentTest test: ExtentTest instance for reporting
	 */
	public void clickFlowerBestSellers(ExtentTest test) {
	    helper.highlightElement(HomePageLocators.flowerBestSeller, "Flower Best Sellers option", test);
	    helper.clickOnElement(HomePageLocators.flowerBestSeller);

	    ReporterUtil.attachScreenshot("ClickFlowerBestSellers", test,
	        "Clicked on Flower Best Sellers", Status.INFO);
	}

	/**
	 * Method Name: clickSunFlowers
	 * Author: Nikitta Kuriakose
	 * Description: Clicks on the "Sun Flowers" option.
	 * Return Type: void
	 * Parameters:
	 *   - ExtentTest test: ExtentTest instance for reporting
	 */
	public void clickSunFlowers(ExtentTest test) {
	    helper.highlightElement(HomePageLocators.sunFlowers, "Sun Flowers option", test);
	    helper.clickOnElement(HomePageLocators.sunFlowers);

	    ReporterUtil.attachScreenshot("ClickSunFlowers", test,
	        "Clicked on Sun Flowers", Status.INFO);
	}

	/**
	 * Method Name: clickSearchBar
	 * Author: Nikitta Kuriakose
	 * Description: Clicks on the search bar.
	 * Return Type: void
	 * Parameters:
	 *   - ExtentTest test: ExtentTest instance for reporting
	 */
	public void clickSearchBar(ExtentTest test) {
	    helper.highlightElement(HomePageLocators.searchBar, "Search bar", test);
	    helper.clickOnElement(HomePageLocators.searchBar);

	    ReporterUtil.attachScreenshot("ClickSearchBar", test,
	        "Clicked on Search Bar", Status.INFO);
	}

	/**
	 * Method Name: clickHer
	 * Author: Nikitta Kuriakose
	 * Description: Clicks on the "Her" option.
	 * Return Type: void
	 * Parameters:
	 *   - ExtentTest test: ExtentTest instance for reporting
	 */
	public void clickHer(ExtentTest test) {
	    helper.highlightElement(HomePageLocators.her, "'Her' option", test);
	    helper.clickOnElement(HomePageLocators.her);

	    ReporterUtil.attachScreenshot("ClickHer", test,
	        "Clicked on 'Her' option", Status.INFO);
	}

	/**
	 * Method Name: clickBride
	 * Author: Nikitta Kuriakose
	 * Description: Highlights and clicks on the "Bride" option.
	 * Return Type: void
	 * Parameters:
	 *   - ExtentTest test: ExtentTest instance for reporting
	 */
	public void clickBride(ExtentTest test) {
	    helper.highlightElement(HomePageLocators.bride, "Bride option", test);
	    helper.clickOnElement(HomePageLocators.bride);

	    ReporterUtil.attachScreenshot("ClickBride", test,
	        "Clicked on Bride option", Status.INFO);
	}

	/**
	 * Method Name: clickGerberas
	 * Author: Nikitta Kuriakose
	 * Description: Highlights and clicks on the "Gerberas" option.
	 * Return Type: void
	 * Parameters:
	 *   - ExtentTest test: ExtentTest instance for reporting
	 */
	public void clickGerberas(ExtentTest test) {
	    helper.highlightElement(HomePageLocators.gerberas, "Gerberas option", test);
	    helper.clickOnElement(HomePageLocators.gerberas);

	    ReporterUtil.attachScreenshot("ClickGerberas", test,
	        "Clicked on Gerberas option", Status.INFO);
	}

	/**
	 * Method Name: clickSingapore
	 * Author: Nikitta Kuriakose
	 * Description: Highlights and clicks on the "Singapore" option.
	 * Return Type: void
	 * Parameters:
	 *   - ExtentTest test: ExtentTest instance for reporting
	 */
	public void clickSingapore(ExtentTest test) {
	    helper.highlightElement(HomePageLocators.singapore, "Singapore option", test);
	    helper.clickOnElement(HomePageLocators.singapore);

	    ReporterUtil.attachScreenshot("ClickSingapore", test,
	        "Clicked on Singapore option", Status.INFO);
	}
}