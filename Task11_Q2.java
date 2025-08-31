package task11;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.List;

public class Task11_Q2 {
	 public static void main(String[] args) {
	        
	        WebDriver driver = new ChromeDriver();
	        
	        try {
	            driver.get("https://the-internet.herokuapp.com/nested_frames");
	            
	            // Switch to top frame using XPath
	            driver.switchTo().frame(driver.findElement(By.xpath("//frame[@name='frame-top']")));
	            
	            // Verify three frames using XPath
	            List<WebElement> frames = driver.findElements(By.xpath("//frame"));
	            System.out.println("Number of frames: " + frames.size());
	            
	            // Switch to left frame using XPath
	            driver.switchTo().frame(driver.findElement(By.xpath("//frame[@name='frame-left']")));
	            WebElement leftText = driver.findElement(By.xpath("//body"));
	            System.out.println("Left frame text: " + leftText.getText());
	            
	            driver.switchTo().parentFrame();
	            
	            // Switch to middle frame using XPath
	            driver.switchTo().frame(driver.findElement(By.xpath("//frame[@name='frame-middle']")));
	            WebElement middleText = driver.findElement(By.xpath("//body"));
	            System.out.println("Middle frame text: " + middleText.getText());
	            
	            driver.switchTo().parentFrame();
	            
	            // Switch to right frame using XPath
	            driver.switchTo().frame(driver.findElement(By.xpath("//frame[@name='frame-right']")));
	            WebElement rightText = driver.findElement(By.xpath("//body"));
	            System.out.println("Right frame text: " + rightText.getText());
	            
	            driver.switchTo().defaultContent();
	            
	            // Switch to bottom frame using XPath
	            driver.switchTo().frame(driver.findElement(By.xpath("//frame[@name='frame-bottom']")));
	            WebElement bottomText = driver.findElement(By.xpath("//body"));
	            System.out.println("Bottom frame text: " + bottomText.getText());
	            
	            driver.switchTo().defaultContent();
	            
	            // Verify page title
	            System.out.println("Page title: " + driver.getTitle());
	            
	        } finally {
	            driver.quit();
	        }
	    }

}
