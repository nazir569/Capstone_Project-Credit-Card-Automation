package stepdefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import io.cucumber.java.en.*;
import utils.DriverFactory;

public class PositiveFlowSteps {

    @Given("I open the NopCommerce homepage")
    public void openHomePage() {
        WebDriver driver = DriverFactory.getDriver();
        driver.get("https://demo.nopcommerce.com/");
    }

    @When("I login with valid email {string} and password {string}")
    public void loginValid(String email, String password) {
        WebDriver driver = DriverFactory.getDriver();
        driver.findElement(By.xpath("//a[text()='Log in']")).click();
        driver.findElement(By.id("Email")).sendKeys(email);
        driver.findElement(By.id("Password")).sendKeys(password);
        driver.findElement(By.cssSelector("button.login-button")).click();
    }

    @Then("I should see the link {string}")
    public void verifyLoginSuccess(String linkText) {
        WebDriver driver = DriverFactory.getDriver();
        Assert.assertTrue(
            driver.findElement(By.xpath("//a[text()='" + linkText + "']")).isDisplayed(),
            "Expected link not visible: " + linkText
        );
    }

    @When("I register with unique valid details")
    public void registerValid() {
        WebDriver driver = DriverFactory.getDriver();
        driver.findElement(By.xpath("//a[text()='Register']")).click();
        driver.findElement(By.id("gender-male")).click();
        driver.findElement(By.id("FirstName")).sendKeys("John");
        driver.findElement(By.id("LastName")).sendKeys("Doe");
        String email = "john" + System.currentTimeMillis() + "@test.com";
        driver.findElement(By.id("Email")).sendKeys(email);
        driver.findElement(By.id("Password")).sendKeys("ValidPass123");
        driver.findElement(By.id("ConfirmPassword")).sendKeys("ValidPass123");
        driver.findElement(By.id("register-button")).click();
    }

    @Then("I should see success message {string}")
    public void verifyRegisterSuccess(String expected) {
        WebDriver driver = DriverFactory.getDriver();
        String msg = driver.findElement(By.cssSelector("div.result")).getText();
        Assert.assertEquals(msg, expected, "Registration message mismatch");
    }
}
