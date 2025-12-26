package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

public class NSurveyPage extends BasePage{

    private static final Logger log = LogManager.getLogger(NSurveyPage.class);

    public NSurveyPage(WebDriver driver){
        super(driver);
    }

    //locator
    By btnSurvey = By.id("ucMenu1_Li14");
    By btnCreateNew = By.id("ctl00_ContentDefault_btnAddNew_input");
    By btnUseSchedule = By.id("ContentDefault_rbUseSchedule");
    By btnUseShare = By.id("ContentDefault_rbSharedFolder");
    By btnSendDateCal = By.id("ctl00_ContentDefault_dpSendDate_popupButton");
    By date10dec = By.xpath("//td[@title='Wednesday, December 10, 2025']/a");
    By btnSendDateTime = By.id("ctl00_ContentDefault_tpSendDate_timePopupLink");
    By time19 = By.xpath("//a[normalize-space()='19:00']");

    // --Tab Menu--
    //By tabTemplateConfig = By.xpath("//span[@class='rtsTxt' and contains(text(),'Template Configuration')]");
    By tabTemplateConfig = By.xpath("//span[normalize-space()='Template Configuration']");
    //By tabQuestionEditor = By.xpath("//span[@class='rtsTxt' and normalize-space()='Question Editor']");
    By tabQuestionEditor = By.xpath("//span[(text()='Question Editor')]");

    By btnDropdownCategory = By.id("ctl00_ContentDefault_cbSurveyCategory_Input");
    By categoryTest = By.id("survey-item-24");

    By tempNameField = By.id("ctl00_ContentDefault_tbTemplateName");
    By tempCodeField = By.id("ctl00_ContentDefault_tbTemplateCode");
    By emailSubjField = By.id("ContentDefault_tbEmailSubject");

    By btnInsertTagSubject = By.id("ctl00_ContentDefault_btnInsertEmailSubject");
    //By tagSubsName = By.xpath("//span[(text() = 'Subscriber Name' or . = 'Subscriber Name')]");
    By tagSubsName = By.xpath("//span[(text()='Subscriber Name')]");

    // -- Insert tag message template --
    By insertTagTemplate = By.xpath("//a[@title='Insert Tag']//span[@class='ddlTag']");
    By tagEmailID = By.xpath("//td[contains(text(),'Email ID')]");

    // -- tab Question Editor --
    By btnDropQuestionType = By.id("ctl00_ContentDefault_cbQuestionType_Input");
    //By typeYesNo = By.xpath("//li[(text() = 'Yes/No' or . = 'Yes/No')]"); // dari katalon
    By typeYesNo = By.xpath("//li[text()='Yes/No']"); // v1 
    //By typeYesNo = By.xpath("//li[contains(text(),'Yes/No')]"); // v2
    //By typeYesNo = By.xpath("//li[normalize-space()='Yes/No']"); // rekomen
    By typeYesNoReason = By.xpath("//li[text()='Yes/No With Reason']");
    By typeLikert5 = By.xpath("//li[contains(text(),'Likert Scale (1-5)')]");
    By typeLikert10 = By.xpath("//li[normalize-space()='Likert Scale (1-10)']");
    By typeMC = By.xpath("//li[contains(text(),'Multiple Choice (A-D)')]");

    By questionTextArea = By.id("ctl00_ContentDefault_tbQuestionText");
    By btnAddQuestion = By.id("ctl00_ContentDefault_btnAddQuestion_input");

    By frameTemplateMessage = By.xpath("//iframe[@id='ctl00_ContentDefault_edtMessageTemplate_contentIframe']");

    //-- insert question option --
    By insertOptionTemplate = By.xpath("//a[@title='Insert Question']//span[@class='ddlTemplateQuestion']");
    By option1 = By.xpath("//td[contains(text(),'1. 1 yes no')]");
    By option2 = By.xpath("//td[contains(text(),'2. 2 yes no reason')]");
    By option3 = By.xpath("//td[contains(text(),'3. 3 likert 1-5')]");
    By option4 = By.xpath("//td[contains(text(),'4. 4 likert 1-10')]");

    // --image option--
    By btnDropImageOption = By.id("ctl00_ContentDefault_cbImageOption_Input");
    By optionLink = By.xpath("//li[contains(text(),'Image Use Link for Email')]");
    By optionEmbed = By.xpath("//li[contains(text(),'Embed Image to Email')]");

    By btnAddAttachment = By.id("ctl00_ContentDefault_uplSupportAttachmentfile0");
    By attachmentGrid = By.id("ctl00_ContentDefault_grdSupportAttachment_ctl00");

    By groupNameDropdown = By.id("ctl00_ContentDefault_cbGroupName");
    // get group name by text
    By slnmGroup = By.xpath("//ul[contains(@class,'rcbList')]//li[normalize-space()='test selenium']//input[@type='checkbox']");
    By groupArrow = By.id("ctl00_ContentDefault_cbGroupName_Arrow");

    By btnEditSlnm = By.id("ctl00_ContentDefault_grdMailSurveyTemplate_ctl00_ctl04_btnEdit");
    By btnDeleteSlnm = By.id("ctl00_ContentDefault_grdMailSurveyTemplate_ctl00_ctl04_btnDelete");

