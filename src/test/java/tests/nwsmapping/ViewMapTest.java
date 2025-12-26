package tests.nwsmapping;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.NMappingPage;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ViewMapTest extends BaseTest{

    private static final Logger log = LogManager.getLogger(ViewMapTest.class);

    LoginPage login;
    NMappingPage mapping;

     @Test
    public void testViewMapping(){

        log.info("===== START Test View Mapping =====");

        doLogin();

        mapping = new NMappingPage(driver);

        mapping.goToChildFrame();

        mapping.hoverNewsletter();

        mapping.clickBtnMapping();

        mapping.expandFilter();

        mapping.inputMapNameFilter("selenium");

        mapping.clickSearch();

        mapping.waitForSeconds(3);

        mapping.clickBtnView();

        mapping.waitForSeconds(5);

        mapping.clickBtnCancel();

        mapping.waitForSeconds(10);

        log.info("===== END Test View Mapping =====");

    }
    
}
