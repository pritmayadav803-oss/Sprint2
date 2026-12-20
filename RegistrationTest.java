
package com.StudentPortal;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class RegistrationTest extends BaseTest {

    @Test
    public void verifyStudentRegistration() {

        driver.navigate().refresh();

        driver.findElement(By.id("name"))
              .sendKeys("Pratima Yadav");

        driver.findElement(By.id("email"))
              .sendKeys("pratima20261220@gmail.com");

        driver.findElement(By.id("mobile"))
              .sendKeys("9876543211");

        Select gender = new Select(driver.findElement(By.id("gender")));
        gender.selectByVisibleText("Female");

        Select course = new Select(driver.findElement(By.id("course")));
        course.selectByVisibleText("BSc IT");

        driver.findElement(By.id("submitBtn")).click();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(d ->
            d.findElement(By.id("message"))
             .getText().equals("Registration Successful!")
        );

        String message =
                driver.findElement(By.id("message")).getText();

        System.out.println("Registration Message: " + message);

        Assert.assertEquals(message, "Registration Successful!");

        System.out.println("Registration Test Passed");
    }
}
