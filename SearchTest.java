
package com.StudentPortal;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchTest extends BaseTest {

    @Test
    public void verifyStudentSearch() {

        driver.navigate().refresh();

        // Register Student
        driver.findElement(By.id("name")).sendKeys("Pratima Yadav");
        driver.findElement(By.id("email")).sendKeys("pratima@gmail.com");
        driver.findElement(By.id("mobile")).sendKeys("9876543210");
        driver.findElement(By.id("gender")).sendKeys("Female");
        driver.findElement(By.id("course")).sendKeys("BSc IT");

        driver.findElement(By.id("submitBtn")).click();

        // Search Student
        driver.findElement(By.id("search")).sendKeys("Pratima");

        // Verify Search Result
        int rows = driver.findElements(
                By.cssSelector("#studentData tr")).size();

        Assert.assertEquals(rows, 1);

        String studentName = driver.findElement(
                By.cssSelector("#studentData tr td:first-child")).getText();

        Assert.assertEquals(studentName, "Pratima Yadav");

        System.out.println("Student Search Working Successfully");
    }

    @Test
    public void verifyInvalidStudentSearch() {

        driver.navigate().refresh();

        // Register Student
        driver.findElement(By.id("name")).sendKeys("Pratima Yadav");
        driver.findElement(By.id("email")).sendKeys("pratima@gmail.com");
        driver.findElement(By.id("mobile")).sendKeys("9876543210");
        driver.findElement(By.id("gender")).sendKeys("Female");
        driver.findElement(By.id("course")).sendKeys("BSc IT");

        driver.findElement(By.id("submitBtn")).click();

        // Search Invalid Name
        driver.findElement(By.id("search")).sendKeys("Rahul");

        // Verify No Visible Records
        int visibleRows = 0;

        for (var row : driver.findElements(
                By.cssSelector("#studentData tr"))) {

            if (row.isDisplayed()) {
                visibleRows++;
            }
        }

        Assert.assertEquals(visibleRows, 0);

        System.out.println("Invalid Student Search Working Successfully");
    }
}
