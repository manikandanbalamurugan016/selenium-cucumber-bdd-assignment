package hooks;



import io.cucumber.java.After;
import io.cucumber.java.Before;
import qumua.com.BrowserSetup;
import qumua.com.iniClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Hooks {
    public static WebDriver driver;
    public static iniClass init;


    @Before
    public void setUp() {
//        driver = BrowserSetup.getDriver("edge");  // or "chrome"
    }


    @After
    public void tearDown() {
//        BrowserSetup.quitDriver(); // make sure this is AFTER all steps
    }
}
