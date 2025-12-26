package tests.nwssurvey;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.NSurveyPage;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class DeleteSurveyTest extends BaseTest{

    private static final Logger log = LogManager.getLogger(DeleteSurveyTest.class);
    
    LoginPage login;
    NSurveyPage survey;

    @Test
    public void testDeleteSurvey(){

        log.info("===== START TEST: Delete Survey Template =====");

        doLogin();

        survey = new NSurveyPage(driver);
        log.info("NSurveyPage initialized");

        survey.goToChildFrame();

        survey.hoverNewsletter();

        survey.clickBtnSurvey();

        survey.clickBtnDelete();

        survey.acceptAlert();

        survey.waitForSeconds(7);

        log.info("===== END TEST: Delete Survey Template =====");

    }

}
