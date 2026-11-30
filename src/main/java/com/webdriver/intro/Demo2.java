package com.webdriver.intro;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo2 {
    public static void main(String[] args){
        WebDriver wd = new ChromeDriver();
        wd.get("https://www.google.com");
        System.out.println(wd.getCurrentUrl());
        wd.get("https://www.linkedin.com");
        System.out.println(wd.getCurrentUrl());
        wd.get("https://www.facebook.com");
        System.out.println(wd.getCurrentUrl());
        wd.get("https://www.techwithjatin.com");
        System.out.println(wd.getCurrentUrl());
        //get() method is synchronous - once a given url is fully loaded, then only it will go to the next one.
    }
}
