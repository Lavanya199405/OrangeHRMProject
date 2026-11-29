package com.orangehrm.pages;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    private ActionDriver actionDriver;

    private By adminTab = By.xpath("//span[text()='Admin']");
    private By userIdBttn = By.className("oxd-userdropdown-tab");
    private By logoutBttn = By.xpath("//a[text()='Logout']");
    private By orangeHrmLogo = By.xpath("//div[@class='oxd-brand-banner']//img");
    private By pimTab = By.xpath("//span[text()='PIM']");
    private By employeesearch = By.xpath("//label[text()='Employee Name']/parent::div/following-sibling::div/div/div/input");
    private By searchbox = By.xpath("//button[text()=' Search ']");
    private By emplyeelfistandmiddleName=By.xpath("//div[@class='oxd-table-card']/div/div[3]");
    private By employeelastNmae = By.xpath("//div[@class='oxd-table-card']/div/div[4]");

    public HomePage(WebDriver driver) {
        //actionDriver = new ActionDriver(driver);
        this.actionDriver = BaseClass.getActionDriver();
    }

    //Method to verify if admin tab is visible
    public boolean isAdmintabVisible() {
        return actionDriver.isDisplayed(adminTab);
    }

    public boolean verifyOrangeHrmLogo() {
        return actionDriver.isDisplayed(orangeHrmLogo);
    }

    //Method to navigate to PIM tab
    public void clickpimtab(){
        actionDriver.click(pimTab);
    }

    public void emplyoeesearch(String value){
        actionDriver.enterText(employeesearch,value);
        actionDriver.click(searchbox);
        actionDriver.scrollToElement(emplyeelfistandmiddleName);
    }

    public boolean verifyempfirstandMiddlename(String employeefirstandmiddlenameDB){
        return actionDriver.compareText(emplyeelfistandmiddleName, employeefirstandmiddlenameDB);
    }

    public boolean verifyemplastname(String employeelastnameDB){
        return actionDriver.compareText(employeelastNmae, employeelastnameDB);
    }

    //Method to perform logout operation
    public void logout() {
        actionDriver.click(userIdBttn);
        actionDriver.click(logoutBttn);
    }


}
