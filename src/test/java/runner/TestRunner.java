package runner;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import pages.AustraliaPageActions;
import pages.BirthdayGiftPageActions;
import pages.BridePageActions;
import pages.CarnationPageActions;
import pages.CartPageActions;
import pages.ChocolatePageActions;
import pages.CorporatePageActions;
import pages.ExoticFlowerPageActions;
import pages.FirstExoticFlowerPageActions;
import pages.FlowerBestSellersPageActions;
import pages.GerberasPageActions;
import pages.HatkeGiftsPageActions;
import pages.HerPageActions;
import pages.HomeDecorPageActions;
import pages.HomePageActions;
import pages.KitchenAndDiningPageActions;
import pages.LilyPageActions;
import pages.MixedFlowerPageActions;
import pages.OrchidsPageActions;
import pages.RedPageActions;
import pages.RosesPageActions;
import pages.SingaporePageActions;
import pages.SunFlowersPageActions;
import pages.VisionAndMissionPageActions;
import utils.Base;
import utils.EmailSender;
import utils.FailureTrendAnalyzer;
import utils.ProgressBarUtil;
import utils.ReporterUtil;
import utils.WebDriverHelper;
import org.testng.annotations.Listeners;

/**
 * Class Name: TestRunner
 * Author: Nikitta Kuriakose
 * Description: Test runner class extending Base. Handles initialization of reports,
 *              browser setup, and execution of multiple test cases for different
 *              functionalities such as cart, enquiry, sorting, reviews, best sellers,
 *              delivery, and sending gifts abroad.
 */

@Listeners({utils.PrioritizerUtil.class,utils.ResultCollectorListener.class})
public class TestRunner extends Base{

	ExtentReports reports;
	ExtentTest test;
	
	HomePageActions homePage;
	WebDriverHelper helper;
	

    /**
     * Method Name: initReport
     * Author: Nikitta Kuriakose
     * Description: Initializes the ExtentReports instance for reporting.
     * Return Type: void
     */
    @BeforeTest
    public void initReport() {
        reports = ReporterUtil.generateReports("fnp_Reports");
        
        ProgressBarUtil.initUI("Test Execution Progress");
        ProgressBarUtil.setTotalTests(30);

    }

    /**
     * Method Name: setup
     * Author: Nikitta Kuriakose
     * Description: Opens the browser, initializes helper and HomePageActions,
     *              and performs location setup before each test.
     * Return Type: void
     */
    @BeforeMethod
    public void setup() throws Exception {
        openBrowser();

        test = reports.createTest("Location setup");

        helper = new WebDriverHelper(driver);
//        helper.iframe();

        homePage = new HomePageActions(driver);

        // homePage.close_popUps(test);

        homePage.clickWhereToDeliver(test);
        homePage.enterPincode(test);
        homePage.clickLocation(test);
        homePage.clickContinueShopping(test);
    }

    /**
     * Method Name: addToCartFlowers
     * Author: Nikitta Kuriakose
     * Description: Tests the add-to-cart functionality for exotic flowers.
     * Return Type: void
     */
    @Test(enabled = false, groups= {"critical","flowers","addToCart"})
    public void addToCartFlowers() {
        test = reports.createTest("Add to cart functionality");

        ExoticFlowerPageActions exoticFlowers = new ExoticFlowerPageActions(driver);
        FirstExoticFlowerPageActions firstExoticFlower = new FirstExoticFlowerPageActions(driver);

        homePage.hoverOverFlowers(test);
        homePage.clickExoticFlowers(test);

        exoticFlowers.clickOnFirstFlower(test);

        firstExoticFlower.selectTomorrow(test);
        firstExoticFlower.selectDeliveryType(test);
        firstExoticFlower.selectTimeSlot(test);
        firstExoticFlower.clickAddToCart(test);
        firstExoticFlower.clickContinue(test);
        firstExoticFlower.verifyCart(test);
    }

