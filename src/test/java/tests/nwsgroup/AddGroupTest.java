package tests.nwsgroup;

import base.BaseTest;
import org.testng.annotations.Test;

//import com.google.gson.JsonObject;

import pages.LoginPage;
import pages.NGroupPage;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

import utils.JsonDataReader;

public class AddGroupTest extends BaseTest {

    private static final Logger log = LogManager.getLogger(AddGroupTest.class);

    // === Data Reader JSON ===
    protected JsonDataReader jsonReader;

    LoginPage login;
    NGroupPage group;

    @Test
    public void testAddGroup() {

        log.info("=== START Test: testAddGroup ===");

        doLogin();

        // Ambil object Json groupData. without Using @BeforeMethod
        JsonDataReader json = new JsonDataReader("src/test/resources/testdata/groupData.json");
        String groupName = json.getString("groupName");
        String description = json.getString("description");

        group = new NGroupPage(driver);
        log.info("NGroupPage berhasil diinisialisasi.");

        group.goToChildFrame();

        group.hoverNewsletter();

        group.clickGroup();

        group.expandFilter();

        group.clickAddNewRow();

        group.inputGroupName(groupName);

        group.inputDescription(description);

        group.clickActiveStatus();

        group.clickBtnSave();

        group.waitForSeconds(10);

        log.info("=== END Test: testAddGroup ===");
        
    }
}
