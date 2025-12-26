package tests.nwsmapping;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.NMappingPage;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class DeleteMapTest extends BaseTest{

    private static final Logger log = LogManager.getLogger(DeleteMapTest.class);

    LoginPage login;
    NMappingPage mapping;

    @Test
    public void testDeleteMapping(){

        log.info("===== START testDeleteMapping =====");

        // Login
        doLogin();

        mapping = new NMappingPage(driver);

        // Navigasi ke halaman mapping
        mapping.goToChildFrame();
        mapping.hoverNewsletter();
        mapping.clickBtnMapping();

        // Filter mapping
        mapping.expandFilter();

        mapping.inputMapNameFilter("selenium");

        mapping.clickSearch();
        mapping.waitForSeconds(3);

        // Delete action
        mapping.clickBtnDelete();

        mapping.acceptAlert();

        mapping.waitForSeconds(10);

        log.info("===== END testDeleteMapping =====");
        
    }
    
}
