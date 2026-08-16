package Seleniumhomwork4;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Seleniumhomeworknested {

    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            driver.get("https://anarabbas.com/labs/auto-lab");

            WebElement iframeTab = wait.until(
                    ExpectedConditions.elementToBeClickable(By.cssSelector("button[data-p='iframe']"))
            );
            iframeTab.click();

            wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("demoFrame")));

            WebElement frameInput = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("frameInput"))
            );
            frameInput.sendKeys("Test 1");

            driver.findElement(By.id("frameBtn")).click();

            wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("innerFrame")));

            WebElement innerFrameButton = wait.until(
                    ExpectedConditions.elementToBeClickable(By.id("innerFrameBtn"))
            );
            innerFrameButton.click();

            driver.switchTo().defaultContent();

            WebElement iframeNote = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("iframeNote"))
            );

            System.out.println("Əsas səhifəyə qayıtdıq. Sübut mətni: " + iframeNote.getText());

        } finally {
            driver.quit();
        }
    }
}
