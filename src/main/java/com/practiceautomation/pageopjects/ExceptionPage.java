package com.practiceautomation.pageopjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ExceptionPage extends BasePage
{
    private By addButtonLocator = By.id("add_btn");
    private By rowTwoLocator = By.xpath("//div[@id='row2']/input");
    private By rowOneLocator = By.xpath("//div[@id='row1']/input");
    private By saveOneButtonLocator = By.xpath("//div[@id='row1']/button[@name='Save']");
    private By saveTwoButtonLocator = By.xpath("//div[@id='row2']/button[@name='Save']");
    private By editButtonLocator = By.id("edit_btn");
    private By instructionsMsgLocator = By.id("instructions");
    private By SuccessMessage = By.id("confirmation");


    public ExceptionPage (WebDriver driver)
    {
        super(driver);
    }
    public void visit(){
        super.visit("https://practicetestautomation.com/practice-test-exceptions/");
    }
    public void pushAddButton(){
        driver.findElement(addButtonLocator).click();
    }
    public void pushEditButton(){
        driver.findElement(editButtonLocator).click();
    }
    public void pushSaveButton(){
        driver.findElement(saveOneButtonLocator).click();
    }
    public boolean isRowTwoDisplayedAfterWait(){
        return waitForIsDisDisplayed(rowTwoLocator);
    }
    public void enterFoodINRowTwo(String food){
        driver.findElement(rowTwoLocator).sendKeys(food);
    }
    public void enterFoodINRowOne(String food){
        WebElement row1Input = driver.findElement(rowOneLocator);
        row1Input.clear();
        row1Input.sendKeys(food);
    }
    public void saveRow2(){
        driver.findElement(saveTwoButtonLocator).click();
    }
    public void saveRow1(){
        driver.findElement(saveOneButtonLocator).click();
    }
    public String getSuccessMessage(){
        return waitForElement(SuccessMessage).getText();
    }
    public boolean isInstructionElementHiddenAfterWait(){
        return waitForIsHidden(instructionsMsgLocator);
    }


}
