package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	private By usernameField = By.name("username");
    private By passwordField = By.name("password");
    private By loginButton = By.cssSelector("button[type='submit']");
    private By dashboardHeader = By.cssSelector("h6.oxd-text--h6"); 
    
	private WebDriver driver;
	public LoginPage(WebDriver driver2) {
	}
	public By getUsernameField() {
		return usernameField;
	}
	public void setUsernameField(By usernameField) {
		driver.findElement(usernameField).clear(); 
		driver.findElement(usernameField).sendKeys();
	}
	
	public By getPasswordField() {
		return passwordField;
	}
	public void setPasswordField(By passwordField) {
		this.passwordField = passwordField;
	}
	public By getLoginButton() {
		return loginButton;
	}
	public void setLoginButton(By loginButton) {
		this.loginButton = loginButton;
	}
	public By getDashboardHeader() {
		return dashboardHeader;
	}
	public void setDashboardHeader(By dashboardHeader) {
		this.dashboardHeader = dashboardHeader;
	}
	public void enterpassword(String string) {
		
	
	}
	public void enterUsername(String string) {
	}	
	}
