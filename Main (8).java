//
//import org.openqa.selenium.By;
//import org.openqa.selenium.Keys;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.interactions.Actions;
//public class RightClickOperation {
//
//	public static void main(String[] args) {
//		ChromeDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.get("https://www.google.com/");
//		WebElement Gmail = driver.findElement(By.xpath("//a[@class='gb_X']"));
//		
//		Actions right = new Actions(driver);
//		right.contextClick(Gmail).sendKeys("piyush").build().perform();
//		//right.contextClick(Gmail).sendKeys(Keys.ARROW-DOWN).sendKeys(Keys.ARROW-DOWN).sendKeys(Keys.Enter).build().perform();
//		right.contextClick(Gmail)
//        .sendKeys(Keys.ARROW_DOWN)
//        .sendKeys(Keys.ARROW_DOWN)
//        .sendKeys(Keys.ENTER)
//        .build()
//        .perform();
//
//   // Optional: Add a wait to observe the action
//   Thread.sleep(3000);
//
//   // Close the browser
//   driver.quit();
//}


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClickOperation {

    public static void main(String[] args) throws InterruptedException {
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.google.com/");

        WebElement Gmail = driver.findElement(By.xpath("//a[text()='Gmail']"));

        Actions right = new Actions(driver);
        right.contextClick(Gmail)
             .sendKeys(Keys.ARROW_DOWN)
             .sendKeys(Keys.ARROW_DOWN)
             .sendKeys(Keys.ENTER)
             .build()
             .perform();

        Thread.sleep(3000);
        driver.quit();
    }
}
