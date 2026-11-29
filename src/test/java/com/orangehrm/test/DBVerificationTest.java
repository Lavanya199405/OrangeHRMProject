package com.orangehrm.test;

import com.orangehrm.base.BaseClass;
import com.orangehrm.pages.HomePage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utilies.DBConnection;
import com.orangehrm.utilies.DataProviders;
import com.orangehrm.utilies.ExtentManager;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Map;

public class DBVerificationTest extends BaseClass {

    private LoginPage loginPage;
    private HomePage homePage;

    @BeforeMethod

    public void setupPages(){
        loginPage = new LoginPage(getdriver());
        homePage = new HomePage(getdriver());
    }

    @Test(dataProvider="DBverifyData", dataProviderClass = DataProviders.class)
    public void verifyemployeeNamefromDB(String emp_id, String emp_name){
        ExtentManager.logStep("Login with credentials");
        loginPage.login(prop.getProperty("username"), prop.getProperty("password"));
        ExtentManager.logStep("Click on PIM tab");
        homePage.clickpimtab();
        ExtentManager.logStep("Search for employee"+emp_name);
        homePage.emplyoeesearch(emp_name);
        ExtentManager.logStep("get employee from DB");
        String employee_id =emp_id;

        //Fetch data into map
        Map<String,String> employeeDetails= DBConnection.getEmployeedetails(employee_id);
        String emplfirstname = employeeDetails.get("firstname");
        ExtentManager.logStep("get employee from DB"+emplfirstname);
        String emplmiddlename = employeeDetails.get("empMiddleName");
        String empllastname = employeeDetails.get("empLastName");

        String empfisrtandmiddlename = (emplfirstname+" "+emplmiddlename).trim();
        ExtentManager.logStep("Verify employee fistandmiddlename");
        Assert.assertTrue(homePage.verifyempfirstandMiddlename(empfisrtandmiddlename),"first and middle name are not matching");
        ExtentManager.logStep("Verify employee lastname");
        Assert.assertTrue(homePage.verifyemplastname(empllastname));
        ExtentManager.logStep("DB validation is completed ");


    }

}
