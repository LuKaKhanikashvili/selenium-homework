import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class CommandsTest {
    
    private WebDriver driver;
    private WebDriverWait wait;
    
    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    
    @Test
    public void testDynamicControls() {
        System.out.println("=== Starting Dynamic Controls Test ===");
        
        // Navigate to the dynamic controls page
        driver.get("http://the-internet.herokuapp.com/dynamic_controls");
        
        // Find the Enable button and click it
        WebElement enableButton = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[contains(text(),'Enable')]")));
        enableButton.click();
        
        // Wait for the input field to be enabled
        WebElement inputField = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//input[@type='text']")));
        
        // Check that the input field is enabled
        Assert.assertTrue(inputField.isEnabled(), "Input field should be enabled");
        
        // Check that the success message "It's enabled!" is visible
        WebElement successMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//p[@id='message' and contains(text(), \"It's enabled!\")]")));
        Assert.assertTrue(successMessage.isDisplayed(), "Success message should be visible");
        
        System.out.println("Input field enabled and text visible");
        
        // Check that the button text has changed from "Enable" to "Disable"
        WebElement disableButton = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//button[contains(text(),'Disable')]")));
        Assert.assertTrue(disableButton.isDisplayed(), "Button text should have changed to 'Disable'");
        
        System.out.println("Button text changed successfully");
        
        // Enter "Bootcamp" in the input field
        inputField.clear();
        inputField.sendKeys("Bootcamp");
        
        // Verify text was entered
        Assert.assertEquals(inputField.getAttribute("value"), "Bootcamp", 
            "Input field should contain 'Bootcamp'");
        
        // Clear the input field
        inputField.clear();
        
        // Verify field is cleared
        Assert.assertEquals(inputField.getAttribute("value"), "", 
            "Input field should be empty after clearing");
        
        System.out.println("Successfully entered and cleared text from input field");
    }
    
    @Test
    public void testDragAndDrop() {
        System.out.println("=== Starting Drag and Drop Test ===");
        
        // Navigate to the drag and drop page
        driver.get("http://the-internet.herokuapp.com/drag_and_drop");
        
        // Find columns A and B
        WebElement columnA = wait.until(ExpectedConditions.presenceOfElementLocated(
            By.xpath("//div[@id='column-a']")));
        WebElement columnB = wait.until(ExpectedConditions.presenceOfElementLocated(
            By.xpath("//div[@id='column-b']")));
        
        // Get Y coordinates of both columns
        int columnAY = columnA.getLocation().getY();
        int columnBY = columnB.getLocation().getY();
        
        System.out.println("Column A Y coordinate: " + columnAY);
        System.out.println("Column B Y coordinate: " + columnBY);
        
        // Check that columns A and B have the same Y coordinate (are aligned)
        Assert.assertEquals(columnAY, columnBY, "Columns A and B should have the same Y coordinate");
        
        System.out.println("Columns A and B aligned successfully");
    }
    
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}