    public void clickBtnSurvey(){
        log.info("Click survey button");
        click(btnSurvey);
    }

    public void clickBtnCreateNew(){
        log.info("Click Create New Survey");
        click(btnCreateNew);
    }


    public void clickUseSchedule(){
        log.info("Click Use Schedule");
        click(btnUseSchedule);
    }


    public void clickUseShare(){
        log.info("Click Use Share Folder");
        click(btnUseShare);
    }

    public void clickCategoty(){
        log.info("Open Category Dropdown");
        click(btnDropdownCategory);
    }

    public void choosCategoryTest(){
        log.info("Choose Category Test");
        click(categoryTest);
    }

    public void inputTempName(String tempName){
        log.info("Input Template Name: " + tempName);
        type(tempNameField, tempName);
    }

    public void inputTempCode(String tempCode){
        log.info("Input Template Code: " + tempCode);
        type(tempCodeField, tempCode);
    }

        public void inputSubject(String subject){
        log.info("Input Email Subject: " + subject);
        type(emailSubjField, subject);
    }


    public void clickBtnInserTagSubject(){
        log.info("Click Insert Tag Subject");
        click(btnInsertTagSubject);
    }


    public void chooseTagSub(){
        log.info("Choose Tag Subscriber Name");
        click(tagSubsName);
    }


    public void clickInsertTagTemplate(){
        log.info("Open Insert Tag Template");
        click(insertTagTemplate);
    }

    public void chooseTagEmailID(){
        log.info("Choose Tag Email ID");
        click(tagEmailID);
    }

    public void clickTabTC(){
        log.info("Click Tab Template Configuration");
        click(tabTemplateConfig);
    }

    public void clickTabQE(){
        log.info("Click Tab Question Editor");
        click(tabQuestionEditor);
    }

    public void clickBtnQuesionType(){
        log.info("Open Question Type Dropdown");
        click(btnDropQuestionType);
    }

    public void chooseYesNo(){
        log.info("Choose Question Type: Yes/No");
        click(typeYesNo);
    }


    public void chooseYesNoReason(){
        log.info("Choose Question Type: Yes/No with Reason");
        click(typeYesNoReason);
    }


    public void chooseLikert5(){
        log.info("Choose Question Type: Likert Scale 1-5");
        click(typeLikert5);
    }


    public void chooseLikert10(){
        log.info("Choose Question Type: Likert Scale 1-10");
        click(typeLikert10);
    }

    public void chooseMC(){
        log.info("Choose Question Type: Multiple Choice");
        click(typeMC);
    }

    public void inputQuestionText(String questionText){
        log.info("Input Question Text: " + questionText);
        type(questionTextArea, questionText);
    }

    public void clickAddQuestion(){
        log.info("Click Add Question");
        click(btnAddQuestion);
    }

    // public void goToMessageBodyFrame(){
    //     switchToFrame(frameTemplateMessage);
    // }

    public void setMessageBody(String text){
        log.info("Set Message Body");
        // masuk iframe dulu
        switchToFrame(frameTemplateMessage);
        // set text dengan JS
        executeJS("document.body.innerHTML = arguments[0];", text);
        // balik lagi ke default
        switchToDefault();
        waitForSeconds(3);
    }

    public void clickInsertQuestion(){
        log.info("Open Insert Question Template");
        click(insertOptionTemplate);
    }

    // -- get Question Option based on number --
    public void chooseOptionQuestion(int number){
        log.info("Choose Question Option number: " + number);
        By dynamicOption = By.xpath("//td[contains(text(),'" + number + ".')]");
        click(dynamicOption);
    }

    public void clickImageption(){
        log.info("Open Image Option Dropdown");
        click(btnDropImageOption);
    }

    public void chooseOptionImage(String text){
        By dynamicOption = By.xpath("//li[contains(normalize-space(),'" + text + "')]");
        click(dynamicOption);
    }

    public void uploadAttachment(String filePath){
        driver.findElement(btnAddAttachment).sendKeys(filePath);
    }

    // public void verifyGridAttachment(String text){
    //     verifyPresent(attachmentGrid);
    //     String name = getText(attachmentGrid);
        
    // }

    public void clickGroupDropdown(){
        log.info("Open group drowdown");
        waitClickable(groupNameDropdown);
        click(groupNameDropdown);
    }

    public void clickGroupOption(){
        log.info("click option seleniun");
        waitClickable(slnmGroup);
        click(slnmGroup);
        click(groupArrow);
    }

    public void clickBtnEdit(){
        log.info("Click icon Edit");
        click(btnEditSlnm);
    }

    public void clickBtnDelete(){
        log.info("Click icon Delete");
        click(btnDeleteSlnm);
    }

    public void clickBtnSendCal(){
        log.info("Click calendar button");
        click(btnSendDateCal);
    }

    public void clickDateDec(){
        log.info("Click date");
        click(date10dec);
    }

    public void clickBtnTime(){
        log.info("Click time");
        click(btnSendDateTime);
    }

    public void clickTime19(){
        log.info("Choose hour 19:00");
        click(time19);
    }

}
