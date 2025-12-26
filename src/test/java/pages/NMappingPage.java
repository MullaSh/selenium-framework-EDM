package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

public class NMappingPage extends BasePage {

    private static final Logger log = LogManager.getLogger(NMappingPage.class);

    public NMappingPage(WebDriver driver){
        super(driver);
        log.info("NMappingPage initialized");
    }

    //locator
    By btnMapping = By.id("ucMenu1_Li13");
    By mapCodeField = By.id("ctl00_ContentDefault_tbFileMappingCode");
    By mapNameField = By.id("ctl00_ContentDefault_tbFileMappingName");
    By mapDescField = By.id("ctl00_ContentDefault_tbFileMappingDesc");
    By prefixField = By.id("ctl00_ContentDefault_tbPrefixFileName");
    By pathField = By.id("ctl00_ContentDefault_tbPathRawFile");
    By groupNameDropdown = By.id("ctl00_ContentDefault_ddlEDMGroupName");
    By optionSelenium = By.xpath("//ul[@class='rcbList']/li[normalize-space()='test selenium']");
    By btnAddNewMap = By.id("ctl00_ContentDefault_rgridFileMappingDetail_ctl00_ctl02_ctl00_rbtAddNewMap");
    By FieldNameDropdown = By.id("ctl00_ContentDefault_rwDetail_C_ddlFieldNames");
    By colPositionField = By.id("ctl00_ContentDefault_rwDetail_C_tbColumnPosition");
    By delimiterCheckbox = By.id("ctl00_ContentDefault_rwDetail_C_cbIsUsingDelimiter");
    By delimTypeField = By.id("ctl00_ContentDefault_rwDetail_C_tbDelimiterType");
    By btnSaveMap = By.id("ctl00_ContentDefault_rwDetail_C_btnDetailSave_input");
    By filterMapNameField = By.id("ContentDefault_tbFilterFileMappingName"); //filter field
    By btnEditSlnm = By.id("ctl00_ContentDefault_rgridList_ctl00_ctl04_ibtEdit"); //btn edit selenium
    By btnViewSlnm = By.id("ctl00_ContentDefault_rgridList_ctl00_ctl04_ibtDetail"); //btn view
    By btnCancel = By.id("ctl00_ContentDefault_btnViewCancel_input");//btn cancel form
    By btnDeleteSlnm = By.id("ctl00_ContentDefault_rgridList_ctl00_ctl04_ibtDelete");// btn delete

    // -- locator page File Mapping Detail --
    By btnDropdownFieldName = By.id("ctl00_ContentDefault_rwDetail_C_ddlFieldNames");

    public void clickBtnMapping(){
        log.info("Click Menu Mapping");
        click(btnMapping);
    }
    
    public void inputMapCode(String mapCode){
        log.info("Input Map Code: " + mapCode);
        typeWithoutClear(mapCodeField, mapCode);
    }

    public void inputMapName(String mapName){
        log.info("Input Map Name: " + mapName);
        type(mapNameField, mapName);
    }

    public void inputMapDesc(String mapDesc){
        log.info("Input Map Description: " + mapDesc);
        type(mapDescField, mapDesc);
    }

    public void inputPrefix(String prefixName){
        log.info("Input Prefix: " + prefixName);
        type(prefixField, prefixName);
    }

    public void inputPath(String pathLocation){
        log.info("Input Path Location: " + pathLocation);
        type(pathField, pathLocation);
    }

    public void clickDropdownGroupName(){
        log.info("Click Dropdown Group Name");
        click(groupNameDropdown);
    }

    public void cliclOption(){
        log.info("Click Option 'test selenium'");
        click(optionSelenium);
    }

    public void clickBtnNewMap(){
        log.info("Click Button Add New Map");
        click(btnAddNewMap);
    }

    public void selectFieldName(String fieldName) {
        log.info("Select Field Name: " + fieldName);
        selectDropdownByText(FieldNameDropdown, fieldName);
    }

    public void inputColPosition(String colPosition){
        log.info("Input Column Position: " + colPosition);
        type(colPositionField, colPosition);
    }

    public void clickBtnSaveMap(){
        log.info("Click Save Map");
        click(btnSaveMap);
    }

    public void clickCheckboxDelim(){
        log.info("Click Checkbox Using Delimiter");
        click(delimiterCheckbox);
    }

    public void inputDelimType(String delimType){
        log.info("Input Delimiter Type: " + delimType);
        type(delimTypeField, delimType);
    }    

    public void inputMapNameFilter(String filterMapName){
        log.info("Input Filter Map Name: " + filterMapName);
        type(filterMapNameField, filterMapName);
    }

    public void waitVisibleIconEdit(){
        log.info("Wait Icon Edit Visible");
        waitVisible(btnEditSlnm);
    }


    public void clickBtnEdit(){
        log.info("Click Edit Selenium Mapping");
        click(btnEditSlnm);
    }


    public void clickBtnView(){
        log.info("Click View Mapping Detail");
        click(btnViewSlnm);
    }


    public void clickBtnCancel(){
        log.info("Click Cancel Button");
        click(btnCancel);
    }

    public void clickBtnDelete(){
        log.info("Click Delete Mapping");
        click(btnDeleteSlnm);
    }

}
