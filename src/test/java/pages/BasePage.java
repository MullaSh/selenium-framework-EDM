package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    // Logger milik Log4j2
    protected static final Logger log = LogManager.getLogger(BasePage.class);

    // ==== COMMON LOCATORS ====
    By mainFrame = By.xpath("//frame");
    By childFrame = By.xpath("//frame");
    By btnReport = By.id("ucMenu1_rmReport");
    By btnNewsletter = By.id("ucMenu1_Li5");
    By btnAddNewRow = By.id("ctl00_ContentDefault_rgridList_ctl00_ctl02_ctl00_rbtAdd");
    By btnSave = By.id("ctl00_ContentDefault_btnSave_input");
    By btnExpandFilter = By.id("displayText");
    By btnSearch = By.id("ctl00_ContentDefault_btnSearch_input");
    By fieldKeyword = By.id("ContentDefault_tbFilterKeywords");
    By btnChangePage = By.id("ctl00_ContentDefault_rgridList_ctl00_ctl03_ctl01_ChangePageSizeLinkButton");

    public BasePage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        //new with log4j
        log.info("BasePage initialized with driver + WebDriverWait(10s)");
    }

    // === WAITS ===
    protected WebElement waitVisible(By locator){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitClickable(By locator){
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected WebElement waitPresent(By locator){
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    // === BASIC ACTIONS ===
    protected void click(By locator){
        waitVisible(locator).click();
    }

    protected void type(By locator, String text){
        WebElement el = waitVisible(locator);
        el.clear();
        el.sendKeys(text);
    }

    protected void typeWithoutClear(By locator, String text){
        WebElement el = waitVisible(locator);
        el.sendKeys(text);   
    }

    // === FRAME HANDLING ===
    protected void switchToFrame(By locator){
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(locator));
    }

    public void switchToDefault(){
        log.info("Switching to default content");
        driver.switchTo().defaultContent();
    }

    // === HARD WAIT ===
    public void waitForSeconds(int seconds){
        log.info("Hard wait for " + seconds + " seconds");
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            log.error("Interrupted during sleep", e);
            e.printStackTrace();
        }
    }

    // === ALERT HANDLER ===
    public void acceptAlert(){
        log.info("Accepting alert");
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
    }

    // === COMMON METHODS (Reusable) ===
    public void goToMainFrame(){
        log.info("Going to main frame");
        switchToFrame(mainFrame);
    }

    public void goToChildFrame(){
        log.info("Going to child frame");
        switchToFrame(childFrame);
    }

    public void hoverButton(By locator){
        Actions act = new Actions(driver);
        act.moveToElement(waitVisible(locator)).perform();
    }

    public void hoverNewsletter(){
        log.info("Hovering newsletter menu");
        hoverButton(btnNewsletter);
    }

    public void hoverReport(){
        log.info("Hovering report menu");
        hoverButton(btnReport);
    }

    public void clickBtnSave(){
        log.info("Clicking Save button");
        click(btnSave);
    }

    public void clickAddNewRow(){
        log.info("Clicking Add New Row button");
        click(btnAddNewRow);
    }

    public void expandFilter(){
        log.info("Expanding Filter");
        click(btnExpandFilter);
    }

    public void clickSearch(){
        log.info("Clicking Search button");
        click(btnSearch);
    }

    public void inputKeyword(String keyword){
        log.info("Typing keyword: " + keyword);
        type(fieldKeyword, keyword);
    }

    // ================ VERIFY METHODS ==================
    /** verify element visible */
    public boolean verifyVisible(By locator){
        try {
            waitVisible(locator);
            return true;
        } catch (Exception e){
            log.warn("Element not visible: " + locator);
            return false;
        }
    }

    /** verify element clickable */
    public boolean verifyClickable(By locator){
        try {
            waitClickable(locator);
            return true;
        } catch (Exception e){
            return false;
        }
    }

    /** verify element present */
    public boolean verifyPresent(By locator){
        try {
            waitPresent(locator);
            return true;
        } catch (Exception e){
            return false;
        }
    }


    // === VERIFY getTEXT / ATTRIBUTE ===
    // public boolean verifyEquals(String actual, String expected){
    //     return actual.equals(expected);
    // }
    public boolean verifyTextEquals(By locator, String expected){
        String actual = getText(locator);
        boolean match = actual.matches(expected);
        if (match) {
            log.info("[PASS] Text equals: " + actual);
        } else {
            log.error("[FAIL] Text mismatch. Actual: " + actual + " Expected: " + expected);
            throw new AssertionError(
                "Text mismatch!\nActual: " + actual + "\nExpected pattern: " + expected
            );
        }
        return true;
    }

    public boolean verifyContains(By locator, String partial) {
        String actual = getText(locator);
        boolean contains = actual.contains(partial);
        if (contains) {
            log.info("[PASS] Text contains: " + partial);
        } else {
            log.error("[FAIL] Text does NOT contain expected value");
            throw new AssertionError(
                "Text does NOT contain expected value!\nActual: " + actual + "\nExpected: " + partial
            );
        }
        return true;
    }

    public boolean verifyTextMatches(By locator, String regex) {
        String actual = getText(locator);
        boolean match = actual.matches(regex);
        if (match) {
            log.info("[PASS] Regex match: " + actual);
        } else {
            log.error("[FAIL] Regex mismatch");
            throw new AssertionError(
                "Text mismatch!\nActual: " + actual + "\nExpected regex: " + regex
            );
        }
        return true;
    }

     // === CHECK ELEMENT STATE ===
    public boolean isDisplayed(By locator){
        try {
            return waitVisible(locator).isDisplayed();
        } catch(Exception e){
            log.warn("Element not displayed: " + locator);
            return false;
        }
    }

    public boolean isEnabled(By locator){
        try {
            return waitVisible(locator).isEnabled();
        } catch(Exception e){
            log.warn("Element not enabled: " + locator);
            return false;
        }
    }


    // === Get Text ===
    public String getText(By locator){
        return waitVisible(locator).getText();
    }

    // -- for <select> tag, select by text
    public void selectDropdownByText(By dropdownLocator, String visibleText) {
        click(dropdownLocator); // buka dropdown dulu
        By optionLocator = By.xpath("//*[normalize-space()='" + visibleText + "']");
        click(optionLocator);
    }

    public void executeJS(String script, Object... args) {
        log.info("Executing JS: " + script);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(script, args);
    }

    // === SCREENSHOT (optional professional) ===
    /*
    public void takeScreenshot(String filename){
        File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        File dest = new File("screenshots/" + filename + ".png");
        Files.copy(src.toPath(), dest.toPath());
    }
    */

    // -- SCROLL Element --
    public void scrollElementVertically(By locator, int pixels) {
        WebElement el = driver.findElement(locator);
        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].scrollTop += arguments[1];", el, pixels); // + scroll bawah, - sebaliknya
    }


    public void scrollElementHorizontally(By locator, int pixels) {
        WebElement el = driver.findElement(locator);
        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].scrollLeft += arguments[1];", el, pixels); // + scroll kanan, - sebaliknya
    }


    // Scroll to element
    public void scrollToElement(By locator) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);
    }


}