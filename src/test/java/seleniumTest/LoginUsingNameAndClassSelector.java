package seleniumTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class LoginUsingNameAndClassSelector {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com");
        Thread.sleep(3000);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        String txt=driver.findElement(By.className("login_logo")).getText();
        System.out.println("Title of the page is: "+ txt);

        driver.findElement(By.className("form_input"));

        driver.findElement(By.name("user-name")).sendKeys("standard_user");
        driver.findElement(By.name("password")).sendKeys("secret_sauce");
        Thread.sleep(3000);
        driver.findElement(By.name("login-button")).click();
        Thread.sleep(3000);
        driver.quit();
    }

}
