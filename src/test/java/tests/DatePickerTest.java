package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.DatePickerPage;

public class DatePickerTest {

    private WebDriver driver;
    private DatePickerPage datePickerPage;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        datePickerPage = new DatePickerPage(driver);
        datePickerPage.open();
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void test1_dateSelection() {
        datePickerPage.setDate("2026-08-23");
        Assert.assertEquals(datePickerPage.getDateResult(), "2026-08-23",
                "Seçilmiş tarix düzgün əks olunmadı");
    }

    @Test
    public void test2_dateTimeSelection() {
        datePickerPage.setDateTime("2026-08-23T14:30");
        Assert.assertEquals(datePickerPage.getDateTimeResult(), "2026-08-23T14:30",
                "Seçilmiş tarix+saat düzgün əks olunmadı");
    }
}