    /**
     * Method Name: enquiry
     * Author: Nikitta Kuriakose
     * Description: Tests the hamper enquiry form functionality.
     * Return Type: void
     */
    @Test(enabled = false,  groups = {"critical", "Corporate", "enquiry"})
    public void enquiry() throws Exception {
        test = reports.createTest("Hamper Enquiry");

        CorporatePageActions corporatePage = new CorporatePageActions(driver);

        homePage.clickCorporate(test);

        corporatePage.scrollToEnquireNow(test);
        corporatePage.clickEnquire(test);

        corporatePage.enterName(test);
        corporatePage.enterInvalidPhoneNumber(test);
        corporatePage.enterEmail(test);
        corporatePage.enterQuantity(test);
        corporatePage.enterCompany(test);
        corporatePage.clickSubmit(test);
        corporatePage.verifyHeading(test);
    }

    /**
     * Method Name: sorting
     * Author: Nikitta Kuriakose
     * Description: Tests sorting functionality based on price in Hatke Gifts.
     * Return Type: void
     */
    @Test(enabled = false, groups = {"regression", "HatkeGifts", "sorting"})
    public void sorting() {
        test = reports.createTest("Sorting based on price");

        homePage.scrollToQuirkyCelebrations(test);
        homePage.clickHatkeGifts(test);

        HatkeGiftsPageActions hatkePage = new HatkeGiftsPageActions(driver);

        hatkePage.clickSort(test);
        hatkePage.selectPriceRange(test);
        hatkePage.verifyPriceRange(test);
    }

    /**
     * Method Name: reviews
     * Author: Nikitta Kuriakose
     * Description: Tests fetching and verifying reviews for orchids.
     * Return Type: void
     */
    @Test(enabled = false, groups = {"regression", "PickFlowers", "reviews"})
    public void reviews() throws Exception {
        test = reports.createTest("Getting reviews");

        homePage.scrollToPickFlowers(test);
        homePage.clickOrchids(test);

        OrchidsPageActions orchidsPage = new OrchidsPageActions(driver);

        orchidsPage.clickFirstOrchid(test);
        orchidsPage.scrollToReviews(test);
        orchidsPage.verifyText(test);
    }

    /**
     * Method Name: bestSellers
     * Author: Nikitta Kuriakose
     * Description: Tests fetching and verifying best seller products in Home Decor.
     * Return Type: void
     */
    @Test(enabled = false, groups = {"regression", "HomeDecor", "bestSellers"})
    public void bestSellers() throws Exception {
        test = reports.createTest("Getting best sellers");

        homePage.scrollToHomeAndLivingGifts(test);
        homePage.clickHomeDecor(test);

        HomeDecorPageActions decorPage = new HomeDecorPageActions(driver);

        decorPage.clickBestSellerProduct(test);
        decorPage.verifyBestSeller(test);
    }

    /**
     * Method Name: deliveryWithin1Hour
     * Author: Nikitta Kuriakose
     * Description: Tests verifying products that have delivery within 30-60 minutes.
     * Return Type: void
     */
    @Test(enabled = false, groups = {"smoke", "BirthdayGift", "deliveryWithin1Hour"})
    public void deliveryWithin1Hour() throws Exception {
        test = reports.createTest("Product which have delivery within 30-60 mins");

        homePage.scrollToQuirkyCelebrations(test);
        homePage.clickBirthdayGift(test);

        BirthdayGiftPageActions birthdayPage = new BirthdayGiftPageActions(driver);

        birthdayPage.clickFirstProduct(test);
        birthdayPage.verifyDeliveryTime(test);
    }

    /**
     * Method Name: sendGiftToAustralia
     * Author: Nikitta Kuriakose
     * Description: Tests sending gifts to Australia and verifying welcome text.
     * Return Type: void
     */
    @Test(enabled = false, groups = {"smoke", "Australia", "sendGiftToAustralia"})
    public void sendGiftToAustralia() throws Exception {
        test = reports.createTest("Sending gift to Australia");

        homePage.scrollToSendGiftsAbroad(test);
        homePage.clickAustralia(test);

        AustraliaPageActions autraliaPage = new AustraliaPageActions(driver);

        autraliaPage.clickWhereToDeliver(test);
        autraliaPage.enterCity(test);
        autraliaPage.clickLocation(test);
        autraliaPage.clickContinueShopping(test);

        autraliaPage.verifyWelcomeText(test);
    }

