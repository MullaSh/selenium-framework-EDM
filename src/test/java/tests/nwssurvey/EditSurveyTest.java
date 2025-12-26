package tests.nwssurvey;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.NSurveyPage;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class EditSurveyTest extends BaseTest{

    private static final Logger log = LogManager.getLogger(EditSurveyTest.class);

    LoginPage login;
    NSurveyPage survey;

    @Test
    public void testEditSurvey(){

        log.info("===== START TEST: Edit Survey Template =====");

        doLogin();

        survey = new NSurveyPage(driver);
        log.info("Page object NSurveyPage created");

        survey.goToChildFrame();

        survey.hoverNewsletter();

        survey.clickBtnSurvey();

        survey.clickBtnEdit();

        survey.inputTempName("test selenium edit");

        survey.clickBtnSave();

        log.info("===== END TEST: Edit Survey Template =====");

    }
    
}
