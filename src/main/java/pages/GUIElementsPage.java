package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;

import java.util.List;
import java.util.stream.Collectors;

public class GUIElementsPage {
    WebDriver driver;

     By nameField = By.id("name");
     By emailField = By.id("email");
     By phoneField = By.id("phone");
     By addressField = By.id("textarea");
     By submitButton = By.cssSelector("input[type='submit']");
     By maleRadio = By.id("male");
     By sundayCheckbox = By.id("sunday");
     By mondayCheckbox = By.id("monday");
     By countryDropdown = By.id("country");
     By colorDropdown = By.id("colors");
     By animalList = By.id("animals");
     By datePicker = By.id("datepicker");
     
    public GUIElementsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterName(String name) {
        driver.findElement(nameField).clear();
        driver.findElement(nameField).sendKeys(name);
    }

    public void enterEmail(String email) {
        driver.findElement(emailField).clear();
        driver.findElement(emailField).sendKeys(email);
    }

    public void enterPhone(String phone) {
        driver.findElement(phoneField).clear();
        driver.findElement(phoneField).sendKeys(phone);
    }

    public void enterAddress(String address) {
        driver.findElement(addressField).clear();
        driver.findElement(addressField).sendKeys(address);
    }

    public void clickSubmit() {
        driver.findElement(submitButton).click();
    }

    public void selectMale() {
        driver.findElement(maleRadio).click();
    }

    public boolean isMaleSelected() {
        return driver.findElement(maleRadio).isSelected();
    }

    public void selectSunday() {
        driver.findElement(sundayCheckbox).click();
    }

    public boolean isSundaySelected() {
        return driver.findElement(sundayCheckbox).isSelected();
    }

    public void selectMonday() {
        driver.findElement(mondayCheckbox).click();
    }

    public boolean isMondaySelected() {
        return driver.findElement(mondayCheckbox).isSelected();
    }

    public void selectCountry(String country) {
        new Select(driver.findElement(countryDropdown)).selectByVisibleText(country);
    }

    public String getSelectedCountry() {
        return new Select(driver.findElement(countryDropdown))
                .getFirstSelectedOption().getText();
    }

    public void selectColor(String color) {
        new Select(driver.findElement(colorDropdown)).selectByVisibleText(color);
    }

    public String getSelectedColor() {
        return new Select(driver.findElement(colorDropdown))
                .getFirstSelectedOption().getText();
    }

    public void selectAnimals(String... animals) {
        Select select = new Select(driver.findElement(animalList));
        for (String animal : animals) {
            select.selectByVisibleText(animal);
        }
    }

    public List<String> getSelectedAnimals() {
        return new Select(driver.findElement(animalList))
                .getAllSelectedOptions()
                .stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public void enterDate(String date) {
        WebElement dateField = driver.findElement(datePicker);
        dateField.clear();
        dateField.sendKeys(date);
    }

    public String getEnteredDate() {
        return driver.findElement(datePicker).getAttribute("value");
    }
}
