package tests.nwsgroup;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.NGroupPage;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

public class DeleteGroupTest extends BaseTest {

    private static final Logger log = LogManager.getLogger(DeleteGroupTest.class);

    LoginPage login;
    NGroupPage group;

    @Test
    public void testDeleteGroup() {

        log.info("=== START Test: testDeleteGroup ===");

        doLogin();

        group = new NGroupPage(driver);
        log.info("NGroupPage berhasil diinisialisasi.");

        group.goToChildFrame();

        group.hoverNewsletter();

        group.clickGroup();

        group.expandFilter();

        group.inputKeyword("selenium");

        group.clickSearch();

        group.waitForSeconds(3);

        group.clickBtnDelete();

        group.acceptAlert();

        group.acceptAlert();

        group.waitForSeconds(10);

        log.info("=== END Test: testDeleteGroup ===");

    }
}
