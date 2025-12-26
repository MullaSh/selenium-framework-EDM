package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

public class NGroupPage extends BasePage {

    private static final Logger log = LogManager.getLogger(NGroupPage.class);

    public NGroupPage(WebDriver driver){
        super(driver);
    }

    // FRAME LOCATORS
    By btnGroup = By.id("ucMenu1_Li7");
    // By btnExpandFilter = By.id("displayText");//move to basepage
    // By btnAddNewRow = By.id("ctl00_ContentDefault_rgridList_ctl00_ctl02_ctl00_rbtAdd"); //move to basepage
    By groupNameField = By.id("ContentDefault_tbHeaderNewsletterGroupName");
    By descriptionField = By.id("ContentDefault_tbDescription");
    By activeStatusCheckbox = By.id("ContentDefault_cbHeaderIsActive");
    // By btnSave = By.id("ctl00_ContentDefault_btnSave_input"); //move to basepage
    By btnDeleteSln = By.id("ctl00_ContentDefault_rgridList_ctl00_ctl04_ibtDelete");
    By btnEditSln = By.id("ctl00_ContentDefault_rgridList_ctl00_ctl04_ibtEdit");
    By keywordField = By.id("ContentDefault_tbFilterKeywords");
    //By btnSearch = By.id("ctl00_ContentDefault_btnSearch_input"); //move to base page

    public void waitGroupVisible() {
        log.info("Waiting until Group button visible...");
        waitVisible(btnGroup);
    }

    public void clickGroup(){
        log.info("Clicking Group menu");
        click(btnGroup);
    }

    public void inputGroupName(String groupName){
        log.info("Typing group name: " + groupName);
        type(groupNameField, groupName);
    }

    public void inputGroupName2(String groupname){
        log.info("Typing group name: " + groupname);
        typeWithoutClear(groupNameField, groupname);
    }

    public void inputDescription(String desc){
        log.info("Typing description: " + desc);
        type(descriptionField, desc);
    }

    public void clickActiveStatus(){
        log.info("Clicking Active Status checkbox...");
        click(activeStatusCheckbox);
    }

    public void clickBtnDelete(){
        log.info("Clicking Delete button...");
        click(btnDeleteSln);
    }

    public void clickBtnEdit(){
        log.info("Clicking Edit button...");
        click(btnEditSln);
    }

    public void inputKeyword(String keyword){
        log.info("Typing keyword: " + keyword);
        type(keywordField, keyword);
    }

}
