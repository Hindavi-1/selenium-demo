import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestDemo {

    @Test
    public void testAddition() throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        // Open local HTML file
        //driver.get("M:\selenium-demo\addition.html");
	String path = System.getProperty("user.dir") + "/src/test/resources/addition.html";
driver.get("file:///" + path);

        // Enter values
        driver.findElement(By.id("num1")).sendKeys("5");
        driver.findElement(By.id("num2")).sendKeys("3");

        // Click button
        driver.findElement(By.tagName("button")).click();

        Thread.sleep(2000); // wait for result

        // Get result text
        String result = driver.findElement(By.id("result")).getText();

        System.out.println(result);

        // Assertion
        Assert.assertTrue(result.contains("8"));

        driver.quit();
    }
}