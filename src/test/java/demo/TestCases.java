package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */
    @Test
    public void testCase01(){
        Wrappers.Navigate(driver,"https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");
    }
    @Test
    public void testCase02() throws InterruptedException{
        WebElement webElement=driver.findElement(By.xpath("//span[text()='Name']/following::input[1]"));
        
        Wrappers.Enter(webElement,"Crio Learner");
        Thread.sleep(3000);
    }

    @Test
    public void testCase03() throws InterruptedException{
        WebElement webElement=driver.findElement(By.xpath("//textarea[@class='KHxj8b tL9Q4c']"));
        String text="I want to be the best QA Engineer! "+String.valueOf(System.currentTimeMillis());
        System.out.println(text);
        Wrappers.Enter(webElement, text);
        Thread.sleep(4000);

    }

    @Test
    public void testCase04() throws InterruptedException{
        WebElement webElement=driver.findElement(By.xpath("//span[text()='0 - 2']"));
        Wrappers.click(webElement);
        Thread.sleep(4000);
    }

    @Test
    public void testCase05()throws InterruptedException{
       
        List<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Selenium");
        list.add("TestNG");
        WebElement webElement;
        for(String i:list){
            System.out.println(i);
            webElement=driver.findElement(By.xpath("//span[text()='"+i+"']"));
            Wrappers.click(webElement);
        }
        Thread.sleep(4000);
        
    }

   @Test
   public void testCase06() throws InterruptedException{
    WebElement webElement=driver.findElement(By.xpath("//div[@role='listbox']/child::div[@role='presentation'][1]"));

    Wrappers.click(webElement);
    Thread.sleep(4000);
    webElement=driver.findElement(By.xpath("//span[text()='Mr']/parent::div[@role='option']"));

    Wrappers.click(webElement);
   }

   @Test
   public void testCase07() throws InterruptedException{

    LocalDate date=LocalDate.now();
    LocalDate lastweek=date.minusDays(7);

    DateTimeFormatter formater=DateTimeFormatter.ofPattern("dd-MM-yyyy");
    String formatedDate=lastweek.format(formater);
    System.out.println(formatedDate);
    WebElement dateInput = driver.findElement(By.xpath("//input[@type='date']"));
    dateInput.clear();    
    Wrappers.Enter(dateInput, formatedDate);
   // dateInput.sendKeys(formatedDate);
    Thread.sleep(4000);


    //  JavascriptExecutor js=(JavascriptExecutor)driver;
    // js.executeScript("arguments[0].value='2025-09-05';", dateInput);
   }

   @Test
   public void testCase08() throws InterruptedException{
    WebElement hour=driver.findElement(By.xpath("(//input[@type='text'])[2]"));
    WebElement minute=driver.findElement(By.xpath("(//input[@type='text'])[3]"));
    Wrappers.Enter(hour,"7");
    Wrappers.Enter(minute,"30");

    WebElement submit=driver.findElement(By.xpath("//span[text()='Submit']"));
    Wrappers.click(submit);
    Thread.sleep(4000);
   }

   @Test
   public void testCase09(){
    WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
    
    wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[text()='Submit another response']")));
    String text=driver.findElement(By.xpath("//div[text()='Thanks for your response, Automation Wizard!']")).getText();
    System.out.println(text);
   }

     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}