    /**
     * Method Name: sendGiftToAustraliaBasedOnOccasion
     * Author: Nikitta Kuriakose
     * Description: Tests sending gifts to Australia based on occasion selection.
     * Return Type: void
     */
    @Test(enabled = false, groups = {"regression", "Australia", "sendGiftToAustraliaBasedOnOccasion"})
    public void sendGiftToAustraliaBasedOnOccasion() throws Exception {
        test = reports.createTest("Sending gift to Australia based on occasion");

        homePage.scrollToSendGiftsAbroad(test);
        homePage.clickAustralia(test);

        AustraliaPageActions australiaPage = new AustraliaPageActions(driver);

        australiaPage.clickWhereToDeliver(test);
        australiaPage.enterCity(test);
        australiaPage.clickLocation(test);
        australiaPage.clickContinueShopping(test);

        australiaPage.scrollToOccasion(test);
        australiaPage.clickOccasion(test);
        australiaPage.clickWedding(test);
        australiaPage.clickFindGifts(test);
        australiaPage.verifyHeading(test);
    }
    /**
     * Method Name: navigateBackToHomePage
     * Author: Nikitta Kuriakose
     * Description: Tests navigation back to the Home page from Kitchen & Dining.
     * Return Type: void
     * Parameters:
     *   - None (uses initialized driver and ExtentTest)
     */
    @Test(enabled=false, groups = {"regression", "KitchenAndDining", "navigateBackToHomePage"})
    public void navigateBackToHomePage() throws Exception {
        test = reports.createTest("Navigate back to home page");

        homePage.scrollToHomeAndLivingGifts(test);
        homePage.clickKitchenAndDining(test);

        KitchenAndDiningPageActions kitchenPage = new KitchenAndDiningPageActions(driver);

        kitchenPage.clickProduct(test);
        kitchenPage.clickHome(test);
        kitchenPage.verifyUrl(test);
    }

    /**
     * Method Name: viewDescription
     * Author: Nikitta Kuriakose
     * Description: Tests viewing and verifying the description of a chocolate product.
     * Return Type: void
     * Parameters:
     *   - None (uses initialized driver and ExtentTest)
     */
    @Test(enabled=false, groups = {"regression", "Chocolates", "viewDescription"})
    public void viewDescription() throws Exception {
        test = reports.createTest("Description of a product");

        homePage.hoverOverAnniversary(test);
        homePage.clickChocolates(test);

        ChocolatePageActions chocolatePage = new ChocolatePageActions(driver);

        chocolatePage.clickFirstChocolate(test);
        chocolatePage.clickDescription(test);
        chocolatePage.verifyDescription(test);
    }

    /**
     * Method Name: viewDeliveryInformation
     * Author: Nikitta Kuriakose
     * Description: Tests viewing and verifying delivery information of a chocolate product.
     * Return Type: void
     * Parameters:
     *   - None (uses initialized driver and ExtentTest)
     */
    @Test(enabled=false, groups = {"regression", "Chocolates", "viewDeliveryInformation"})
    public void viewDeliveryInformation() throws Exception {
        test = reports.createTest("Delivery information of a product");

        homePage.hoverOverAnniversary(test);
        homePage.clickChocolates(test);

        ChocolatePageActions chocolatePage = new ChocolatePageActions(driver);

        chocolatePage.clickFirstChocolate(test);
        chocolatePage.clickDeliveryInfo(test);
        chocolatePage.verifyDelivery(test);
    }

