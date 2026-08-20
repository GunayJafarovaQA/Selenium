
package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SlidersPage extends BasePage {

    private final By slidersTab = By.cssSelector("button[data-p='slider']");
    private final By temperatureSlider = By.id("tempSlider");
    private final By temperatureLabel = By.id("tempVal");
    private final By volumeSlider = By.id("volSlider");
    private final By volumeLabel = By.id("volVal");

    public SlidersPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://anarabbas.com/labs/auto-lab.html");
        wait.until(ExpectedConditions.elementToBeClickable(slidersTab)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(temperatureSlider));
    }

    public String getTemperatureValue() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(temperatureLabel)).getText();
    }

    public String getVolumeValue() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(volumeLabel)).getText();
    }

    public void setTemperature(int value) {
        WebElement slider = wait.until(ExpectedConditions.visibilityOfElementLocated(temperatureSlider));
        setSliderValue(slider, value);
    }

    public void setVolume(int value) {
        WebElement slider = wait.until(ExpectedConditions.visibilityOfElementLocated(volumeSlider));
        setSliderValue(slider, value);
    }

    private void setSliderValue(WebElement slider, int value) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
                "arguments[0].value = arguments[1];" +
                        "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));",
                slider, value
        );
    }
}