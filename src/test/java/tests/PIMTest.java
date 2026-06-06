package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.PIMPage;
import utils.ScreenshotUtil;

public class PIMTest extends BaseTest {

    PIMPage pimPage;

    @BeforeMethod
    public void navigateToPIM()
    {
        pimPage = new PIMPage(driver);
        pimPage.clickPIM();
    }

    @Test(priority=1)
    public void verifyEmployeeListPageLoads()
    {
        Assert.assertTrue(pimPage.isEmployeeTableDisplayed());
    }

    @Test(priority = 2)
    public void searchEmployeeByValidName()
    {
        pimPage.enterEmployeeName("Charles");
        pimPage.clickSearch();

        Assert.assertTrue(pimPage.isEmployeeTableDisplayed());

//       Assert.assertTrue(pimPage.isEmployeePresent("Charles"),"Employee not found");
    }

    @Test(priority = 3)
    public void verifyEmployeeId()
    {
        pimPage.enterEmployeeId("01");
        pimPage.clickSearch();

        Assert.assertTrue(pimPage.isEmployeeTableDisplayed());
    }

    @Test(priority = 4)
    public void searchEmployeeWithInvalidName() {

        pimPage.enterEmployeeName("qwtxk");
        pimPage.clickSearch();

        Assert.assertTrue(pimPage.isNoRecordsFoundDisplayed(),"No record found not displayed");
    }

    @Test(priority = 5)
    public void searchEmployeeWithInvalidId()
    {
        pimPage.enterEmployeeId("0125");
        pimPage.clickSearch();

        Assert.assertTrue(pimPage.isNoRecordsFoundDisplayed(),"No Record found is not displayed");
    }

    @Test(priority = 6)
    public void verifyResetButton()
    {
        pimPage.enterEmployeeName("Abhishek");

        Assert.assertEquals(pimPage.getEmployeeNameValue(),"Abhishek","Employee name incorrect");
        pimPage.clickReset();

        Assert.assertTrue(pimPage.getEmployeeNameValue().isEmpty(),"Employee name feild not clear");
    }

    @Test(priority= 7)
    public void verifyAddEmployeeButton()
    {
        pimPage.clickAddEmployee();

        String curretnUrl = driver.getCurrentUrl();
        Assert.assertTrue(curretnUrl.contains("addEmployee"));
    }

@Test(priority = 8)
public void verifyEditEmployee() {

    pimPage.enterEmployeeName("Charles");
    pimPage.clickSearch();

    pimPage.clickFirstEditIcon();

    pimPage.updateFirstName("CharlesUpdated");

    pimPage.clickSave();

    Assert.assertTrue(
            pimPage.isUpdateSuccessDisplayed(),
            "Employee update failed"
    );
}

    @Test(priority = 9)
    public void verifyDeleteEmployee() {

        pimPage.enterEmployeeName("ram");
        pimPage.clickSearch();

        pimPage.clickFirstDeleteIcon();

        pimPage.confirmDelete();

        Assert.assertTrue(
                pimPage.isDeleteSuccessDisplayed(),
                "Employee delete failed"
        );
    }

    @Test(priority = 10)
    public void verifyContactDetailsUpdate() {

        try {
            pimPage.enterEmployeeName("Paul");
            pimPage.clickSearch();

            pimPage.clickFirstEditIcon();

            pimPage.clickContactDetails();

            pimPage.updateMobileNumber("9876543210");

            pimPage.saveContactDetails();

            Assert.assertTrue(
                    pimPage.isContactDetailsUpdated(),
                    "Contact details update failed"
            );
        }catch(Exception e)
        {
            ScreenshotUtil.captureScreenshot(
                    driver,
                    "verifyContactDetailsUpdate");

            throw e;
        }
    }





}
