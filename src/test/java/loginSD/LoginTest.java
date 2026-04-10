package loginSD;
import org.testng.Assert;
import org.testng.annotations.Test;

import genericLibrary.BaseConfig;
import pageRepository.LoginPage;

public class LoginTest extends BaseConfig {
	
	
	 //Positive Test Case
    @Test(priority = 1)
    public void validLoginTest() {
    	LoginPage login = new LoginPage(driver);
    	
        login.getUsernameField().sendKeys("standard_user");
        login.getPasswordField().sendKeys("secret_sauce");
        login.getLoginButton().click();
        
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
  
    }
    
    //Negative Test - Invalid Username
    @Test(priority = 2)
    public void invalidUsernameTest() {
        LoginPage login = new LoginPage(driver);

        login.getUsernameField().sendKeys("invalid_user");
        login.getPasswordField().sendKeys("secret_sauce");
        login.getLoginButton().click();
        
        Assert.assertEquals(login.getErrorMsg().getText(),"Epic sadface: Username and password do not match any user in this service");
        	    

    }

    //Negative Test - Invalid Password
    @Test(priority = 3)
    public void invalidPasswordTest() {
        LoginPage login = new LoginPage(driver);

        login.getUsernameField().sendKeys("standard_user");
        login.getPasswordField().sendKeys("invalid");
        login.getLoginButton().click();
        
        Assert.assertEquals(login.getErrorMsg().getText(),"Epic sadface: Username and password do not match any user in this service");

    }
    
    //Empty Password Only
    @Test(priority = 4)
    public void emptyPasswordTest() {
        LoginPage login = new LoginPage(driver);

        login.getUsernameField().sendKeys("standard_user");
        login.getLoginButton().click();
        
        Assert.assertEquals(login.getErrorMsg().getText(),"Epic sadface: Password is required");
    }
    
    //Empty Username Only
    @Test(priority = 5)
    public void emptyUsernameTest() {
        LoginPage login = new LoginPage(driver);

        login.getPasswordField().sendKeys("secret_sauce");
        login.getLoginButton().click();  
        
        Assert.assertEquals(login.getErrorMsg().getText(),"Epic sadface: Username is required");
    }


    //Negative Test - Empty Fields
    @Test(priority = 6)
    public void emptyFieldsTest() {
        LoginPage login = new LoginPage(driver);

        login.getLoginButton().click();
        
        Assert.assertEquals(login.getErrorMsg().getText(),"Epic sadface: Username is required");

    }

}
