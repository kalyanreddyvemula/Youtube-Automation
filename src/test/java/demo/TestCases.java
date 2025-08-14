package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.List;
import java.util.logging.Level;

import com.sun.jdi.IntegerType;
import com.sun.source.tree.WhileLoopTree;

import demo.utils.ExcelDataProvider;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases extends ExcelDataProvider{ // Lets us read the data
        ChromeDriver driver;

        Wrappers wrap = new Wrappers(driver);

        SoftAssert soft; 

        /*
         * TODO: Write your tests here with testng @Test annotation.
         * Follow `testCase01` `testCase02`... format or what is provided in
         * instructions
         */

        /*
         * Do not change the provided methods unless necessary, they will help in
         * automation and assessment
         */
        @BeforeTest
        public void startBrowser() {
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
                driver.manage().deleteAllCookies();
        }


        @Test(enabled = true)
        public void testCase01(){
                System.out.println("Starting Test Case: TEST CASE 01");
                System.out.println("Navigate to URL");
                driver.get("https://www.youtube.com/");

                Assert.assertTrue(driver.getCurrentUrl().contains("https://www.youtube.com/"), "Navigated to Wrong URL");

                WebElement about = driver.findElement(By.xpath("//a[text()='About']"));
                wrap.clickElement(about);

                WebElement aboutMessage = driver.findElement(By.xpath("//*[@id=\"content\"]/section/h1"));
                String message = aboutMessage.getText().trim();
                System.out.println(message);
                System.out.println("End Test Case: TEST CASE 01");
        }

        @Test(enabled = true)
        public void testCase02() throws InterruptedException{

                soft = new SoftAssert();

                System.out.println("Starting Test Case: TEST CASE 02");
                System.out.println("Navigate to URL");
                driver.get("https://www.youtube.com/");

                Assert.assertTrue(driver.getCurrentUrl().contains("https://www.youtube.com/"), "Navigated to Wrong URL");

                WebElement moviesPage = driver.findElement(By.xpath("//div[@id = 'items']//*[contains(text(),'Movies')]"));
                wrap.clickElement(moviesPage);

                Thread.sleep(5000);
                WebElement clickMore = driver.findElement(By.xpath("//span[text()='Top selling']/ancestor::ytd-shelf-renderer//div[@id='right-arrow']//button"));
                
                System.out.println("Before click more this button is: "+clickMore.isDisplayed());

                while(true){
                        if(clickMore.isDisplayed() && clickMore.isEnabled()){
                                wrap.clickElement(clickMore);
                        }else{
                                break;
                        }
                }

                List<WebElement> movieList = driver.findElements(By.xpath("//span[text()='Top selling']/ancestor::ytd-shelf-renderer//div[@id='scroll-outer-container']/div/div/*[@class ='style-scope yt-horizontal-list-renderer']"));
                int last = movieList.size()-1;
                WebElement movieName = movieList.get(last);
                WebElement title = movieName.findElement(By.xpath(".//a/h3/span"));
                String name = title.getText();
                WebElement genere = movieName.findElement(By.xpath(".//a/span"));
                String genereName = genere.getText();
                soft.assertFalse(genereName.isEmpty(), "Genere Name is Empty");
                WebElement matureMark = movieList.get(last);
                WebElement certi = matureMark.findElement(By.xpath("./ytd-badge-supported-renderer/div[2]/p"));
                String certify = certi.getText();
                soft.assertTrue(certify.contains("A"), "Actual Certification: " + certify);
                System.out.println("Movie Name: " + name + " Genere: " + genereName + " Certification: " + certify);
                soft.assertAll();

               

                System.out.println("End Test Case: TEST CASE 02");

        }


        @Test(enabled = true)
        public void testCase03() throws InterruptedException{
                soft = new SoftAssert();

                System.out.println("Starting Test Case: TEST CASE 03");
                System.out.println("Navigate to URL");
                driver.get("https://www.youtube.com/");

                Assert.assertTrue(driver.getCurrentUrl().contains("https://www.youtube.com/"), "Navigated to Wrong URL");

                Thread.sleep(2000);

                WebElement musicTab = driver.findElement(By.xpath("//div[@id = 'items']//*[contains(text(),'Music')]"));
                wrap.clickElement(musicTab);

                Thread.sleep(3000);
              
                 WebElement playlistName = driver.findElement(By.xpath("//span[text()=concat('India', \"'\", 's Biggest Hits')]/ancestor::div[contains(@id,'dismissible')]/div[2]/div/ytd-rich-item-renderer[4]"));
                // Playlist title

                String titleName = playlistName.findElement(By.xpath(".//h3/a")).getText();
                System.out.println(titleName);

                // Total songs
                String noOfSongs = playlistName.findElement(By.xpath(".//badge-shape/div[2]")).getText();
                System.out.println(noOfSongs);

                String regexingSongs = noOfSongs.replaceAll("\\D+", "");

                int songcount = Integer.parseInt(regexingSongs);

                if(songcount<=50){
                        System.out.println("This playlist tracks are less than or equal to 50");
                }else{
                        System.out.println("This playlist tracks are more than or equal to 50" + "Actual count: " +  noOfSongs );
                }

                soft.assertAll();

                System.out.println("End Test Case: TEST CASE 02");
        }


        @Test(enabled = true)
        public void testCase04() throws InterruptedException{

                soft = new SoftAssert();

                System.out.println("Starting Test Case: TEST CASE 04");
                System.out.println("Navigate to URL");
                driver.get("https://www.youtube.com/");

                Assert.assertTrue(driver.getCurrentUrl().contains("https://www.youtube.com/"), "Navigated to Wrong URL");

                Thread.sleep(2000);

                WebElement newsTab = driver.findElement(By.xpath("//div[@id = 'items']//*[contains(text(),'News')]"));
                wrap.clickElement(newsTab);

                Thread.sleep(2000);

                WebElement topNews = driver.findElement(By.xpath("//span[text()='Latest news posts']"));
                String ver = topNews.getText();
                soft.assertTrue(ver.contains("Latest news posts"));

                System.out.println("Latest new posts");

                Thread.sleep(4000);

                List<WebElement> postNews = driver.findElements(By.xpath("//span[text()='Latest news posts']/ancestor::div[@id='dismissible']//ytd-rich-item-renderer"));

                int count = Math.min(postNews.size(), 3);
                int totalLikes = 0;

                for (int i = 0; i < count; i++) {
                WebElement post = postNews.get(i);
                String title = post.findElement(By.xpath(".//div/a/span")).getText().trim();

                String body = post.findElement(By.xpath(".//*[@id='home-content-text']")).getText().trim();

                String likesText = post.findElement(By.xpath(".//*[@id='vote-count-middle']")).getText().trim();

                int likes = 0; 
                if (!likesText.isEmpty()) {
                        likes = Integer.parseInt(likesText.replaceAll("\\D+", ""));
                }

                totalLikes += likes;

                post.click();

                Thread.sleep(2000);

                WebElement act = driver.findElement(By.xpath("//div[@id = 'body']//span[text()='"+title+"']"));
                String ve = act.getText().trim();

                Thread.sleep(5000);

                soft.assertEquals(title, ve, "Missmatch In Title verification");

                System.out.println("Verified and navigating back to News Tab");

                driver.navigate().back();

                System.out.println((i+1) +" Title: " + title);
                System.out.println("Message: " + body);
                System.out.println("Likes: " + likes);
                }

                // Print total likes
                System.out.println("Total Likes: " + totalLikes);


                                
          
                soft.assertAll();

        }


        @Test(enabled  = true)
        public void testCase05() throws InterruptedException{
                soft = new SoftAssert();

                System.out.println("Starting Test Case: TEST CASE 04");
                System.out.println("Navigate to URL");
                driver.get("https://www.youtube.com/");

                Assert.assertTrue(driver.getCurrentUrl().contains("https://www.youtube.com/"), "Navigated to Wrong URL");

                String[] searchList = {"Movies", "Music", "Games", "India", "UK"};

                for(int i=0; i<searchList.length; i++){

                WebElement searchBar = driver.findElement(By.xpath("//input[@name ='search_query']"));

                wrap.sendText(searchBar, searchList[i]);

                System.out.println(searchList[i]);

                

                
                Thread.sleep(4000);

                WebElement onlyVideos = driver.findElement(By.xpath("//div[text()='Videos']"));
                wrap.clickElement(onlyVideos);

                Thread.sleep(3000);
                double watchHour = 0;
                double targetViews = 100_000_000; 
                while (watchHour < targetViews) {

                List<WebElement> movies = driver.findElements(By.xpath("//ytd-video-renderer[@bigger-thumbs-style='BIG']"));

                for(int k = 0; k<movies.size(); k++){
                        WebElement counts = movies.get(k);

                        String getCount = counts.findElement(By.xpath(".//*[@id=\"metadata-line\"]/span[1]")).getText().trim();
                        String counting = getCount.replace("views", "").trim().toUpperCase();

                        double count = 0;

                        if(counting.endsWith("M")){
                                String mpart = counting.replace("M", "");
                                count = Double.parseDouble(mpart)  * 1_000_000;
                        }else if(counting.endsWith("K")){
                                String kpart = counting.replace("K", "");
                                count = Double.parseDouble(kpart)  * 1_000;
                        }else{
                                count = Double.parseDouble(counting);        
                        }      
                        watchHour += count;

                        if(watchHour>targetViews){
                                break;
                        }

                }
        }

                System.out.println(  watchHour);             

        }               

        }


        @AfterTest
        public void endTest() {
                driver.close();
                driver.quit();

        }
}


