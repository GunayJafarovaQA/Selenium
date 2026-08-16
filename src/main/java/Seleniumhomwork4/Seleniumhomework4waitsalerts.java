package Seleniumhomwork4;


import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

    public class Seleniumhomework4waitsalerts {

        public static void main(String[] args) {
            WebDriverManager.chromedriver().setup();
            WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            try {
                driver.get("https://anarabbas.com/labs/auto-lab");

                WebElement dynTab = wait.until(
                        ExpectedConditions.elementToBeClickable(By.cssSelector("button[data-p='dyn']"))
                );
                dynTab.click();

                WebElement delayButton = wait.until(
                        ExpectedConditions.elementToBeClickable(By.id("delayBtn"))
                );

                long start = System.currentTimeMillis();
                delayButton.click();

                WebElement delayedElement = wait.until(
                        ExpectedConditions.visibilityOfElementLocated(By.id("dynReveal"))
                );

                long elapsed = System.currentTimeMillis() - start;

                System.out.println("Element " + elapsed + " ms sonra göründü.");
                System.out.println("Elementin mətni: " + delayedElement.getText());

            } finally {
                driver.quit();
            }
        }
    }
