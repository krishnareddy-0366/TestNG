package Day_8_Parameterization;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameters_1 {

    @Parameters({"URL"})
    @Test
    public void tc1(String appurl) {   // ← receive parameter value here
        WebDriver driver = new ChromeDriver();
        driver.get(appurl);
        driver.quit();
    }

    @Parameters({"URL1"})
    @Test
    public void tc2(String appurl1) {  // ← receive parameter value here
        WebDriver driver = new EdgeDriver();
        driver.get(appurl1);
        driver.quit();
    }
}
