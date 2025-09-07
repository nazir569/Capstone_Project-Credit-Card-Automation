package stepdefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import io.cucumber.java.en.*;
import utils.DriverFactory;

public class NegativeFlowSteps {

    @When("I login with invalid email {string} and wrong password {string}")
    public void loginInvalid(String email, String password) {
        WebDriver driver = DriverFactory.getDriver();
        driver.findElement(By.xpath("//a[text()='Log in']")).click();
        driver.findElement(By.id("Email")).sendKeys(email);
        driver.findElement(By.id("Password")).sendKeys(password);
        driver.findElement(By.cssSelector("button.login-button")).click();
    }

    @Then("I should see error message {string}")
    public void verifyLoginError(String expectedMsg) {
        WebDriver driver = DriverFactory.getDriver();
        String actual = driver.findElement(By.cssSelector("div.message-error")).getText().trim();
        Assert.assertTrue(
            actual.contains(expectedMsg),
            "Expected error message: " + expectedMsg + " but got: " + actual
        );
    }

    @When("I register with already existing email {string}")
    public void registerDuplicate(String email) {
        WebDriver driver = DriverFactory.getDriver();
        driver.findElement(By.xpath("//a[text()='Register']")).click();
        driver.findElement(By.id("gender-male")).click();
        driver.findElement(By.id("FirstName")).sendKeys("John");
        driver.findElement(By.id("LastName")).sendKeys("Doe");
        driver.findElement(By.id("Email")).sendKeys(email);
        driver.findElement(By.id("Password")).sendKeys("ValidPass123");
        driver.findElement(By.id("ConfirmPassword")).sendKeys("ValidPass123");
        driver.findElement(By.id("register-button")).click();
    }
}


