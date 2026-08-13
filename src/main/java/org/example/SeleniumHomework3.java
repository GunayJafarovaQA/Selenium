package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * FootballHub / Anarabbas Auto Lab
 * anarabbas.com/labs/auto-lab -> "Element playground"
 *
 * Bu test "Text Box" və "Buttons" kateqoriyalarını avtomatlaşdırır:
 *  1) Text Box: Full Name, Email, Password sahələrini doldurur
 *  2) Buttons: Primary Click, Double Click, Right Click hərəkətlərini
 *     yerinə yetirir və nəticəni (sayğac mesajını) yoxlayır,
 *     Disabled düyməsinin həqiqətən disabled olduğunu təsdiqləyir
 */
public class SeleniumHomework3 {

    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            driver.manage().window().maximize();
            driver.get("https://anarabbas.com/labs/auto-lab");

            // ---------------------------------------------------------
            // 1) TEXT BOX kateqoriyası
            // ---------------------------------------------------------
            WebElement textBoxTab = wait.until(ExpectedConditions
                    .elementToBeClickable(By.cssSelector("button[data-p='text']")));
            textBoxTab.click();

            WebElement fullName = wait.until(ExpectedConditions
                    .visibilityOfElementLocated(By.id("fullName")));
            fullName.clear();
            fullName.sendKeys("Anar Abbas");

            WebElement email = driver.findElement(By.id("userEmail"));
            email.clear();
            email.sendKeys("anar.abbas@test.az");

            WebElement password = driver.findElement(By.id("passField"));
            password.clear();
            password.sendKeys("Sup3rSecret!");

            System.out.println("[OK] Text Box: Full Name = " + fullName.getAttribute("value"));
            System.out.println("[OK] Text Box: Email     = " + email.getAttribute("value"));
            System.out.println("[OK] Text Box: Password  = "
                    + "*".repeat(password.getAttribute("value").length()));

            // ---------------------------------------------------------
            // 2) BUTTONS kateqoriyası
            // ---------------------------------------------------------
            WebElement buttonsTab = wait.until(ExpectedConditions
                    .elementToBeClickable(By.cssSelector("button[data-p='btn']")));
            buttonsTab.click();

            WebElement primaryBtn = wait.until(ExpectedConditions
                    .elementToBeClickable(By.id("clickBtn")));
            primaryBtn.click();
            System.out.println("[OK] Primary Click düyməsi klikləndi");

            WebElement doubleBtn = driver.findElement(By.id("dblBtn"));
            new Actions(driver).doubleClick(doubleBtn).perform();
            System.out.println("[OK] Double Click düyməsinə cüt klik edildi");

            WebElement rightBtn = driver.findElement(By.id("rcBtn"));
            new Actions(driver).contextClick(rightBtn).perform();
            System.out.println("[OK] Right Click düyməsinə sağ klik edildi");

            WebElement note = wait.until(ExpectedConditions
                    .visibilityOfElementLocated(By.id("btnNote")));
            System.out.println("[NOTICE] Sayğac mesajı: " + note.getText());

            WebElement disabledBtn = driver.findElement(
                    By.cssSelector("button.pg-btn[disabled]"));
            boolean isEnabled = disabledBtn.isEnabled();
            System.out.println("[CHECK] 'Disabled' düyməsi enabled=" + isEnabled
                    + " (gözlənilən: false)");

            if (isEnabled) {
                throw new AssertionError("Disabled düymə aktiv görünür — test uğursuz!");
            }

            System.out.println("\n=== TEST UĞURLA TAMAMLANDI ===");

        } finally {
            try { Thread.sleep(2500); } catch (InterruptedException ignored) {}
            driver.quit();
        }
    }
}