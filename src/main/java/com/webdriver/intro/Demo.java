package com.webdriver.intro;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {
    public static void main(String[] args){
        //Launch a browser
        WebDriver wd = new ChromeDriver();
        //To navigate to the provided URL
        wd.get("https://www.google.com");
        String pageTitle = wd.getTitle();
        System.out.println(pageTitle);
        String pageSource = wd.getPageSource();
        System.out.println(pageSource);
        String currentURL = wd.getCurrentUrl();
        System.out.println(currentURL);
    }
}
