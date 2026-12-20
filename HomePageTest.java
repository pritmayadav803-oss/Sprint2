
package com.StudentPortal;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    @Test
    public void verifyHomePageTitle() {

        String title = driver.getTitle();

        System.out.println("Page Title: " + title);

        Assert.assertEquals(title, "Student Management Portal");

    }

    @Test
    public void verifyHomePageHeading() {

        String heading = driver.findElement(
                org.openqa.selenium.By.tagName("h1")).getText();

        System.out.println("Heading: " + heading);

        Assert.assertEquals(heading, "Welcome to Student Portal");

    }
}
