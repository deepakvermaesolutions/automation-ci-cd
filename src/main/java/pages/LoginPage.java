package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;
    
	/*
	 * @FindBy(id = "TxtName") WebElement usernameField;
	 * 
	 * @FindBy(id = "TxtPassword") WebElement passwordField;
	 * 
	 * @FindBy(id = "acid_login-submit") WebElement loginBtn;
	 */
    
    private By usernameField = By.id("TxtName");
    private By passwordField = By.id("TxtPassword");
    private By loginBtn = By.id("acid_login-submit");


    public LoginPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
       
    }

    public void open(String baseURL) {
        driver.get(baseURL);
    }

    public void login(String username, String password) throws InterruptedException {
		/* wait = new WebDriverWait(driver, Duration.ofSeconds(10)); */
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField)).clear();
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField)).sendKeys(username);

        Thread.sleep(400); // small delay for JS validation

        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField)).clear();
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField)).sendKeys(password);

        Thread.sleep(400); // again small stability delay

        wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();
        Thread.sleep(400);
    }
}
