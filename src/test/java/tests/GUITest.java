package tests;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import pages.GUIElementsPage;
import utils.DriverFactory;
import utils.ExtentManager;

public class GUITest {
    WebDriver driver;
    ExtentReports extent;
    ExtentTest test;
    GUIElementsPage guiPage;

    @BeforeSuite
    public void startReport() {
        extent = ExtentManager.getInstance();
    }

    @BeforeClass
    public void setUp() {
        driver = DriverFactory.getDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        guiPage = new GUIElementsPage(driver);
    }

    @Test(priority = 1)
    public void testFormFill() {
        test = extent.createTest("Form Fill Test");

        guiPage.enterName("John");
        guiPage.enterEmail("john@test.com");
        guiPage.enterPhone("5555555555");
        guiPage.enterAddress("Pune, India");
        guiPage.clickSubmit();

        test.pass("Form filled and submitted successfully");

        String title = driver.getTitle();
        Assert.assertTrue(title.contains("Automation"));
    }

    @Test(priority = 2)
    public void testRadioButtons() {
        test = extent.createTest("Radio Button Test");

        guiPage.selectMale();
        Assert.assertTrue(guiPage.isMaleSelected());
        test.pass("Male radio button selected");
    }
    
    @Test(priority = 3)
    public void testCheckboxes() {
        test = extent.createTest("Checkbox Test");

        guiPage.selectSunday();
        Assert.assertTrue(guiPage.isSundaySelected());
        test.pass("Sunday checkbox selected");

        guiPage.selectMonday();
        Assert.assertTrue(guiPage.isMondaySelected());
        test.pass("Monday checkbox selected");
    }
    
    @Test(priority = 4)
    public void testDropdown() {
        test = extent.createTest("Dropdown Test");

        guiPage.selectCountry("India");
        String selected = guiPage.getSelectedCountry();

        Assert.assertEquals(selected, "India");
        test.pass("Dropdown country selected: " + selected);
    }
    
    @Test(priority = 5)
    public void testColorsDropdown() {
        test = extent.createTest("Colors Dropdown Test");

        guiPage.selectColor("Blue");
        String selectedColor = guiPage.getSelectedColor();

        Assert.assertEquals(selectedColor, "Blue");
        test.pass("Color selected: " + selectedColor);
    }
    
    @Test(priority = 6)
    public void testSortedList() {
        test = extent.createTest("Sorted List Test");

        guiPage.selectAnimals("Cat", "Dog");
        List<String> selectedAnimals = guiPage.getSelectedAnimals();

        Assert.assertTrue(selectedAnimals.contains("Cat"));
        Assert.assertTrue(selectedAnimals.contains("Dog"));

        test.pass("Sorted list selected animals: " + selectedAnimals);
    }
    
    @Test(priority = 7)
    public void testDatePicker() {
        test = extent.createTest("Date Picker Test");

        String testDate = "09/01/2025";
        guiPage.enterDate(testDate);

        String enteredDate = guiPage.getEnteredDate();
        Assert.assertEquals(enteredDate, testDate);

        test.pass("Date picker entered successfully: " + enteredDate);
    }

    @AfterClass
    public void tearDown() {
        DriverFactory.quitDriver();
    }

    @AfterSuite
    public void endReport() {
        extent.flush();
    }
}
