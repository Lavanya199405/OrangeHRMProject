package com.orangehrm.test;

import com.orangehrm.base.BaseClass;
import com.orangehrm.listeners.testlistener.TestListener;
import com.orangehrm.pages.HomePage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utilies.DataProviders;
import com.orangehrm.utilies.ExtentManager;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestListener.class)
public class LoginPageTest extends BaseClass {

    private HomePage homepage;
    private LoginPage loginpage;

    @BeforeMethod
    public void setupPages(){
        loginpage = new LoginPage(getdriver());
        homepage = new HomePage(getdriver());
    }


    @Test(dataProvider ="validLoginData", dataProviderClass = DataProviders.class)
    public void verifyvalidLoginTest(String username, String password){
        //ExtentManager.startTest("Valid Login Test"); --This has been implemented in TestListener
        ExtentManager.logStep("Navigating to login page by entering username and password");
        loginpage.login(username, password);
        ExtentManager.logStep("Verifying admin tab is visible or not");
        Assert.assertTrue(homepage.isAdmintabVisible(),"Admin tab should be visible after succesful login");
        ExtentManager.logStep("Validation successfull");
        homepage.logout();
        ExtentManager.logStep("Logged out successfully!");
        staticWait(2);
    }

    @Test(dataProvider="invalidLoginData", dataProviderClass = DataProviders.class)
    public void verifyInvalidLogin(String username, String password){
        //ExtentManager.startTest("Invalid Login Test"); --This has been implemented in TestListener
//        ExtentManager.logStep("Navigating to login page by entering username and password");
        loginpage.login(username, password);
        String expectederrorMssg = "Invalid credentials";
        Assert.assertTrue(loginpage.verifyErrorMssg(expectederrorMssg), "test failed: invalid error message");
//        ExtentManager.logStep("Validation successfull");
    }
}
