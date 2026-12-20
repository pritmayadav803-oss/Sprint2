
package com.StudentPortal;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NavigationTest extends BaseTest {

    @Test
    public void verifyHomeLink() {

        driver.findElement(By.id("homeLink")).click();

        String heading = driver.findElement(By.tagName("h1")).getText();

        Assert.assertEquals(heading, "Welcome to Student Portal");

        System.out.println("Home Link Working Successfully");
    }

    @Test
    public void verifyAboutLink() {

        driver.findElement(By.id("aboutLink")).click();

        System.out.println("About Link Clicked Successfully");
    }

    @Test
    public void verifyRegistrationLink() {

        driver.findElement(By.id("registrationLink")).click();

        System.out.println("Registration Link Clicked Successfully");
    }

    @Test
    public void verifyContactLink() {

        driver.findElement(By.id("contactLink")).click();

        System.out.println("Contact Link Clicked Successfully");
    }
}
