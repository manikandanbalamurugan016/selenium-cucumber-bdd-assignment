package qumua.com;

import org.openqa.selenium.WebDriver;

public class iniClass {
    public static WebDriver driver;
    public static LoadProp loadProp;

    public iniClass() {
        if (loadProp == null)
            loadProp = new LoadProp();
    }

    public static void openBrowser(String browser, String url) {
        BrowserSetup browserSetup = new BrowserSetup();
        driver = browserSetup.initializeDriver(); // ✅ now works
        driver.get(url);
    }
    public static void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}