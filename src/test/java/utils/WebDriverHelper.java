package utils;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class WebDriverHelper {
    
    WebDriver driver;
    WebDriverWait wait ;
    SoftAssert softAssert;   

    /**
     * Constructor Name: WebDriverHelper
     * Author: Nikitta Kuriakose
     * Description: Initializes WebDriverHelper with WebDriver, WebDriverWait (15 seconds), and SoftAssert.
     * Parameters:
     *   - WebDriver driver: Selenium WebDriver instance
     */
    public WebDriverHelper(WebDriver driver) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.driver = driver;
        this.softAssert = new SoftAssert();
    }

    /**
     * Method Name: waitForElementToBeVisible
     * Author: Nikitta Kuriakose
     * Description: Waits until the specified element is visible on the page.
     * Return Type: WebElement
     * Parameters:
     *   - By locator: Locator of the element
     */
    public WebElement waitForElementToBeVisible(By locator) {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            LoggerUtil.info("Element visible: " + locator.toString());
            return element;
        } catch (Exception e) {
            LoggerUtil.error("Failed to wait for element visibility: " + locator.toString() + " | " + e.getMessage());
            ScreenshotUtil.takeScreenshot("waitForElementToBeVisible");
            return null;
        }
    }

    /**
     * Method Name: waitForElementToBeClickable
     * Author: Nikitta Kuriakose
     * Description: Waits until the specified element is clickable.
     * Return Type: WebElement
     * Parameters:
     *   - By locator: Locator of the element
     */
    public WebElement waitForElementToBeClickable(By locator) {
        try {
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
            LoggerUtil.info("Element clickable: " + locator.toString());
            return element;
        } catch (Exception e) {
            LoggerUtil.error("Failed to wait for element clickable: " + locator.toString() + " | " + e.getMessage());
            ScreenshotUtil.takeScreenshot("waitForElementToBeClickable");
            return null;
        }
    }

    /**
     * Method Name: clickOnElement
     * Author: Nikitta Kuriakose
     * Description: Clicks on the specified element.
     * Return Type: void
     * Parameters:
     *   - By locator: Locator of the element
     */
    public void clickOnElement(By locator) {
        try {
            driver.findElement(locator).click();
            LoggerUtil.info("Clicked element: " + locator.toString());
        } catch (Exception e) {
            LoggerUtil.error("Failed to click element: " + locator.toString() + " | " + e.getMessage());
            ScreenshotUtil.takeScreenshot("clickOnElement");
        }
    }

    /**
     * Method Name: sendKeys
     * Author: Nikitta Kuriakose
     * Description: Sends input text to the specified element.
     * Return Type: void
     * Parameters:
     *   - By locator: Locator of the element
     *   - String input: Text to be entered
     */
    public void sendKeys(By locator, String input) {
        try {
            WebElement element = waitForElementToBeClickable(locator);
            element.sendKeys(input);
            LoggerUtil.info("Sent keys '" + input + "' to element: " + locator.toString());
        } catch (Exception e) {
            LoggerUtil.error("Failed to send keys to element: " + locator.toString() + " | " + e.getMessage());
            ScreenshotUtil.takeScreenshot("sendKeys");
        }
    }
    
    /**
     * Method Name: sendKeys
     * Author: Nikitta Kuriakose
     * Description: Sends input text to the specified element.
     * Return Type: void
     * Parameters:
     *   - By locator: Locator of the element
     */
    public void sendKeys(By locator) {
        try {
            WebElement element = waitForElementToBeClickable(locator);
            element.sendKeys(Keys.ENTER);
            LoggerUtil.info("Enter action performed: " + locator.toString());
        } catch (Exception e) {
            LoggerUtil.error("Failed to perform enter action: " + locator.toString() + " | " + e.getMessage());
            ScreenshotUtil.takeScreenshot("sendKeys");
        }
    }
    
    /**
     * Method Name: hoverOverElement
     * Author: Nikitta Kuriakose
     * Description: Performs a hover action over the specified element using Actions class.
     * Return Type: void
     * Parameters:
     *   - By locator: Locator of the element
     */
    public void hoverOverElement(By locator) {
        try {
            Actions action = new Actions(driver);
            WebElement element = driver.findElement(locator);
            action.moveToElement(element).build().perform();
            LoggerUtil.info("Hovered over element: " + locator.toString());
        } catch (Exception e) {
            LoggerUtil.error("Failed to hover over element: " + locator.toString() + " | " + e.getMessage());
            ScreenshotUtil.takeScreenshot("hoverOverElement");
        }
    }

    /**
     * Method Name: enterAction
     * Author: Nikitta Kuriakose
     * Description: Performs an ENTER key action on the specified element.
     * Return Type: void
     * Parameters:
     *   - By locator: Locator of the element
     */
    public void enterAction(By locator) {
        try {
            WebElement element = waitForElementToBeClickable(locator);
            element.sendKeys(Keys.ENTER);
            LoggerUtil.info("Pressed ENTER on element: " + locator.toString());
        } catch (Exception e) {
            LoggerUtil.error("Failed to press ENTER on element: " + locator.toString() + " | " + e.getMessage());
            ScreenshotUtil.takeScreenshot("enterAction");
        }
    }

    /**
     * Method Name: getText
     * Author: Nikitta Kuriakose
     * Description: Retrieves the text content of the specified element.
     * Return Type: String
     * Parameters:
     *   - By locator: Locator of the element
     */
    public String getText(By locator) {
        try {
            String text = driver.findElement(locator).getText();
            LoggerUtil.info("Got text '" + text + "' from element: " + locator.toString());
            return text;
        } catch (Exception e) {
            LoggerUtil.error("Failed to get text from element: " + locator.toString() + " | " + e.getMessage());
            ScreenshotUtil.takeScreenshot("getText");
            return null;
        }
    }

    /**
     * Method Name: selectByVisibleText
     * Author: Nikitta Kuriakose
     * Description: Selects an option from a dropdown by visible text.
     * Return Type: void
     * Parameters:
     *   - By locator: Locator of the dropdown element
     *   - String input: Visible text to select
     */
    public void selectByVisibleText(By locator, String input) {
        try {
            new Select(driver.findElement(locator)).selectByVisibleText(input);
            LoggerUtil.info("Selected '" + input + "' from dropdown: " + locator.toString());
        } catch (Exception e) {
            LoggerUtil.error("Failed to select from dropdown: " + locator.toString() + " | " + e.getMessage());
            ScreenshotUtil.takeScreenshot("selectByVisibleText");
        }
    }

    /**
     * Method Name: switchWindow
     * Author: Nikitta Kuriakose
     * Description: Switches WebDriver focus to a child window.
     * Return Type: void
     */
    public void switchWindow() {
        try {
            String parentWindow = driver.getWindowHandle();
            Set<String> allHandles = driver.getWindowHandles();
            for (String child : allHandles) {
                if (!parentWindow.equalsIgnoreCase(child)) {
                    driver.switchTo().window(child);
                }
            }
            LoggerUtil.info("Switched to child window");
        } catch (Exception e) {
            LoggerUtil.error("Failed to switch window | " + e.getMessage());
            ScreenshotUtil.takeScreenshot("switchWindow");
        }
    }

    /**
     * Method Name: jsScroll
     * Author: Nikitta Kuriakose
     * Description: Scrolls the page to bring the specified element into view using JavaScript.
     * Return Type: void
     * Parameters:
     *   - By locator: Locator of the element
     */
    public void jsScroll(By locator) {
        try {
            JavascriptExecutor jse = (JavascriptExecutor) driver;
            WebElement element = driver.findElement(locator);
            jse.executeScript("arguments[0].scrollIntoView(true)", element);
            LoggerUtil.info("Scrolled to element: " + locator.toString());
        } catch (Exception e) {
            LoggerUtil.error("Failed to scroll to element: " + locator.toString() + " | " + e.getMessage());
            ScreenshotUtil.takeScreenshot("jsScroll");
        }
    }
    
    /**
     * Method Name: moveToElement
     * Author: Nikitta Kuriakose
     * Description: Moves the mouse pointer to the specified element using Actions class.
     * Return Type: void
     * Parameters:
     *   - By locator: Locator of the element
     */
    public void moveToElement(By locator) {
        try {
            WebElement element = waitForElementToBeVisible(locator);
            new Actions(driver).moveToElement(element).perform();
            LoggerUtil.info("Moved to element: " + locator.toString());
        } catch (Exception e) {
            LoggerUtil.error("Failed to move to element: " + locator.toString() + " | " + e.getMessage());
            ScreenshotUtil.takeScreenshot("moveToElement");
        }
    }

    /**
     * Method Name: jsScrollByPixel
     * Author: Nikitta Kuriakose
     * Description: Scrolls the page vertically by 8000 pixels using JavaScript.
     * Return Type: void
     */
    public void jsScrollByPixel() {
        try {
            JavascriptExecutor jse = (JavascriptExecutor) driver;
            jse.executeScript("scrollBy(0,8000)");
            LoggerUtil.info("Scrolled by 8000 pixels");
        } catch (Exception e) {
            LoggerUtil.error("Failed to scroll by pixels | " + e.getMessage());
            ScreenshotUtil.takeScreenshot("jsScrollByPixel");
        }
    }

    /**
     * Method Name: jsClick
     * Author: Nikitta Kuriakose
     * Description: Performs a JavaScript click action on the specified element.
     * Return Type: void
     * Parameters:
     *   - By locator: Locator of the element
     */
    public void jsClick(By locator) {
        try {
            JavascriptExecutor jse = (JavascriptExecutor) driver;
            jse.executeScript("arguments[0].click()", driver.findElement(locator));
            LoggerUtil.info("JS clicked element: " + locator.toString());
        } catch (Exception e) {
            LoggerUtil.error("Failed to JS click element: " + locator.toString() + " | " + e.getMessage());
            ScreenshotUtil.takeScreenshot("jsClick");
        }
    }

    /**
     * Method Name: verifyText
     * Author: Nikitta Kuriakose
     * Description: Verifies that the actual text of the element contains the expected text.
     * Return Type: void
     * Parameters:
     *   - By locator: Locator of the element
     *   - String expectedText: Text expected to be present
     */
    public void verifyText(By locator, String expectedText) {
        try {
            String actualText = getText(locator);
            softAssert.assertTrue(actualText.contains(expectedText));
            LoggerUtil.info("Verified text. Expected: " + expectedText + " | Actual: " + actualText);
        } catch (Exception e) {
            LoggerUtil.error("Failed to verify text for locator: " + locator.toString() + " | " + e.getMessage());
            ScreenshotUtil.takeScreenshot("verifyText");
        }
    }

    /**
     * Method Name: assertAll
     * Author: Nikitta Kuriakose
     * Description: Executes all collected soft assertions.
     * Return Type: void
     */
    public void assertAll() {
        try {
            softAssert.assertAll();
            LoggerUtil.info("Soft assertions executed successfully");
        } catch (Exception e) {
            LoggerUtil.error("Soft assertions failed | " + e.getMessage());
            ScreenshotUtil.takeScreenshot("assertAll");
        }
    }

    /**
     * Method Name: highlightElement
     * Author: Nikitta Kuriakose
     * Description: Highlights the specified element with a red border using JavaScript,
     *              captures a screenshot, then removes the highlight.
     * Return Type: void
     * Parameters:
     *   - By locator: Locator of the element
     *   - ExtentTest test: ExtentTest instance for reporting
     */
