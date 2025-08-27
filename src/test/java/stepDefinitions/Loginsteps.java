package stepDefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.en.*;
import io.cucumber.datatable.DataTable;
import java.util.List;
import java.util.Map;

public class Loginsteps {

    WebDriver driver;

    @Given("user is on the login page")
    public void user_is_on_the_login_page() {
        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    @When("user enters credentials")
    public void user_enters_credentials(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> columns : rows) {
            String username = columns.get("username");
            String password = columns.get("password");

            WebElement userField = driver.findElement(By.name("username"));
            userField.clear();
            userField.sendKeys(username);

            WebElement passField = driver.findElement(By.name("password"));
            passField.clear();
            passField.sendKeys(password);
        }
    }

    @And("user clicks on the login button")
    public void user_clicks_on_the_login_button() {
        WebElement loginBtn = driver.findElement(By.xpath("//button[@type='submit']"));
        loginBtn.click();
    }

    @Then("user is naqvigated to home page")
    public void user_is_naqvigated_to_home_page() {
        boolean isDashboardVisible = driver.findElement(By.xpath("//h6[text()='Dashboard']")).isDisplayed();
        if (isDashboardVisible) {
            System.out.println("✅ User is navigated to home page successfully!");
        } else {
            System.out.println("❌ Login failed or Home page not visible!");
        }
        driver.quit();
    }
}