    /**
     * Method Name: viewInstructions
     * Author: Nikitta Kuriakose
     * Description: Tests viewing and verifying instructions of a chocolate product.
     * Return Type: void
     * Parameters:
     *   - None (uses initialized driver and ExtentTest)
     */
    @Test(enabled=false, groups = {"regression", "Chocolates", "viewInstructions"})
    public void viewInstructions() throws Exception {
        test = reports.createTest("Instructions of a product");

        homePage.hoverOverAnniversary(test);
        homePage.clickChocolates(test);

        ChocolatePageActions chocolatePage = new ChocolatePageActions(driver);

        chocolatePage.clickFirstChocolate(test);
        chocolatePage.clickInstructions(test);
        chocolatePage.verifyInstruction(test);
    }

    /**
     * Method Name: timeLeftForTodayDelivery
     * Author: Nikitta Kuriakose
     * Description: Tests verifying the time left for delivery of mixed flowers by today.
     * Return Type: void
     * Parameters:
     *   - None (uses initialized driver and ExtentTest)
     */
    @Test(enabled=false, groups = {"smoke", "MixedFlowers", "timeLeftForTodayDelivery"})
    public void timeLeftForTodayDelivery() throws Exception {
        test = reports.createTest("Time left for delivery by today");

        homePage.hoverOverFlowers(test);
        homePage.clickMixedFlowers(test);

        MixedFlowerPageActions mixedFlowerPage = new MixedFlowerPageActions(driver);

        mixedFlowerPage.clickFirstFlower(test);
        mixedFlowerPage.scrollToTimeLeft(test);
        mixedFlowerPage.veirfyTimeLeft(test);
    }

    /**
     * Method Name: getListOfRedFlowers
     * Author: Nikitta Kuriakose
     * Description: Tests fetching and verifying the list of red flowers.
     * Return Type: void
     * Parameters:
     *   - None (uses initialized driver and ExtentTest)
     */
    @Test(enabled=false, groups = {"regression", "RedFlowers", "getListOfRedFlowers"})
    public void getListOfRedFlowers() throws Exception {
        test = reports.createTest("List of red flowers");

        homePage.hoverOverFlowers(test);
        homePage.clickRed(test);

        RedPageActions redPage = new RedPageActions(driver);

        redPage.clickSort(test);
        redPage.clickNew(test);
        redPage.getList(test);
        redPage.verifyHeading(test);
    }
    
    /**
     * Method Name: navigateToPreviousPage
     * Author: Nikitta Kuriakose
     * Description: Tests navigation back to the previous page from Carnations to Exotic Flowers.
     * Return Type: void
     * Parameters:
     *   - None (uses initialized driver and ExtentTest)
     */
    @Test(enabled=false, groups = {"regression", "Carnations", "navigateToPreviousPage"})
    public void navigateToPreviousPage() throws Exception {
        test = reports.createTest("Navigate back to previous page");

        homePage.scrollToPickFlowers(test);
        homePage.clickCarnations(test);

        homePage.hoverOverFlowers(test);
        homePage.clickExoticFlowers(test);

        CarnationPageActions carnationPage = new CarnationPageActions(driver);

        carnationPage.navigateBack(test);
        carnationPage.verifyHeading(test);
    }

    /**
     * Method Name: searchingLiliesThroughSearchBar
     * Author: Nikitta Kuriakose
     * Description: Tests searching for lilies using the search bar and verifying the heading.
     * Return Type: void
     * Parameters:
     *   - None (uses initialized driver and ExtentTest)
     */
    @Test(enabled=false, groups = {"smoke", "Lilies", "searchingLiliesThroughSearchBar"})
    public void searchingLiliesThroughSearchBar() throws Exception {
        test = reports.createTest("Searching lilies through search bar");

        homePage.sendLilies(test);
        homePage.enterActionOnSearch(test);

        LilyPageActions lilyPage = new LilyPageActions(driver);
        lilyPage.verifyHeading(test);
    }