//    public void highlightElement(By locator, ExtentTest test) {
//        try {
//            WebElement element = driver.findElement(locator);
//            JavascriptExecutor js = (JavascriptExecutor) driver;
//            js.executeScript("arguments[0].style.border='3px solid red'", element);
//            ReporterUtil.attachScreenshot("Element highlighted", test, "Element highlighted", Status.INFO);
//            Thread.sleep(500);
//            js.executeScript("arguments[0].style.border=''", element);
//            LoggerUtil.info("Highlighted element: " + locator.toString());
//        } catch (Exception e) {
//            LoggerUtil.error("Failed to highlight element: " + locator.toString() + " | " + e.getMessage());
//            ScreenshotUtil.takeScreenshot("highlightElement");
//        }
//    }
    
	    /**
	     * Method Name: highlightElement
	     * Author: Nikitta Kuriakose
	     * Description: Highlights the specified element with a red border using JavaScript,
	     *              captures a screenshot, then removes the highlight.
	     * Return Type: void
	     * Parameters:
	     *   - By locator: Locator of the element
	     *   - ExtentTest test: ExtentTest instance for reporting
	     *   - String elementName: Name of the element
	     */
	    public void highlightElement(By locator, String elementName, ExtentTest test) {
	        try {
	            WebElement element = driver.findElement(locator);
	            JavascriptExecutor js = (JavascriptExecutor) driver;
	            js.executeScript("arguments[0].style.border='3px solid red'", element);
	            ReporterUtil.attachScreenshot("Highlighted: " + elementName, test, "Highlighted: " + elementName, Status.INFO);
	            Thread.sleep(500);
	            js.executeScript("arguments[0].style.border=''", element);
	            LoggerUtil.info("Highlighted element: " + elementName);
	        } catch (Exception e) {
	            LoggerUtil.error("Failed to highlight element: " + elementName + " | " + e.getMessage());
	            ScreenshotUtil.takeScreenshot("highlightElement_" + elementName);
	        }
	    }
	    

    /**
     * Method Name: iframe
     * Author: Nikitta Kuriakose
     * Description: Switches to the iframe with id 'wiz-iframe', closes the popup,
     *              and then switches back to the default content.
     * Return Type: void
     */
    public void iframe() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("wiz-iframe")));
            LoggerUtil.info("Switched to iframe successfully");
            driver.findElement(By.xpath("//a[@class='wzrkClose']")).click();
        } catch (Exception e) {
            LoggerUtil.error("Failed to switch to iframe | " + e.getMessage());
            ScreenshotUtil.takeScreenshot("iframe");
        } finally {
            driver.switchTo().defaultContent();
        }
    }

    /**
     * Method Name: verifyUrl
     * Author: Nikitta Kuriakose
     * Description: Verifies that the current URL contains the expected string.
     * Return Type: void
     * Parameters:
     *   - String expectedUrl: Expected substring of the URL
     */
    public void verifyUrl(String expectedUrl) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            wait.until(ExpectedConditions.urlContains(expectedUrl));

            String actualUrl = driver.getCurrentUrl();
            softAssert.assertTrue(actualUrl.contains(expectedUrl),
                "URL verification failed. Expected to contain: " + expectedUrl + " but was: " + actualUrl);

            LoggerUtil.info("Verified URL contains expected string: " + expectedUrl);
        } catch (Exception e) {
            LoggerUtil.error("Failed to verify URL. Expected: " + expectedUrl + " | Exception: " + e.getMessage());
            ScreenshotUtil.takeScreenshot("verifyUrl");
        }
    }
    
    /**
     * Method Name: getList
     * Author: Nikitta Kuriakose
     * Description: Retrieves a list of elements for the given locator.
     * Return Type: List<WebElement>
     * Parameters:
     *   - By locator: Locator of the elements
     */
    public List<WebElement> getList(By locator) {
        try {
            List<WebElement> elements = driver.findElements(locator);
            LoggerUtil.info("Retrieved list of elements for locator: " + locator.toString() + " | Count: " + elements.size());
            return elements;
        } catch (Exception e) {
            LoggerUtil.error("Failed to get list of elements for locator: " + locator.toString() + " | Exception: " + e.getMessage());
            ScreenshotUtil.takeScreenshot("getList");
            return null;
        }
    }

    /**
     * Method Name: navigateBack
     * Author: Nikitta Kuriakose
     * Description: Navigates back to the previous page in the browser.
     * Return Type: void
     */
    public void navigateBack() {
        try {
            driver.navigate().back();
            LoggerUtil.info("Navigated back successfully");
        } catch (Exception e) {
            LoggerUtil.error("Failed to navigate back | Exception: " + e.getMessage());
            ScreenshotUtil.takeScreenshot("navigateBack");
        }
    }

    /**
     * Method Name: verifyUnchecked
     * Author: Nikitta Kuriakose
     * Description: Verifies that the specified element is not selected (unchecked).
     * Return Type: void
     * Parameters:
     *   - By locator: Locator of the element
     */
    public void verifyUnchecked(By locator) {
        try {
            softAssert.assertFalse(driver.findElement(locator).isSelected());
            LoggerUtil.info("Verified element is unchecked: " + locator.toString());
        } catch (Exception e) {
            LoggerUtil.error("Failed to verify element unchecked: " + locator.toString() + " | Exception: " + e.getMessage());
            ScreenshotUtil.takeScreenshot("verifyUnchecked");
        }
    }

    /**
     * Method Name: verifyIsDisplayed
     * Author: Nikitta Kuriakose
     * Description: Verifies that the specified element is displayed on the page.
     * Return Type: void
     * Parameters:
     *   - By locator: Locator of the element
     */
    public void verifyIsDisplayed(By locator) {
        try {
            softAssert.assertTrue(driver.findElement(locator).isDisplayed());
            LoggerUtil.info("Verified element is displayed: " + locator.toString());
        } catch (Exception e) {
            LoggerUtil.error("Failed to verify element displayed: " + locator.toString() + " | Exception: " + e.getMessage());
            ScreenshotUtil.takeScreenshot("verifyIsDisplayed");
        }
    }

    /**
     * Method Name: jsScrollByPixel
     * Author: Nikitta Kuriakose
     * Description: Scrolls the page by the specified number of pixels using JavaScript.
     * Return Type: void
     * Parameters:
     *   - int xPixels: Number of pixels to scroll horizontally
     *   - int yPixels: Number of pixels to scroll vertically
     */
    public void jsScrollByPixel(int xPixels, int yPixels) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollBy(arguments[0], arguments[1]);", xPixels, yPixels);
            LoggerUtil.info("Scrolled by pixels: X=" + xPixels + ", Y=" + yPixels);
        } catch (Exception e) {
            LoggerUtil.error("Failed to scroll by pixels | Exception: " + e.getMessage());
            ScreenshotUtil.takeScreenshot("jsScrollByPixel");
        }
    }
    
    /**
     * Method Name: secureSendKeys
     * Author: Nikitta Kuriakose
     * Description: Waits for a web element to be visible, clears existing text, 
     *              sends the provided data, and masks the input field as a password type 
     *              for security purposes.
     * Return Type: void
     */
    public void secureSendKeys(By locator, String data) {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            element.clear();
            element.sendKeys(data);
            ((JavascriptExecutor) driver).executeScript("arguments[0].setAttribute('type','password');", element);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }   
}
