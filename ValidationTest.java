
package com.StudentPortal;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ValidationTest extends BaseTest {

    @Test
    public void verifyEmptyFormValidation() {

        driver.findElement(By.id("submitBtn")).click();

        String validationMessage = driver.findElement(By.id("name"))
                .getAttribute("validationMessage");

        Assert.assertFalse(validationMessage.isEmpty());

        System.out.println("Empty Form Validation Working");
    }

    @Test
    public void verifyInvalidEmailValidation() {

        driver.findElement(By.id("name")).sendKeys("Pratima");

        driver.findElement(By.id("email")).sendKeys("pratima123");

        driver.findElement(By.id("mobile")).sendKeys("9876543210");

        driver.findElement(By.id("gender")).sendKeys("Female");

        driver.findElement(By.id("course")).sendKeys("BSc IT");

        driver.findElement(By.id("submitBtn")).click();

        String validationMessage = driver.findElement(By.id("email"))
                .getAttribute("validationMessage");

        Assert.assertFalse(validationMessage.isEmpty());

        System.out.println("Invalid Email Validation Working");
    }

    @Test
    public void verifyInvalidMobileValidation() {

        driver.findElement(By.id("name")).sendKeys("Pratima");

        driver.findElement(By.id("email")).sendKeys("pratima@gmail.com");

        driver.findElement(By.id("mobile")).sendKeys("12345");

        driver.findElement(By.id("gender")).sendKeys("Female");

        driver.findElement(By.id("course")).sendKeys("BSc IT");

        driver.findElement(By.id("submitBtn")).click();

        String validationMessage = driver.findElement(By.id("mobile"))
                .getAttribute("validationMessage");

        Assert.assertFalse(validationMessage.isEmpty());

        System.out.println("Invalid Mobile Validation Working");
    }

}