    /**
     * Method Name: settingMinimumPrice
     * Author: Nikitta Kuriakose
     * Description: Tests setting a custom minimum price for roses and verifying the product price.
     * Return Type: void
     * Parameters:
     *   - None (uses initialized driver and ExtentTest)
     */
    @Test(enabled=false, groups = {"regression", "Roses", "settingMinimumPrice"})
    public void settingMinimumPrice() throws Exception {
        test = reports.createTest("Setting custom minimum price");

        homePage.scrollToPickFlowers(test);
        homePage.clickRoses(test);

        RosesPageActions rosesPage = new RosesPageActions(driver);

        rosesPage.clickMinimum(test);
        rosesPage.sendMinimumValue(test);
        rosesPage.enterMinimumValue(test);
        rosesPage.verifyPrice(test);
    }

    /**
     * Method Name: clearingFilter
     * Author: Nikitta Kuriakose
     * Description: Tests clearing applied filters in Flower Best Sellers and verifying they are unchecked.
     * Return Type: void
     * Parameters:
     *   - None (uses initialized driver and ExtentTest)
     */
    @Test(enabled=false, groups = {"regression", "FlowerBestSellers", "clearingFilter"})
    public void clearingFilter() throws Exception {
        test = reports.createTest("Clearing filters applied");

        homePage.scrollToPickFlowers(test);
        homePage.clickFlowerBestSellers(test);

        FlowerBestSellersPageActions flowerBestSellerPage = new FlowerBestSellersPageActions(driver);

        flowerBestSellerPage.selectGiftType(test);
        flowerBestSellerPage.selectFirstOption(test);
        flowerBestSellerPage.scrollToClearButton(test);
        flowerBestSellerPage.clickClearAll(test);
        flowerBestSellerPage.verifyUnchecked(test);
    }

    /**
     * Method Name: availableOffers
     * Author: Nikitta Kuriakose
     * Description: Tests fetching and verifying the number of available offers for a product.
     * Return Type: void
     * Parameters:
     *   - None (uses initialized driver and ExtentTest)
     */
    @Test(enabled=false, groups = {"regression", "FlowerBestSellers", "availableOffers"})
    public void availableOffers() throws Exception {
        test = reports.createTest("Getting number of offers available");

        homePage.scrollToPickFlowers(test);
        homePage.clickFlowerBestSellers(test);

        FlowerBestSellersPageActions flowerBestSellerPage = new FlowerBestSellersPageActions(driver);

        flowerBestSellerPage.clickFirstProduct(test);
        flowerBestSellerPage.scrollToOffers(test);
        flowerBestSellerPage.verifyList(test);
    }

    /**
     * Method Name: enlargeImage
     * Author: Nikitta Kuriakose
     * Description: Tests enlarging the image of a product and verifying the close button.
     * Return Type: void
     * Parameters:
     *   - None (uses initialized driver and ExtentTest)
     */
    @Test(enabled=false, groups = {"regression", "FlowerBestSellers", "enlargeImage"})
    public void enlargeImage() throws Exception {
        test = reports.createTest("Enlarging image of a product");

        homePage.scrollToPickFlowers(test);
        homePage.clickFlowerBestSellers(test);

        FlowerBestSellersPageActions flowerBestSellerPage = new FlowerBestSellersPageActions(driver);

        flowerBestSellerPage.clickFirstProduct(test);
        flowerBestSellerPage.clickImage(test);
        flowerBestSellerPage.verifyCloseButton(test);
    }

    /**
     * Method Name: similarProducts
     * Author: Nikitta Kuriakose
     * Description: Tests fetching and verifying similar products for Sunflowers.
     * Return Type: void
     * Parameters:
     *   - None (uses initialized driver and ExtentTest)
     */
    @Test(enabled=false, groups = {"regression", "SunFlowers", "similarProducts"})
    public void similarProducts() throws Exception {
        test = reports.createTest("Getting similar producst");

        homePage.hoverOverFlowers(test);
        homePage.clickSunFlowers(test);

        SunFlowersPageActions sunFlowerPage = new SunFlowersPageActions(driver);

        sunFlowerPage.clickFirstProduct(test);
        sunFlowerPage.scrollToSimilarProducts(test);
        sunFlowerPage.verifyText(test);
    }

