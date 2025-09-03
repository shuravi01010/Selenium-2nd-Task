package seleniumTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class BrowserLaunch {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        System.out.println("Title of the page is: "+ driver.getTitle());
        System.out.println("Current URL is: "+ driver.getCurrentUrl());
        Thread.sleep(3000); //it will wait/pause for 3 seconds
        driver.quit(); //close the browser

    }
}
