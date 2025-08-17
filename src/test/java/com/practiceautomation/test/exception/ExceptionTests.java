package com.practiceautomation.test.exception;

import com.practiceautomation.pageopjects.ExceptionPage;
import com.practiceautomation.test.BaseTests;
import org.testng.Assert;
import org.testng.annotations.Test;


public class ExceptionTests extends BaseTests
{
   @Test
   public void noSuchElementExpTest()
   {
       ExceptionPage exceptionPage = new ExceptionPage(driver);
       exceptionPage.visit();
       exceptionPage.pushAddButton();
       Assert.assertTrue(exceptionPage.isRowTwoDisplayedAfterWait(),"Row 2 input Field is not Displayed");

//       WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//       WebElement addButton = driver.findElement(By.id("add_btn"));
//       addButton.click();
//
//       WebElement RowTwo =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='row2']/input")));
//       Assert.assertTrue(RowTwo.isDisplayed(),"Row 2 input Field is not Displayed");
   }
   @Test
   public void TimeoutExpTest ()
   {
       ExceptionPage exceptionPage = new ExceptionPage(driver);
       exceptionPage.visit();
       exceptionPage.pushAddButton();
       Assert.assertTrue(exceptionPage.isRowTwoDisplayedAfterWait(),"Row 2 input Field is not Displayed");

       //Click Add button
//       WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//       WebElement addButton = driver.findElement(By.id("add_btn"));
//       addButton.click();
//
//       //Wait for 3 seconds for the second input field to be displayed
//       WebElement RowTwo =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='row2']/input")));
//
//       //Verify second input field is displayed
//       Assert.assertTrue(RowTwo.isDisplayed(),"Row 2 input Field is not Displayed");

   }
    @Test
    public void elementNotInteractableTest()
    {
        ExceptionPage exceptionPage = new ExceptionPage(driver);
        exceptionPage.visit();
        exceptionPage.pushAddButton();
        exceptionPage.isRowTwoDisplayedAfterWait();
        exceptionPage.enterFoodINRowTwo("Sushi");
        exceptionPage.saveRow2();
        Assert.assertEquals(exceptionPage.getSuccessMessage(),"Row 2 was saved","Message is not as expected");


//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        WebElement addButton = driver.findElement(By.id("add_btn"));
//        addButton.click();
//
//        WebElement RowTwo =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='row2']/input")));
//        Assert.assertTrue(RowTwo.isDisplayed(),"Row 2 input Field is not Displayed");
//        RowTwo.sendKeys("see food");
//
//        WebElement SaveButton = driver.findElement(By.xpath("//div[@id='row2']/button[@name='Save']"));
//        SaveButton.click();
//
//        WebElement SuccessMessage =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("confirmation")));
//        String actualMessage = SuccessMessage.getText();
//        String expectedMessage = "Row 2 was saved";
//
//        //Verify second input field is displayed
//        Assert.assertEquals(actualMessage,expectedMessage, "Message is not as expected");
    }
    @Test
    public void invalidElementStateExceptionTest()
    {
        ExceptionPage exceptionPage = new ExceptionPage(driver);
        exceptionPage.visit();
        exceptionPage.pushEditButton();
        exceptionPage.enterFoodINRowOne("Sushi");
        exceptionPage.saveRow1();
        Assert.assertEquals(exceptionPage.getSuccessMessage(),"Row 1 was saved","Message is not as expected");

//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        WebElement editBtn = driver.findElement(By.id("edit_btn"));
//        editBtn.click();
//        WebElement RowOne = driver.findElement(By.xpath("//div[@id='row1']/input"));
//        RowOne.clear();
//        RowOne.sendKeys("Burger");
//
//            WebElement SaveButton = driver.findElement(By.xpath("//div[@id='row1']/button[@name='Save']"));
//            SaveButton.click();
//
//            WebElement SuccessMessage =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("confirmation")));
//            String actualMessage = SuccessMessage.getText();
//            String expectedMessage = "Row 1 was saved";
    }
    @Test
    public void staleElementReferenceExceptionTest()
    {
        ExceptionPage exceptionPage = new ExceptionPage(driver);
        exceptionPage.visit();
        exceptionPage.pushAddButton();
        Assert.assertTrue(exceptionPage.isInstructionElementHiddenAfterWait(), "Instructions text is still displayed");



//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        WebElement instructions = driver.findElement(By.id("instructions"));
//
//        WebElement addBtn = driver.findElement(By.id("add_btn"));
//        addBtn.click();
//
//        Assert.assertTrue(wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("instructions"))),"instructions is not displayed");


    }
}

