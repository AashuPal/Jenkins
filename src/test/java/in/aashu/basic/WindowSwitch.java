package in.aashu.basic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class WindowSwitch {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");

        String parentWindow = driver.getWindowHandle();

        // Open a new tab
        driver.switchTo().newWindow(org.openqa.selenium.WindowType.TAB);
        driver.get("https://www.bing.com");
        Thread.sleep(5000);

        // Switch back to parent window
        driver.switchTo().window(parentWindow);
        System.out.println("Switched back to Google tab");

        driver.quit();
    }
}

