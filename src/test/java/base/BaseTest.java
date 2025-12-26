package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.google.gson.JsonObject;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import pages.LoginPage;
import utils.JsonDataReader;

public class BaseTest {

    protected WebDriver driver;
    protected String browser = "chrome"; // ganti ke "edge" kalau mau pake browser edge

    // === Logger Log4j2 ===
    protected static final Logger log = LogManager.getLogger(BaseTest.class);

    // === Data Reader JSON ===
    protected JsonDataReader jsonReader;

    @BeforeClass
    public void setup() {
        log.info("Initializing browser: {}", browser);

        switch (browser.toLowerCase()) {
            case "edge":
                driver = new EdgeDriver();
                break;
            case "chrome":
            default:
                driver = new ChromeDriver();
                break;
        }

        driver.manage().window().maximize();
        log.info("Browser window maximized");
        log.info("=== Browser started ===");

        // Initialize JSON Reader
        jsonReader = new JsonDataReader("src/test/resources/testData/loginData.json");
        log.info("JSON Data Reader initialized");
    }

    @AfterClass
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
        log.info("=== Browser closed ===");
    }

    public void doLogin() {

        log.info("Navigating to login page");
        driver.get("https://dev.profescipta.co.id/EDMEmailSurvey/Index.html");

        LoginPage login = new LoginPage(driver);
        log.info("Starting login process");

        login.goToMainFrame();

        // Ambil object User1
        JsonObject user2 = jsonReader.getObject("User1");

        String username = user2.get("username").getAsString();
        String password = user2.get("password").getAsString();

        log.info("Using login credentials from JSON (User1)");

        login.enterUsername(username);
        login.enterPassword(password);
        login.clickButtonLogin();

        login.waitForSeconds(10);
        log.info("Login Completed");

    }

}
