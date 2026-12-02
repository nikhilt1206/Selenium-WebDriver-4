package com.uiplayground;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class RegistrationFormAutomation {
    public static void main(String[] args) throws InterruptedException {
        WebDriver wd = new ChromeDriver();
        wd.get("http://uiplayground.techwithjatin.com/");
        wd.manage().window().maximize();
        Thread.sleep(5000); //to avoid the synchronization issue temporarily (5 secs) - HARD WAIT

        //Locator
        By firstNameTextBoxLocator = By.xpath("//input[@data-testid='input-first-name']");
        WebElement firstNameTextBox = wd.findElement(firstNameTextBoxLocator);
        firstNameTextBox.sendKeys("Nikhil");

        By lastNameTextBoxLocator = By.xpath("//input[@data-testid='input-last-name']");
        WebElement lastNameTextBox = wd.findElement(lastNameTextBoxLocator);
        lastNameTextBox.sendKeys("Tiwari");

        By emailTextBoxLocator = By.id("email");
        WebElement emailTextBox = wd.findElement(emailTextBoxLocator);
        emailTextBox.sendKeys("nikhilt1220@gmail.com");

        By passwordTextBoxLocator = By.id("password");
        WebElement passwordTextBox = wd.findElement(passwordTextBoxLocator);
        passwordTextBox.sendKeys("Nikhil@1220");

        By phoneNumberTextBoxLocator = By.id("phone");
        WebElement phoneNumberTextBox = wd.findElement(phoneNumberTextBoxLocator);
        phoneNumberTextBox.sendKeys("9675832490");

        By maleRadioButtonLocator = By.xpath("//input[@value='Male']");
        WebElement maleRadioButton = wd.findElement(maleRadioButtonLocator);
        maleRadioButton.click();

        By termsAndConditionsCheckBoxLocator = By.xpath("//input[@type='checkbox']");
        WebElement termsAndConditionsCheckBox = wd.findElement(termsAndConditionsCheckBoxLocator);
        termsAndConditionsCheckBox.click();

        By dateCalendarLocator = By.xpath("//input[@type='date']");
        WebElement dateCalendar = wd.findElement(dateCalendarLocator);
        /*dateCalendar.sendKeys("10");
        dateCalendar.sendKeys("12");
        dateCalendar.sendKeys("1995"); - This will also work*/
        dateCalendar.sendKeys("10121995");

        //Select dropdown - can only be used when we Select Element and inside that select options
        By countrySelectDropDownLocator = By.xpath("//select[@data-testid='input-country']");
        WebElement countrySelectDropDown = wd.findElement(countrySelectDropDownLocator);
        Select select = new Select(countrySelectDropDown);
        select.selectByVisibleText("UAE");
        select.selectByIndex(10); //starts from 0 (10-France)
        select.selectByValue("Australia");

        By registerButtonLocator = By.id("btn-register");
        WebElement registerButton = wd.findElement(registerButtonLocator);
        registerButton.click();

        By registrationMessageLocator = By.xpath("//div[@data-testid='registration-success']/div[2]");
        WebElement registrationMessage = wd.findElement(registrationMessageLocator);
        System.out.println(registrationMessage.getText());

        By welcomeMessageLocator = By.xpath("//div[@data-testid='registration-success']/div[3]");
        WebElement welcomeMessage = wd.findElement(welcomeMessageLocator);
        System.out.println(welcomeMessage.getText());
    }
}
