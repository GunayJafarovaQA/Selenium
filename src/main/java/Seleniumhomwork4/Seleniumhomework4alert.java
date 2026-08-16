package Seleniumhomwork4;


import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class Seleniumhomework4alert {

    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            driver.get("https://anarabbas.com/labs/auto-lab");

            WebElement modalTab = wait.until(
                    ExpectedConditions.elementToBeClickable(By.cssSelector("button[data-p='modal']"))
            );
            modalTab.click();

            wait.until(ExpectedConditions.elementToBeClickable(By.id("alertBtn"))).click();
            Alert simpleAlert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("Sadə alert mətni: " + simpleAlert.getText());
            simpleAlert.accept();

            wait.until(ExpectedConditions.elementToBeClickable(By.id("confirmBtn"))).click();
            Alert confirmAlert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("Confirm mətni: " + confirmAlert.getText());
            confirmAlert.dismiss();

            wait.until(ExpectedConditions.elementToBeClickable(By.id("promptBtn"))).click();
            Alert promptAlert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("Prompt mətni: " + promptAlert.getText());
            promptAlert.sendKeys("Gunay Jafarova");
            promptAlert.accept();

            wait.until(ExpectedConditions.elementToBeClickable(By.id("openModal"))).click();


            WebElement modalInput = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("modalInput"))
            );
            modalInput.sendKeys("Gunay Jafarova");

            wait.until(ExpectedConditions.elementToBeClickable(By.id("modalSubmit"))).click();

            System.out.println("Saxta modal findElement vasitəsilə idarə olundu — switchTo().alert() işlədilmədi.");

        } finally {
            driver.quit();
        }
    }
}
