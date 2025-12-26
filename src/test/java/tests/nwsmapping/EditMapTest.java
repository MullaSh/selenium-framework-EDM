package tests.nwsmapping;

import base.BaseTest;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.testng.annotations.Test;
import pages.LoginPage;
import pages.NMappingPage;

public class EditMapTest extends BaseTest{

    private static final Logger log = LogManager.getLogger(EditMapTest.class);
    
    LoginPage login;
    NMappingPage mapping;

    @Test
    public void testEditMapping(){

        log.info("=== START Test Edit Mapping ===");

        doLogin();

        mapping = new NMappingPage(driver);

        mapping.goToChildFrame();

        mapping.hoverNewsletter();

        mapping.clickBtnMapping();

        mapping.expandFilter();

        mapping.inputMapNameFilter("selenium");

        mapping.clickSearch();

        mapping.waitForSeconds(3);

        mapping.clickBtnEdit();

        mapping.inputMapCode(" -edit");

        mapping.clickBtnSave();

        mapping.acceptAlert();
        
        mapping.waitForSeconds(10);

        log.info("=== END Test Edit Mapping ===");
        
    }

}
