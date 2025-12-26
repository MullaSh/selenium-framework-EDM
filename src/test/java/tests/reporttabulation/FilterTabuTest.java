package tests.reporttabulation;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.RptTabulationPage;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class FilterTabuTest extends BaseTest{

    private static final Logger log = LogManager.getLogger(FilterTabuTest.class);

    LoginPage login;
    RptTabulationPage tabul;

    @Test
    public void filterTabulation(){

        log.info("=== START Test: Filter Tabulation ===");

        doLogin();

        tabul = new RptTabulationPage(driver);
        log.info("RptTabulationPage berhasil diinisialisasi.");

        tabul.goToChildFrame();

        tabul.hoverReport();

        tabul.clickBtnTabulation();

        tabul.clickBtnTempName();

        tabul.clickOptionTempName();
        tabul.clickSearch();

        tabul.waitForSeconds(3);

        tabul.scrollToBottomPage();

        tabul.scrollHorizontalGrid(500);

        tabul.verifyTempNameMatch();

        tabul.waitForSeconds(10);

        log.info("=== END Test: Filter Tabulation ===");

    }

}
