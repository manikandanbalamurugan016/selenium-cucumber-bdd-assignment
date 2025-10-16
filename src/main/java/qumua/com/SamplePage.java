package qumua.com;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class SamplePage extends BasePage {

    // Constructor
    public SamplePage(WebDriver driver) {
        super(driver); // pass driver to BasePage
        PageFactory.initElements(driver, this);
    }







	    // Locators
	    private By usernameField = By.id("user-name");
	    private By passwordField = By.id("password");
	    private By loginButton = By.id("login-button");
	    private By cartButton = By.className("shopping_cart_link");
	    private By checkoutButton = By.id("checkout");
	    private By continueButton = By.id("continue");
	    private By firstNameField = By.id("first-name");
	    private By lastNameField = By.id("last-name");
	    private By postalCodeField = By.id("postal-code");
	    private By itemPrice = By.className("inventory_item_price");
	    private By taxPrice = By.className("summary_tax_label");

	    // Navigate to home page
	    public void navigateToHomePage(String url) {
	        driver.get(url);
	    }

	    // Login actions
	    public void enterUsername(String username) {
	        driver.findElement(usernameField).sendKeys(username);
	    }

	    public void enterPassword(String password) {
	        driver.findElement(passwordField).sendKeys(password);
	    }

	    public void clickLoginButton() {
	        driver.findElement(loginButton).click();
	    }
	    // Add single item to cart
	    public void addItemToCart(String itemName) {
	        By addButton = By.xpath("//div[text()='" + itemName + "']/ancestor::div[@class='inventory_item']//button");
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	        wait.until(ExpectedConditions.elementToBeClickable(addButton));
	        driver.findElement(addButton).click();

	        // Optional: small sleep to let UI update
	        try {
	            Thread.sleep(300);
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }
	    }

	  

	    public int getCartItemCount() {
	        By cartBadge = By.className("shopping_cart_badge");
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	        wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge));
	        return Integer.parseInt(driver.findElement(cartBadge).getText());
	    }

	    public void clickShoppingCart() {
	        driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();
	        
	    }

	    public Map<String, Integer> getItemQuantities() {
	        Map<String, Integer> quantities = new HashMap<>();
	        List<WebElement> items = driver.findElements(By.className("cart_item"));
	        for (WebElement item : items) {
	            String name = item.findElement(By.className("inventory_item_name")).getText();
	            int qty = Integer.parseInt(item.findElement(By.className("cart_quantity")).getText());
	            quantities.put(name, qty);
	        }
	        return quantities;
	    }

	    public void removeItemFromCart(String itemName) {
	        By removeButton = By.xpath("//div[text()='" + itemName + "']/ancestor::div[@class='cart_item']//button[text()='Remove']");
	        driver.findElement(removeButton).click();
	    }

	    // Checkout actions
	    public void clickCheckoutButton() {
	        driver.findElement(checkoutButton).click();
	    }

	    public void enterFirstName(String firstName) {
	        driver.findElement(firstNameField).sendKeys(firstName);
	    }

	    public void enterLastName(String lastName) {
	        driver.findElement(lastNameField).sendKeys(lastName);
	    }

	    public void enterPostalCode(String postalCode) {
	        driver.findElement(postalCodeField).sendKeys(postalCode);
	    }

	    public void clickContinueButton() {
	        driver.findElement(continueButton).click();
	    }
	    public String getCartItemCountText() {
	        return driver.findElement(cartButton).getText(); // Returns badge text
	    }

	   

	    // Calculations
	    public double calculateItemsTotal() {
	        List<WebElement> prices = driver.findElements(itemPrice);
	        double total = 0;
	        for (WebElement price : prices) {
	            total += Double.parseDouble(price.getText().replace("$", ""));
	        }
	        return total;
	    }

	    public double getItemTotal() {
	        WebElement totalElement = driver.findElement(By.className("summary_subtotal_label"));
	        return Double.parseDouble(totalElement.getText().replace("Item total: $", ""));
	    }

	    public double getTaxAmount() {
	        WebElement taxElement = driver.findElement(taxPrice);
	        return Double.parseDouble(taxElement.getText().replace("Tax: $", ""));
	    }
	}


