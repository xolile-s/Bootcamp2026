import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LoginToNdosiWebsite {

    WebDriver driver;

    @Test
    public void loginWithValidDetails() throws InterruptedException {

        driver= new ChromeDriver();
        driver.get("https://ndosisimplifiedautomation.vercel.app/");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//*[@id=\"app-root\"]/nav/div[1]/div[3]/button/span[2]")).click();
        driver.findElement(By.id("login-email")).sendKeys("xoleesigwebela@gmail.com");
        driver.findElement(By.id("login-password")).sendKeys("Discipline-3226");
        driver.findElement(By.id("login-submit")).click();

        Thread.sleep(5000);

        driver.findElement(By.xpath("//*[@id=\"app-main-content\"]/section/div[4]/div[1]/div[1]/h3")).isDisplayed();
    }
}
