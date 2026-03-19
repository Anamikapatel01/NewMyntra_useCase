package Base;

import java.io.FileInputStream;

import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import org.testng.annotations.*;


public class BaseClass {

    protected WebDriver driver;
    protected Properties prop;
    protected Logger logg;

    @BeforeClass
    @Parameters("browser")
    public void setup(String browser) throws IOException {

    	
    	logg= LogManager.getLogger(this.getClass());
    	
        prop = new Properties();

        FileInputStream fis =
        new FileInputStream("src/test/resources/config.properties");

        prop.load(fis);

        String url = prop.getProperty("url");
        
        int wait = Integer.parseInt(prop.getProperty("implicitWait"));

        // Browser selection from TestNG
        
        if(browser.equalsIgnoreCase("chrome")) {

            driver = new ChromeDriver();
        }

        else if(browser.equalsIgnoreCase("edge")) {

            driver = new EdgeDriver();
        }

        driver.manage().window().maximize();

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(wait));

        driver.get(url);
    }

    @AfterClass
    public void tearDown() {

        driver.quit();
    }
}