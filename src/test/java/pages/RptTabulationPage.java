package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

public class RptTabulationPage extends BasePage{

    private static final Logger log = LogManager.getLogger(RptTabulationPage.class);

    public RptTabulationPage(WebDriver driver){
        super(driver);
    }

    // Locator
    By btnTabulation = By.id("ucMenu1_rmSurveyTabulationReport");
    By btnDropdownTempName = By.id("ctl00_ContentDefault_cmbTemplateName_Input");
    By fieldEmailID = By.id("ContentDefault_tbEmailId");
    By fieldRelID =  By.id("ContentDefault_tbRelId");
    By fieldSubsname = By.id("ContentDefault_tbFilterSubscriberName");
    By fieldEmailAdrs = By.id("ContentDefault_tbFilterEmail");
    By btnDropdownStatus = By.id("ctl00_ContentDefault_cmbFilterSendStatus_Input");
    // search option by text
    By optionTempName = By.xpath("//ul[contains(@class,'rcbList')]//li[normalize-space()='Tes Yaho2']");
    By optionStatus = By.xpath("//ul[contains(@class,'rcbList')]//li[normalize-space()='REPLY']");
    By tempNameGrid = By.xpath("//td[contains(@class,'grid-cell-wrap grid-col-base grid-col-center') and normalize-space()='Tes Yaho2']");
    By tableContainer = By.xpath("//div[contains(@class,'form-table') and contains(@style,'overflow-x')]");

    public void clickBtnTabulation(){
        log.info("Clicking Tabulation menu...");
        click(btnTabulation);
    }

    public void clickBtnTempName(){
        log.info("Opening Template Name dropdown...");
        click(btnDropdownTempName);
    }

    public void clickOptionTempName(){
        log.info("Selecting Template Name: Tes Yaho2");
        click(optionTempName);
    }

    public void clickBtnStatus(){
        log.info("Opening Status dropdown...");
        click(btnDropdownStatus);
    }

    public void clickOptionStatus(){
        log.info("Selecting Status: REPLY");
        click(optionStatus);
    }

    // public void verifyTempNameMatch(){
    //     verifyPresent(tempNameGrid);        
    //     String actualText = getText(tempNameGrid);
    //     String expectedText = "Tes Yaho2";
    //     boolean result = verifyEquals(actualText, expectedText);
    //     if (result) {
    //         System.out.println("[PASS] Template name sesuai!");
    //     } else {
    //         throw new AssertionError(
    //         "Verification FAILED! Expected: '" + expectedText + 
    //         "' but found: '" + actualText + "'"
    //         );
    //     }
    // }

    public void verifyTempNameMatch(){
        verifyTextEquals(tempNameGrid, "Tes Yaho2");
    }
    // public void scrollHorizontalGrid(int sPixel){
    //     waitVisible(tableContainer);
    //     click(tableContainer);
    //     scrollHorizontally(sPixel);
    // }

    public void scrollHorizontalGrid(int sPixel){
        log.info("Scrolling horizontal grid by " + sPixel + " pixels...");
        scrollElementHorizontally(tableContainer, sPixel);
    }

    public void scrollToBottomPage(){
        log.info("Scrolling to bottom of the page...");
        scrollToElement(btnChangePage);
    }

}
