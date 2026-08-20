import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.SlidersPage;

public class SlidersTest {

    private WebDriver driver;
    private SlidersPage slidersPage;

    // Hər testdən əvvəl brauzeri təzədən açırıq ki, hər test öz-özündən asılı
    // olmasın (default dəyərlər — 50°C / 75% — hər dəfə sıfırlansın).
    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        slidersPage = new SlidersPage(driver);
        slidersPage.open();
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void test1_defaultValues() {
        Assert.assertEquals(slidersPage.getTemperatureValue(), "50°C",
                "Temperature default dəyəri gözlənilən deyil");
        Assert.assertEquals(slidersPage.getVolumeValue(), "75%",
                "Volume default dəyəri gözlənilən deyil");
    }

    @Test
    public void test2_temperatureChange() {
        slidersPage.setTemperature(25);
        Assert.assertEquals(slidersPage.getTemperatureValue(), "25°C",
                "Temperature dəyəri düzgün yenilənmədi");
    }

    @Test
    public void test3_volumeChange() {
        slidersPage.setVolume(40);
        Assert.assertEquals(slidersPage.getVolumeValue(), "40%",
                "Volume dəyəri düzgün yenilənmədi");
    }

    @Test
    public void test4_temperatureBoundaries() {
        slidersPage.setTemperature(0);
        Assert.assertEquals(slidersPage.getTemperatureValue(), "0°C",
                "Temperature minimum sərhəddə düzgün deyil");

        slidersPage.setTemperature(100);
        Assert.assertEquals(slidersPage.getTemperatureValue(), "100°C",
                "Temperature maksimum sərhəddə düzgün deyil");
    }

    @Test
    public void test5_volumeBoundaries() {
        slidersPage.setVolume(0);
        Assert.assertEquals(slidersPage.getVolumeValue(), "0%",
                "Volume minimum sərhəddə düzgün deyil");

        slidersPage.setVolume(100);
        Assert.assertEquals(slidersPage.getVolumeValue(), "100%",
                "Volume maksimum sərhəddə düzgün deyil");
    }
}