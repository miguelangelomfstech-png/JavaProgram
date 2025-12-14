package com.automation.tests;

import com.automation.pages.TestPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.File;

public class TestPageTests extends BaseTest {

    private TestPage testPage;

    @BeforeMethod
    public void navigateToTestPage() {
        // Load the local HTML file
        String filePath = new File("src/test/resources/testpage.html").getAbsolutePath();
        driver.get("file:///" + filePath);
        testPage = new TestPage(driver);
    }

    @Test(description = "Verify form submission functionality")
    public void testFormSubmission() {
        testPage.enterUsername("TestUser");
        testPage.clickSubmit();
        Assert.assertEquals(testPage.getSubmitMessage(), "Submitted!", "Submit message mismatch");
    }

    @Test(description = "Verify interactions with diverse elements (Checkbox, Radio, Table)")
    public void testElementState() {
        // Checkbox interaction
        testPage.toggleTermsCheckbox();
        Assert.assertTrue(testPage.isTermsSelected(), "Checkbox should be selected");

        // Radio button interaction
        testPage.selectGenderMale();
        Assert.assertTrue(testPage.isMaleSelected(), "Male radio button should be selected");

        // Table verification
        Assert.assertTrue(testPage.getRowCount() > 1, "Table should have data rows");
    }

    @Test(description = "Verify dropdown selection")
    public void testDropdownSelection() {
        testPage.selectCountry("Canada");
        Assert.assertEquals(testPage.getSelectedCountry(), "CA", "Country value mismatch");
    }
}
