package stepDefinitions;


import io.cucumber.java.en.*;
import qumua.com.iniClass;

import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class StepDefinition {

    WebDriver driver;
    iniClass ini = new iniClass();

    @Given("the user launches the SauceDemo website")
    public void the_user_launches_the_saucedemo_website() {
        String url = iniClass.loadProp.getProperty("baseURL");
        String browser = iniClass.loadProp.getProperty("browser");  // e.g., "edge"
        iniClass.openBrowser(browser, url);
        driver = iniClass.driver;
    }

    @When("the login page is displayed")
    public void the_login_page_is_displayed() {
        Assert.assertTrue(driver.findElement(By.id("user-name")).isDisplayed(), "Login page not displayed");
    }

    @When("the user logs in with username {string} and password {string}")
    public void the_user_logs_in_with_username_and_password(String username, String password) {
        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();
    }

    @Then("the user should be redirected to the Products page")
    public void the_user_should_be_redirected_to_the_products_page() {
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"), "Not redirected to Products page");
       
        
    }

    @Then("the page title should be {string}")
    public void the_page_title_should_be(String expectedTitle) {
        String actualTitle = driver.findElement(By.className("title")).getText();
        Assert.assertEquals(actualTitle, expectedTitle);
        iniClass.closeBrowser();
    }

    @Given("the user is logged in with username {string} and password {string}")
    public void the_user_is_logged_in_with_username_and_password(String username, String password) {
        the_user_launches_the_saucedemo_website();
        the_user_logs_in_with_username_and_password(username, password);
        the_user_should_be_redirected_to_the_products_page();
    }

    @When("the user adds any two products to the cart")
    public void the_user_adds_any_two_products_to_the_cart() {
        driver.findElements(By.cssSelector(".btn_inventory")).get(0).click();
        driver.findElements(By.cssSelector(".btn_inventory")).get(1).click();
    }

    @Then("the cart badge should show {string}")
    public void the_cart_badge_should_show(String expectedCount) {
        String actualCount = driver.findElement(By.className("shopping_cart_badge")).getText();
        Assert.assertEquals(actualCount, expectedCount);
        
    }

    @When("the user proceeds to checkout")
    public void the_user_proceeds_to_checkout() {
        driver.findElement(By.className("shopping_cart_link")).click();
        driver.findElement(By.id("checkout")).click();
    }

    @When("enters details:")
    public void enters_details(io.cucumber.datatable.DataTable dataTable) {
        Map<String, String> data = dataTable.asMaps(String.class, String.class).get(0);
        driver.findElement(By.id("first-name")).sendKeys(data.get("FirstName"));
        driver.findElement(By.id("last-name")).sendKeys(data.get("LastName"));
        driver.findElement(By.id("postal-code")).sendKeys(data.get("PostalCode"));
        driver.findElement(By.id("continue")).click();
    }
    @When("completes the purchase")
    public void completes_the_purchase() {
        driver.findElement(By.id("finish")).click();
    }

    @Then("the confirmation message should be {string}")
    public void the_confirmation_message_should_be(String expectedMessage) {
        String actualMsg = driver.findElement(By.className("complete-header")).getText();
        Assert.assertEquals(actualMsg, expectedMessage);
        iniClass.closeBrowser();
    }

    @When("the user logs in with invalid credentials and password")
    public void the_user_logs_in_with_invalid_credentials() {
        String invalidUser = iniClass.loadProp.getProperty("invalidUsername");
        String invalidPass = iniClass.loadProp.getProperty("invalidPassword");
        driver.findElement(By.id("user-name")).sendKeys(invalidUser);
        driver.findElement(By.id("password")).sendKeys(invalidPass);
        driver.findElement(By.id("login-button")).click();
    }

    @Then("an error message {string} should appear")
    public void an_error_message_should_appear(String expectedError) {
        String actualError = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
        Assert.assertEquals(actualError, expectedError);
        iniClass.closeBrowser();
    }
}