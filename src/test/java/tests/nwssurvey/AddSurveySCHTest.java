package tests.nwssurvey;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.NSurveyPage;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class AddSurveySCHTest extends BaseTest{

    private static final Logger log = LogManager.getLogger(AddSurveySCHTest.class);

    LoginPage login;
    NSurveyPage survey;

    @Test
    public void addTestSurveySchedule(){

        log.info("===== START TEST: Add Survey via Schedule =====");

        doLogin();

        survey = new NSurveyPage(driver);

        survey.goToChildFrame();
        survey.hoverNewsletter();
        survey.clickBtnSurvey();

        log.info("Masuk menu Survey");

        survey.clickBtnCreateNew();
        survey.clickBtnSendCal();
        survey.clickDateDec();
        survey.clickBtnTime();
        survey.clickTime19();

        log.info("Set tanggal & waktu selesai");

        survey.clickCategoty();
        survey.choosCategoryTest();
        survey.inputTempName("test selenium");
        survey.inputTempCode("SLN001");
        survey.inputSubject("Pelanggan yang terhormat - ");

        log.info("Input template name/code/subject selesai");

        survey.clickBtnInserTagSubject();
        survey.chooseTagSub();

        survey.clickTabQE();
        log.info("Pindah ke Tab Question Editor");

        // Question 1
        survey.clickBtnQuesionType();
        survey.chooseYesNo();
        survey.inputQuestionText("1 yes no");
        survey.clickAddQuestion();
        survey.waitForSeconds(2);

        // Question 2
        survey.clickBtnQuesionType();
        survey.chooseYesNoReason();
        survey.inputQuestionText("2 yes no reason");
        survey.clickAddQuestion();
        survey.waitForSeconds(1);

        // Question 3
        survey.clickBtnQuesionType();
        survey.chooseLikert5();
        survey.inputQuestionText("3 likert 1-5");
        survey.clickAddQuestion();
        survey.waitForSeconds(1);

        // Question 4
        survey.clickBtnQuesionType();
        survey.chooseLikert10();
        survey.inputQuestionText("4 likert 1-10");
        survey.clickAddQuestion();
        survey.waitForSeconds(1);

        log.info("Semua question berhasil ditambahkan");

        survey.clickTabTC();
        log.info("Pindah lagi ke Tab Template Configuration");
        survey.waitForSeconds(2);

        survey.clickInsertTagTemplate();
        survey.chooseTagEmailID();

        survey.clickInsertQuestion();
        survey.chooseOptionQuestion(1);
        survey.clickInsertQuestion();
        survey.chooseOptionQuestion(2);
        survey.clickInsertQuestion();
        survey.chooseOptionQuestion(3);
        survey.clickInsertQuestion();
        survey.chooseOptionQuestion(4);

        log.info("Insert Question selesai");

        survey.clickImageption();
        survey.chooseOptionImage("Link");

        survey.uploadAttachment("C:\\Users\\mshadra\\Desktop\\Insertion\\Soulmate-CombinedCredit.jpg");
        log.info("Attachment berhasil diupload");

        survey.waitForSeconds(1);

        survey.clickGroupDropdown();
        survey.clickGroupOption();

        log.info("Group berhasil dipilih");

        survey.clickBtnSave();
        survey.waitForSeconds(10);

        log.info("===== END TEST: Add Survey via Schedule =====");

    }

    
}
