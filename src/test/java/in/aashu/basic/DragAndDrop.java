package in.aashu.basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.*;

public class DragAndDrop {
    WebDriver driver;
    Actions actions;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize(); // ✅ works with Selenium 4
        driver.get("https://demoqa.com/droppable");
        actions = new Actions(driver);
    }

    @Test
    public void testDragAndDrop() throws InterruptedException {
        WebElement source = driver.findElement(By.id("draggable"));
        WebElement target = driver.findElement(By.id("droppable"));
        actions.dragAndDrop(source, target).perform();

        Thread.sleep(5000);

        Assert.assertEquals(target.getText(), "Dropped!", "Drag and Drop failed!");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