    /**
     * Method Name: visionAndMission
     * Author: Nikitta Kuriakose
     * Description: Tests navigating to the Vision and Mission page and verifying the heading text.
     * Return Type: void
     * Parameters:
     *   - None (uses initialized driver and ExtentTest)
     */
    @Test(enabled=false, groups = {"regression", "Corporate", "visionAndMission"})
    public void visionAndMission() throws Exception {
        test = reports.createTest("Getting vision and mission about the company");

        CorporatePageActions corporatePage = new CorporatePageActions(driver);

        homePage.clickCorporate(test);

        corporatePage.hoverOverAboutUs(test);
        corporatePage.clickVisionAndMission(test);

        VisionAndMissionPageActions visionAndMissionPage = new VisionAndMissionPageActions(driver);

        visionAndMissionPage.verifyHeading(test);
    }
	
	
    /**
     * Method Name: brandSelection
     * Author: Nikitta Kuriakose
     * Description: Tests viewing products based on brand selection in the "Her" section.
     * Return Type: void
     */
    @Test(enabled=false, groups = {"regression", "Her", "brandSelection"})
    public void brandSelection() throws Exception {
        test = reports.createTest("View products based on brand");

        homePage.clickSearchBar(test);
        homePage.clickHer(test);

        HerPageActions herPage = new HerPageActions(driver);

        herPage.clickBrand(test);
        herPage.selectFirstOption(test);
        herPage.selectSecondOption(test);
        herPage.verifyProductsSize(test);
    }

    /**
     * Method Name: buyWithoutDeliveryDate
     * Author: Nikitta Kuriakose
     * Description: Tests the Buy Now functionality without selecting a delivery date.
     * Return Type: void
     */
    @Test(enabled=false, groups = {"smoke", "Bride", "buyWithoutDeliveryDate"})
    public void buyWithoutDeliveryDate() throws Exception {
        test = reports.createTest("Trying Buy Now button without giving delivery date");

        homePage.hoverOverAnniversary(test);
        homePage.clickBride(test);

        BridePageActions bridePage = new BridePageActions(driver);

        bridePage.clickFirstProduct(test);
        bridePage.clickBuyNow(test);
        bridePage.verifyWarning(test);
    }

    /**
     * Method Name: addingMultipleItemsInCart
     * Author: Nikitta Kuriakose
     * Description: Tests adding multiple items to the cart and verifying cart contents.
     * Return Type: void
     */
    @Test(enabled=false, groups = {"critical", "Bride", "addingMultipleItemsInCart"})
    public void addingMultipleItemsInCart() throws Exception {
        test = reports.createTest("Adding multiple items in cart");

        homePage.hoverOverAnniversary(test);
        homePage.clickBride(test);

        BridePageActions bridePage = new BridePageActions(driver);

        bridePage.clickFirstProduct(test);

        FirstExoticFlowerPageActions productPage = new FirstExoticFlowerPageActions(driver);

        productPage.selectTomorrow(test);
        productPage.selectDeliveryType(test);
        productPage.selectTimeSlot(test);
        productPage.clickAddToCart(test);

        CartPageActions cartPage = new CartPageActions(driver);

        cartPage.clickAdd(test);
        cartPage.clickConfirm(test);
        cartPage.verifyCart(test);
    }

    /**
     * Method Name: verifyWarningForEmptyName
     * Author: Nikitta Kuriakose
     * Description: Tests verifying the warning message when the name field is left empty in enquiry form.
     * Return Type: void
     */
    @Test(enabled=false, groups = {"regression", "Corporate", "verifyWarningForEmptyName"})
    public void verifyWarningForEmptyName() throws Exception {
        test = reports.createTest("Verify the warning message for empty name");

        CorporatePageActions corporatePage = new CorporatePageActions(driver);

        homePage.clickCorporate(test);

        corporatePage.scrollToEnquireNow(test);
        corporatePage.clickEnquire(test);
        corporatePage.clickSubmit(test);
        corporatePage.verifyNameCannotBeEmptyMessage(test);
    }

