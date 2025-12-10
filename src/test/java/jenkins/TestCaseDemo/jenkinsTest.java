package jenkins.TestCaseDemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;


public class jenkinsTest
{
	WebDriver driver;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        System.out.println("Browser launched successfully");
    }

    @Test
    public void openFacebookLoginPage() {
        driver.get("https://www.facebook.com/login");
        System.out.println("Facebook login page opened successfully");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
        System.out.println("Browser closed successfully");
    }

}
