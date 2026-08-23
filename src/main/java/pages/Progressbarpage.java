package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Progressbarpage extends BasePage {

    private final By progressTab = By.cssSelector("button[data-p='progress']");
    private final By progressBar = By.id("pgBar");
    private final By progressValueLabel = By.id("pgVal");
    private final By startBtn = By.id("pgStart");
    private final By stopBtn = By.id("pgStop");
    private final By resetBtn = By.id("pgReset");

    public Progressbarpage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://anarabbas.com/labs/auto-lab");
        wait.until(ExpectedConditions.elementToBeClickable(progressTab)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(progressBar));
    }

    public int getCurrentValue() {
        String raw = driver.findElement(progressBar).getAttribute("aria-valuenow");
        return Integer.parseInt(raw);
    }

    public String getValueLabelText() {
        return driver.findElement(progressValueLabel).getText();
    }

    public void start() {
        wait.until(ExpectedConditions.elementToBeClickable(startBtn)).click();
    }

    public void stop() {
        wait.until(ExpectedConditions.elementToBeClickable(stopBtn)).click();
    }

    public void reset() {
        wait.until(ExpectedConditions.elementToBeClickable(resetBtn)).click();
    }

    public void waitUntilValueGreaterThan(int baseline) {
        wait.until(d -> getCurrentValue() > baseline);
    }

    public void waitUntilValueEquals(int target) {
        wait.until(d -> getCurrentValue() == target);
    }

    public boolean didValueChangeWithin(int stableValue, Duration duration) {
        try {
            new WebDriverWait(driver, duration)
                    .until(d -> getCurrentValue() != stableValue);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}