    /**
     * Method Name: invalidEmailChcek
     * Author: Nikitta Kuriakose
     * Description: Tests verifying the warning message for invalid email in enquiry form.
     * Return Type: void
     */
    @Test(enabled=false, groups = {"regression", "Corporate", "invalidEmailChcek"})
    public void invalidEmailChcek() throws Exception {
        test = reports.createTest("Verify the warning message for invalid email");

        CorporatePageActions corporatePage = new CorporatePageActions(driver);

        homePage.clickCorporate(test);

        corporatePage.scrollToEnquireNow(test);
        corporatePage.clickEnquire(test);
        corporatePage.enterName(test);
        corporatePage.enterPhoneNumber(test);
        corporatePage.enterInvalidEmail(test);
        corporatePage.enterQuantity(test);
        corporatePage.enterCompany(test);
        corporatePage.clickSubmit(test);
        corporatePage.verifyHeading(test);
    }

    /**
     * Method Name: productsByArrangement
     * Author: Nikitta Kuriakose
     * Description: Tests selecting products based on arrangement type (Bouquet).
     * Return Type: void
     */
    @Test(enabled=false, groups = {"regression", "Roses", "productsByArrangement"})
    public void productsByArrangement() throws Exception {
        test = reports.createTest("Selecting products based on arrangement");

        homePage.scrollToPickFlowers(test);
        homePage.clickRoses(test);

        GerberasPageActions gerberasPage = new GerberasPageActions(driver);

        gerberasPage.clickArrangement(test);
        gerberasPage.clickBouquet(test);
        gerberasPage.verifyUrl(test);
    }

    /**
     * Method Name: productsByColor
     * Author: Nikitta Kuriakose
     * Description: Tests selecting products based on color filter (Pink).
     * Return Type: void
     */
    @Test(enabled=false, groups = {"regression", "FlowerBestSellers", "productsByColor"})
    public void productsByColor() throws Exception {
        test = reports.createTest("Selecting products based on arrangement");

        homePage.scrollToPickFlowers(test);
        homePage.clickFlowerBestSellers(test);

        GerberasPageActions gerberasPage = new GerberasPageActions(driver);

        gerberasPage.clickColor(test);
        gerberasPage.selectPink(test);
        gerberasPage.verifyUrlForColor(test);
    }

    /**
     * Method Name: getCombosFromSingapore
     * Author: Nikitta Kuriakose
     * Description: Tests fetching combo gifts from Singapore and verifying heading text.
     * Return Type: void
     */
    @Test(enabled=false, groups = {"smoke", "Singapore", "getCombosFromSingapore"})
    public void getCombosFromSingapore() throws Exception {
        test = reports.createTest("Get Combo gifts from Singapore");

        homePage.scrollToSendGiftsAbroad(test);
        homePage.clickSingapore(test);

        SingaporePageActions singaporePage = new SingaporePageActions(driver);

        singaporePage.hoverOverCombos(test);
        singaporePage.clickAllGifts(test);
        singaporePage.verifyGifts(test);
    }

    /**
     * Method Name: tearDown
     * Author: Nikitta Kuriakose
     * Description: Closes the browser after each test method execution.
     * Return Type: void
     */
    @AfterMethod
    public void tearDown() {
    	
        if (driver != null) driver.quit();
        
        ProgressBarUtil.updateProgress();
    }

    /**
     * Method Name: flushReport
     * Author: Nikitta Kuriakose
     * Description: Flushes the ExtentReports instance after all tests are executed.
     * Return Type: void
     */
    @AfterTest
    public void flushReport() {
    	
        reports.flush();
        
        ProgressBarUtil.close();
        
        FailureTrendAnalyzer.analyzeAndWrite();
        
        EmailSender.sendReport();

    }
}