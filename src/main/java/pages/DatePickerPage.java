package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DatePickerPage extends BasePage {

    private final By dateTab = By.cssSelector("button[data-p='date']");
    private final By dateInput = By.id("datePicker");
    private final By dateResultLabel = By.id("dateValue");
    private final By dateTimeInput = By.id("dateTimePicker");
    private final By dateTimeResultLabel = By.id("dateTimeValue");

    public DatePickerPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://anarabbas.com/labs/auto-lab");
        wait.until(ExpectedConditions.elementToBeClickable(dateTab)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(dateInput));
    }

    public void setDate(String isoDate) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(dateInput));
        setValueWithJs(input, isoDate);
    }

    public void setDateTime(String isoDateTime) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(dateTimeInput));
        setValueWithJs(input, isoDateTime);
    }

    public String getDateResult() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(dateResultLabel)).getText();
    }

    public String getDateTimeResult() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(dateTimeResultLabel)).getText();
    }

    private void setValueWithJs(WebElement input, String value) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
                "arguments[0].value = arguments[1];" +
                        "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));",
                input, value
        );
    }
}