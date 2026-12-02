package com.login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PhoenixLoginAutomation {
    public static void main(String[] args) throws InterruptedException {
        //Launches the browser
        WebDriver wd = new ChromeDriver();
        //navigate to provided URL
        wd.get("http://phoenix.techwithjatin.com/sign-in");
        Thread.sleep(5000);//to avoid the synchronization issue temporarily (5 secs) - HARD WAIT
        //We are explicitly forcing Java to slow down - should not be done using Thread.sleep()

        //Remove pre-filled text from username and password textbox field
        //Locator
        By userNameTextBoxLocator = By.id("username");
        WebElement userNameTextBox = wd.findElement(userNameTextBoxLocator);
        userNameTextBox.clear();
        userNameTextBox.sendKeys("iamsup");

        By passwordTextBoxLocator = By.id("password");
        WebElement passwordTextBox = wd.findElement(passwordTextBoxLocator);
        passwordTextBox.clear();
        passwordTextBox.sendKeys("password");

        By signInButtonLocator = By.xpath("//span[contains(text(),'Sign in')]/../..");
        WebElement signInButton = wd.findElement(signInButtonLocator);
        signInButton.click();
    }
}
