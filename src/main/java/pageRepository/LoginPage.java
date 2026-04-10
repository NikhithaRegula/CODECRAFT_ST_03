package pageRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	@FindBy(id = "user-name")
	private WebElement UsernameField;

	
	@FindBy(id = "password")
	private WebElement PasswordField;

	
	@FindBy(id = "login-button")
	private WebElement LoginButton;
	
	@FindBy(xpath = "//h3[@data-test='error']")
	private WebElement ErrorMsg;
	
	
	
	// 2. Initialization via constructor

	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	// 3. Utilization via getters & setters

	public WebElement getUsernameField() {
		return UsernameField;
	}

	public WebElement getPasswordField() {
		return PasswordField;
	}

	public WebElement getLoginButton() {
		return LoginButton;
	}
	
	public WebElement getErrorMsg() {
		return ErrorMsg;
	}

	
	

}
