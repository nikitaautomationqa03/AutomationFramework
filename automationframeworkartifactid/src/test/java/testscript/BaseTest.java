package testscript;

import pageobject.LoginPageObject;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseTest {

	public static void main(String[] args) {
    WebDriver driver = new ChromeDriver();

    LoginPageObject lpo = new LoginPageObject(driver);
    lpo.openLoginPage();
    lpo.enterUnandPw("user@gmail.com","Admin@123");

	}

}
