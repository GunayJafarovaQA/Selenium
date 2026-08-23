package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.Progressbarpage;

import java.time.Duration;

public class ProgressBarTest {

    private WebDriver driver;
    private Progressbarpage progressBarPage;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        progressBarPage = new Progressbarpage(driver);
        progressBarPage.open();
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void test3_initialState() {
        Assert.assertEquals(progressBarPage.getCurrentValue(), 0,
                "Səhifə yükləndikdə proqres 0 olmalıdır");
        Assert.assertEquals(progressBarPage.getValueLabelText(), "0%",
                "Başlanğıc label mətni 0% olmalıdır");
    }

    @Test
    public void test4_progressIncreases() {
        int initialValue = progressBarPage.getCurrentValue();

        progressBarPage.start();
        progressBarPage.waitUntilValueGreaterThan(initialValue);

        int currentValue = progressBarPage.getCurrentValue();
        Assert.assertTrue(currentValue > initialValue,
                "Start-dan sonra proqres artmalıdır (başlanğıc: " + initialValue
                        + ", cari: " + currentValue + ")");
    }

    @Test
    public void test5_stopHoldsValue() {
        progressBarPage.start();
        progressBarPage.waitUntilValueGreaterThan(0);

        progressBarPage.stop();
        int valueAtStop = progressBarPage.getCurrentValue();

        boolean changed = progressBarPage.didValueChangeWithin(valueAtStop, Duration.ofSeconds(3));

        Assert.assertFalse(changed,
                "Stop-dan sonra dəyər dəyişməməlidir");
        Assert.assertEquals(progressBarPage.getCurrentValue(), valueAtStop,
                "Stop anındakı dəyər saxlanmalıdır");
    }

    @Test
    public void test6_reset() {
        progressBarPage.start();
        progressBarPage.waitUntilValueGreaterThan(0);

        progressBarPage.reset();
        progressBarPage.waitUntilValueEquals(0);

        Assert.assertEquals(progressBarPage.getCurrentValue(), 0,
                "Reset-dən sonra dəyər 0-a qayıtmalıdır");
        Assert.assertEquals(progressBarPage.getValueLabelText(), "0%",
                "Reset-dən sonra label 0% göstərməlidir");
    }
}