package tests.loginedm;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;

// import org.apache.logging.log4j.LogManager;
// import org.apache.logging.log4j.Logger;

public class LoginTest extends BaseTest{

    // private static final Logger log = LogManager.getLogger(LoginTest.class);

    LoginPage login;

    @Test
    public void testLogin() {

        doLogin();
        
    }
}
