package tests.base;

import tests.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import java.util.Set;

public class WindowHandlingTest extends BaseTest {

    @Test
    public void windowHandlingDemo() throws InterruptedException {

        driver.get("https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_win_open");

        // Switch to iframe to click the button
        driver.switchTo().frame("iframeResult");

        WebElement button = driver.findElement(By.tagName("button"));
        button.click();  // Opens new window

        // Store main window ID
        String mainWindow = driver.getWindowHandle();

        // Get all open windows
        Set<String> allWindows = driver.getWindowHandles();

        // Switch to child window
        for (String window : allWindows) {
            if (!window.equals(mainWindow)) {
                driver.switchTo().window(window);
                System.out.println("Child Window Title: " + driver.getTitle());
            }
        }

        Thread.sleep(2000);

        // Close child window
        driver.close();

        // Switch back to main window
        driver.switchTo().window(mainWindow);
        System.out.println("Back to Main Window Title: " + driver.getTitle());
    }
}
