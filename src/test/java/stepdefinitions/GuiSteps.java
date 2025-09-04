package stepdefinitions;

import org.openqa.selenium.WebDriver;
import pages.GUIElementsPage;
import utils.DriverFactory;
import utils.ScreenshotUtils;

import java.util.List;

import static org.testng.Assert.*;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class GuiSteps {

    WebDriver driver;
    GUIElementsPage guiPage;

    @Given("User opens the application")
    public void user_opens_the_application() {
        driver = DriverFactory.getDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        guiPage = new GUIElementsPage(driver);
    }

    @When("User enters name {string}")
    public void user_enters_name(String name) {
        guiPage.enterName(name);
    }

    @When("User enters email {string}")
    public void user_enters_email(String email) {
        guiPage.enterEmail(email);
    }

    @When("User enters phone {string}")
    public void user_enters_phone(String phone) {
        guiPage.enterPhone(phone);
    }

    @When("User enters address {string}")
    public void user_enters_address(String address) {
        guiPage.enterAddress(address);
    }

    @When("User submits the form")
    public void user_submits_the_form() {
        guiPage.clickSubmit();
    }

    @Then("Page title should contain {string}")
    public void page_title_should_contain(String keyword) {
        try {
            assertTrue(driver.getTitle().contains(keyword));
            ScreenshotUtils.takeScreenshot(driver, "FormTest_Pass");
        } catch (AssertionError e) {
            ScreenshotUtils.takeScreenshot(driver, "FormTest_Fail");
            throw e;
        }
        DriverFactory.quitDriver();
    }

    @When("User selects Male radio button")
    public void user_selects_male_radio_button() {
        guiPage.selectMale();
    }

    @Then("Male radio button should be selected")
    public void male_radio_button_should_be_selected() {
        try {
            assertTrue(guiPage.isMaleSelected());
            ScreenshotUtils.takeScreenshot(driver, "RadioButtonTest_Pass");
        } catch (AssertionError e) {
            ScreenshotUtils.takeScreenshot(driver, "RadioButtonTest_Fail");
            throw e;
        }
        DriverFactory.quitDriver();
    }

    @When("User selects Sunday and Monday checkboxes")
    public void user_selects_sunday_and_monday_checkboxes() {
        guiPage.selectSunday();
        guiPage.selectMonday();
    }

    @Then("Sunday and Monday should be selected")
    public void sunday_and_monday_should_be_selected() {
        try {
            assertTrue(guiPage.isSundaySelected());
            assertTrue(guiPage.isMondaySelected());
            ScreenshotUtils.takeScreenshot(driver, "CheckboxTest_Pass");
        } catch (AssertionError e) {
            ScreenshotUtils.takeScreenshot(driver, "CheckboxTest_Fail");
            throw e;
        }
        DriverFactory.quitDriver();
    }

    @When("User selects country {string}")
    public void user_selects_country(String country) {
        guiPage.selectCountry(country);
    }

    @Then("Selected country should be {string}")
    public void selected_country_should_be(String expected) {
        String actual = guiPage.getSelectedCountry();
        try {
            assertEquals(actual, expected);
            ScreenshotUtils.takeScreenshot(driver, "CountryTest_Pass");
        } catch (AssertionError e) {
            ScreenshotUtils.takeScreenshot(driver, "CountryTest_Fail");
            throw e;
        }
        DriverFactory.quitDriver();
    }

    @When("User selects color {string}")
    public void user_selects_color(String color) {
        guiPage.selectColor(color);
    }

    @Then("Selected color should be {string}")
    public void selected_color_should_be(String expected) {
        String actual = guiPage.getSelectedColor();
        try {
            assertEquals(actual, expected);
            ScreenshotUtils.takeScreenshot(driver, "ColorTest_Pass");
        } catch (AssertionError e) {
            ScreenshotUtils.takeScreenshot(driver, "ColorTest_Fail");
            throw e;
        }
        DriverFactory.quitDriver();
    }

    @When("User selects animals {string} and {string}")
    public void user_selects_animals_and(String a1, String a2) {
        guiPage.selectAnimals(a1, a2);
    }

    @Then("Selected animals should include {string} and {string}")
    public void selected_animals_should_include_and(String a1, String a2) {
        List<String> selected = guiPage.getSelectedAnimals();
        try {
            assertTrue(selected.contains(a1));
            assertTrue(selected.contains(a2));
            ScreenshotUtils.takeScreenshot(driver, "AnimalsTest_Pass");
        } catch (AssertionError e) {
            ScreenshotUtils.takeScreenshot(driver, "AnimalsTest_Fail");
            throw e;
        }
        DriverFactory.quitDriver();
    }

    @When("User enters date {string}")
    public void user_enters_date(String date) {
        guiPage.enterDate(date);
    }

    @Then("Date field should have {string}")
    public void date_field_should_have(String expected) {
        String actual = guiPage.getEnteredDate();
        try {
            assertEquals(actual, expected);
            ScreenshotUtils.takeScreenshot(driver, "DateTest_Pass");
        } catch (AssertionError e) {
            ScreenshotUtils.takeScreenshot(driver, "DateTest_Fail");
            throw e;
        }
        DriverFactory.quitDriver();
    }
}
