package tests.nwsmapping;

import base.BaseTest;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.NMappingPage;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

// import json data reader
import utils.JsonDataReader;

public class AddMapTest extends BaseTest {

    private static final Logger log = LogManager.getLogger(AddMapTest.class);

    LoginPage login;
    NMappingPage mapping;

    // === Data Reader JSON ===
    JsonDataReader mappingData;

    @BeforeMethod
    public void setupTestData(){
        mappingData = new JsonDataReader("src/test/resources/testdata/mappingData.json");
    }

    @Test
    public void testAddMapping() {

        log.info("=== START Test: testAddMapping ===");

        doLogin();

        // Ambil object Json groupData. without Using @BeforeMethod        
        String mapCode = mappingData.getString("code");
        String mapName = mappingData.getString("name");
        String mapDesc = mappingData.getString("desc");
        String mapPrefix = mappingData.getString("prefix");
        String mapPath = mappingData.getString("path");

        mapping = new NMappingPage(driver);
        log.info("NMappingPage berhasil diinisialisasi.");

        mapping.goToChildFrame();

        mapping.hoverNewsletter();

        mapping.clickBtnMapping();

        mapping.expandFilter();

        mapping.clickAddNewRow();

        mapping.waitForSeconds(2);

        mapping.inputMapCode(mapCode);

        mapping.inputMapName(mapName);

        mapping.inputMapDesc(mapDesc);

        mapping.inputPrefix(mapPrefix);

        mapping.inputPath(mapPath);

        mapping.clickDropdownGroupName();

        mapping.cliclOption();

        mapping.clickBtnNewMap();
        log.info("Input Mapping Subs Name");

        mapping.selectFieldName("SUBSCRIBER NAME");

        mapping.inputColPosition("1");

        mapping.clickBtnSaveMap();

        mapping.clickBtnNewMap();
        log.info("Input Mapping Email Address");

        mapping.selectFieldName("EMAIL ADDRESS");

        mapping.inputColPosition("2");

        mapping.clickCheckboxDelim();

        mapping.inputDelimType(";");

        mapping.clickBtnSaveMap();

        mapping.clickBtnNewMap();
        log.info("Input Mapping Param10");

        mapping.selectFieldName("PARAMETER 10");

        mapping.inputColPosition("3");

        mapping.clickBtnSaveMap();

        mapping.clickBtnSave();

        mapping.acceptAlert();

        mapping.waitForSeconds(10);

        log.info("=== END Test: testAddMapping ===");
        
    }
}
