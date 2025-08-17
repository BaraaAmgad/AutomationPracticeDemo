package com.practiceautomation.test.login;

import com.practiceautomation.pageopjects.LoginPage;
import com.practiceautomation.pageopjects.SuccessfulLoginPage;
import com.practiceautomation.test.BaseTests;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class LoginTests extends BaseTests
{

    @Test(groups = {"positive", "regression","smoke"})
    public void testLogin()
    {
        logger.info("Starting TestLoginFunctionality");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.visit();
        SuccessfulLoginPage successfulLoginPage = loginPage.executeLogin("student","Password123");

        logger.info("Verify the login functionality");
        Assert.assertEquals(successfulLoginPage.getCurrentUrl(), "https://practicetestautomation.com/logged-in-successfully/");
        Assert.assertTrue(successfulLoginPage.getPageSource().contains("Congratulations student. You successfully logged in!"));
        Assert.assertTrue(successfulLoginPage.isLogoutButtonDisplayed());


    }
    @Parameters({"username","password","ExpectedError"})
    @Test(groups = {"negative", "regression"})
    public void negativeLoginTest(String username, String password, String ExpectedError)
    {
        logger.info("Starting negativeLoginTest");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.visit();
        loginPage.executeLogin(username,password);
        Assert.assertEquals(loginPage.getErrorMessage(),ExpectedError);


        //Type username incorrectUser into Username field
//        WebElement userNameInput= driver.findElement(By.id("username"));
//        logger.info("Typing Username" + username);
//        userNameInput.sendKeys(username);
//
//        //Type password Password123 into Password field
//        WebElement passwordInput = driver.findElement(By.id("password"));
//        logger.info("Typing password");
//        passwordInput.sendKeys(password);
//        //Push Submit button
//        WebElement submitButton= driver.findElement(By.id("submit"));
//        logger.info("Click submit button");
//        submitButton.click();

//        try {
//            Thread.sleep(2000);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
//
//        logger.info("Verify the negativeTest");
//        //Verify error message is displayed
//        WebElement errorMessage = driver.findElement(By.id("error"));
//        Assert.assertTrue(errorMessage.isDisplayed());
//
//        //Verify error message text is Your username is invalid!
//        String ActualError = errorMessage.getText();
//        Assert.assertEquals(ActualError,ExpectedError);
//

    }

}
