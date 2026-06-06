package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class PIMPage {
    WebDriver driver;

    public PIMPage(WebDriver driver) {
        this.driver = driver;
    }
    //for employee list page
    private By pimMenu = By.xpath("//a[contains(@href,'/pim')]");
    private By employeeName = By.xpath("(//input[@placeholder='Type for hints...'])[1]");
    private By employeeId = By.xpath("//label[normalize-space()='Employee Id']/following::input[1]");
    private By searchBtn = By.xpath("//button[@type='submit']");
    private By resetBtn = By.xpath("//button[@type='reset']");
    private By addEmployeeBtn = By.xpath("//button[normalize-space()='Add']");
    private By recordTable = By.xpath("//div[@role='table']");

    //employee records
    private By EmployeeNames = By.xpath("//div[@class='data']");
    private By noRecordsFound = By.xpath("//span[contains(text(),'No Records Found')]");

    //for employee edit page
    private By SuccessMessage=By.xpath("//*[contains(text(),'Successfully Updated')]");
    private By editIcon = By.xpath("(//button/i[contains(@class,'bi-pencil-fill')])[1]");

    private By deleteIcon = By.xpath("(//button/i[contains(@class,'bi-trash')])[1]");
    private By firstName = By.name("firstName");
    private By saveButton = By.xpath("//button[@type='submit']");
    private By successMessage = By.xpath("//p[text()='Successfully Updated']");
    private By deleteConfirmButton = By.xpath("//button[normalize-space()='Yes, Delete']");
    private By deletedSuccessMessage = By.xpath("//p[text()='Successfully Deleted']");
    private By nextPageButton = By.xpath("//button[@class='oxd-pagination-page-item oxd-pagination-page-item--previous-next']");

    private By pageNumber =
            By.xpath("//button[contains(@class,'oxd-pagination-page-item') and contains(@class,'--active')]");
    public void clickPIM() {
        driver.findElement(pimMenu).click();
    }

    //contact details locators
    private By contactDetailsTab =
            By.xpath("//a[contains(@href,'contactDetails')]");

    private By mobileNumber =
            By.xpath("(//input[contains(@class,'oxd-input')])[11]");

    private By saveContactButton =
            By.xpath("(//button[@type='submit'])[1]");

    private By successToast =
            By.xpath("//*[contains(text(),'Successfully Updated')]");


    //methods for employee list page
    public void enterEmployeeName(String name) {
        driver.findElement(employeeName).sendKeys(name);
    }

    public void enterEmployeeId(String id) {
        driver.findElement(employeeId).sendKeys(id);
    }

    public void clickSearch() {
        driver.findElement(searchBtn).click();
    }

    public void clickReset() {
        driver.findElement(resetBtn).click();
    }

    public void clickAddEmployee() {
        driver.findElement(addEmployeeBtn).click();
    }

    public boolean isEmployeeTableDisplayed() {
        return driver.findElement(recordTable).isDisplayed();
    }

    public boolean isNoRecordsFoundDisplayed() {

        String pageText = driver.findElement(By.tagName("body")).getText();

        return pageText.contains("No Records Found");
    }



    public boolean isEmployeePresent(String employeename) {

        List<WebElement> employees= driver.findElements(EmployeeNames);

        for(WebElement employee : employees)
        {
            if(employee.getText().trim().equalsIgnoreCase(employeename))
            {
                return true;
            }
        }return false;

    }

    public String getEmployeeNameValue()
    {
        return driver.findElement(employeeName).getAttribute("value");
    }

    public boolean isSuccessMesageDisplayed()
    {
        try{
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            WebElement success=wait.until(ExpectedConditions.visibilityOfElementLocated(SuccessMessage));

            return success.isDisplayed();
        }catch(Exception e)
        {
            return false;
        }
    }

    //methods for edit employee page
    public void clickFirstEditIcon() {
        driver.findElement(editIcon).click();
    }

    public void updateFirstName(String name) {
        driver.findElement(firstName).clear();
        driver.findElement(firstName).sendKeys(name);
    }

    public void clickSave() {
        driver.findElement(saveButton).click();
    }

    public boolean isUpdateSuccessDisplayed() {
        return driver.findElement(successMessage).isDisplayed();
    }

    public void clickFirstDeleteIcon() {
        driver.findElement(deleteIcon).click();
    }

    public void confirmDelete() {
        driver.findElement(deleteConfirmButton).click();
    }

    public boolean isDeleteSuccessDisplayed() {
        return driver.findElement(deletedSuccessMessage).isDisplayed();
    }

    public void clickNextPage() {
        driver.findElement(nextPageButton).click();
    }

    public String getCurrentPageNumber() {

        return driver.findElement(pageNumber).getText();
    }

    //contact details
    public void clickContactDetails() {

        driver.findElement(contactDetailsTab).click();
    }

    public void updateMobileNumber(String mobile) {

        WebElement mobileField =
                driver.findElement(mobileNumber);

        mobileField.clear();

        mobileField.sendKeys(mobile);
    }

    public void saveContactDetails() {

        driver.findElement(saveContactButton).click();
    }

    public boolean isContactDetailsUpdated() {

        String pageText = driver.findElement(By.tagName("body")).getText();

        return pageText.contains("Successfully Updated");
    }


}
