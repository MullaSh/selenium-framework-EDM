package tests.nwsgroup;

import base.BaseTest;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.NGroupPage;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

import utils.JsonDataReader;

public class EditGroupTest extends BaseTest {

    private static final Logger log = LogManager.getLogger(EditGroupTest.class);

    JsonDataReader groupData;

    LoginPage login;
    NGroupPage group;

    // using before method for setup jsonReader.
    @BeforeMethod
    public void setupTestData(){
        groupData = new JsonDataReader("src/test/resources/testdata/groupData.json");
    }

    @Test
    public void testEditGroup(){

        log.info("=== START Test: testEditGroup ===");

        doLogin();

        //tampung di data json di variable
        String keywordFilter = groupData.getString("filterKeyword");

        group = new NGroupPage(driver);
        log.info("NGroupPage berhasil diinisialisasi.");

        group.goToChildFrame();

        group.hoverNewsletter();

        group.clickGroup();

        group.expandFilter();

        group.inputKeyword(keywordFilter);

        group.clickSearch();

        group.waitForSeconds(3);

        group.clickBtnEdit();

        group.inputGroupName2(" -edit");

        group.clickBtnSave();

        group.waitForSeconds(10);

        log.info("=== END Test: testEditGroup ===");

    }

} 