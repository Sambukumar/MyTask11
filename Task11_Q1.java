package task11;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Task11_Q1 {
	 public static void main(String[] args) {
	        
	        // 1. Open a new instance of the Chrome browser
	        WebDriver driver = new ChromeDriver();
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        
	        try {
	            // 2. Navigate to the URL
	            driver.get("https://the-internet.herokuapp.com/windows");
	            
	            // Get the original window handle
	            String originalWindow = driver.getWindowHandle();
	            System.out.println("Original window handle: " + originalWindow);
	            
	            // 3. Click the "Click Here" button to open a new window
	            WebElement clickHereButton = driver.findElement(By.linkText("Click Here"));
	            clickHereButton.click();
	            
	            // Wait for the new window to open and get all window handles
	            wait.until(ExpectedConditions.numberOfWindowsToBe(2));
	            Set<String> allWindows = driver.getWindowHandles();
	            
	            // 4. Switch to the newly opened window
	            for (String windowHandle : allWindows) {
	                if (!windowHandle.equals(originalWindow)) {
	                    driver.switchTo().window(windowHandle);
	                    System.out.println("Switched to new window: " + windowHandle);
	                    break;
	                }
	            }
	            
	            // 5. Verify that the text "New Window" is present on the page
	            WebElement newWindowText = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(By.tagName("h3"))
	            );
	            
	            String actualText = newWindowText.getText();
	            if ("New Window".equals(actualText)) {
	                System.out.println("The Text 'New Window' is present on the page");
	            } else {
	                System.out.println("The Text is verification failed. Expected: 'New Window', Actual: '" + actualText + "'");
	            }
	            
	            // 6. Close the new window
	            driver.close();
	            System.out.println("New window closed");
	            
	            // 7. Switch back to the original window and verify it's active
	            driver.switchTo().window(originalWindow);
	            
	            // Verify original window is active by checking its title or URL
	            String currentUrl = driver.getCurrentUrl();
	            if (currentUrl.equals("https://the-internet.herokuapp.com/windows")) {
	                System.out.println("✓ Original window is active - URL verified: " + currentUrl);
	            }
	            
	            // Additional verification by checking the page title or specific element
	            WebElement originalPageElement = driver.findElement(By.tagName("h3"));
	            if (originalPageElement.getText().equals("Opening a new window")) {
	                System.out.println("✓ Original window content verified");
	            }
	            
	        } catch (Exception e) {
	            System.out.println("An error occurred: " + e.getMessage());
	            e.printStackTrace();
	        } finally {
	            // 8. Close the browser instance
	            driver.quit();
	            System.out.println("Browser instance closed");
	        }
	    }

}
