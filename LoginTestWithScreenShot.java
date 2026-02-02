package auth;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.logging.FileHandler;

import org.openqa.selenium.By;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTestWithScreenShot {

	public static void takeScreenshot(WebDriver driver, String testName) throws IOException {

        // Create date-time for unique file name
        String dateTime = LocalDateTime.now().toString().replace(":", "-");

        // Take screenshot
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);

        // Save screenshot with test name
        File destination = new File(
                "D:\\SeleniumScreenShot\\" + testName + "_" + dateTime + ".png"
        );

        FileHandler.copy(source, destination);
    }

    public static void main(String[] args) throws InterruptedException, IOException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Open demo login site
        driver.get("https://the-internet.herokuapp.com/login");
        Thread.sleep(3000);

        // Enter invalid username
        driver.findElement(By.id("username")).sendKeys("wrongUser");

        // Enter invalid password
        driver.findElement(By.id("password")).sendKeys("wrongPass");

        // Click login button
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        Thread.sleep(3000);

        // Verification: Check if error message is displayed
        boolean isErrorDisplayed = driver.findElement(
                By.id("flash")
        ).isDisplayed();

        // If test fails, take screenshot
        if (!isErrorDisplayed) {
            takeScreenshot(driver, "LoginTest_Failed");
            System.out.println("❌ Test Failed - Screenshot captured");
        } else {
            System.out.println("✅ Test Passed");
        }

        driver.quit();
    }
	
}
