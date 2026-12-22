package com.snapdeal.qa.integration.testcases;

import static com.jayway.restassured.RestAssured.given;

import java.util.ArrayList;
import java.util.HashMap;

import com.snapdeal.qa.integration.pages.*;
import com.snapdeal.qa.integration.utils.*;
import org.json.JSONArray;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;


public class BUYFLOW extends BaseTest{

    HomePage hp;
    LoginPage lp;
    CheckOutPage cp;
    NewAddressPage np;
    PdpPage pdp;
    WebDriver driver1 = null;
    BuyFlow obj_BuyFlow;
    MyOrdersPage order_details;

    @BeforeClass
    public void abc() {
        GetTCDetails.setCurrentClassName2(this.getClass().getSimpleName());
    }

    @Test(enabled = true, priority = 0, description = "verify flow from homepage to order placed")
    public void verifybuyflow() throws Exception{


        methodName = new Object() {
        }.getClass().getEnclosingMethod().getName();

        GetTCDetails.setReportSubject("buyflow | ");
        GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());


        WebDriverWait wait = new WebDriverWait(myThreaddriver.get(), 10); // 10 seconds


        lp = new LoginPage(myThreaddriver.get(), baseURL, true);
        fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
        lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "7010960485", false);
        fn_logger_info("login successfull");

        pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
        fn_logger_info("landed on pdp");
        pdp.iconBuyNowFOrBuyFlow();
        fn_logger_info("landed on pdp");
        cp = new CheckOutPage(myThreaddriver.get());

        fn_logger_info("Address is present on Checkout Page");

        By codOption = By.xpath("//*[@class='pmode_cd accordion-section selected spc2']");
        wait.until(ExpectedConditions.elementToBeClickable(codOption)).click();
        fn_logger_info("COD option selected");

        By placeOrderButton = By.xpath("//button[contains(@class, 'sd-btn') and contains(@class, 'sd-btn--primary')]//span[text()='Place Order']");
        wait.until(ExpectedConditions.elementToBeClickable(placeOrderButton)).click();
        fn_logger_info("Clicked Place Order button");

        myThreaddriver.get().get("https://m.snapdeal.com/myorders");

        Thread.sleep(1000);

        fn_logger_info("naviagting to my order page ");

        By orderItem = By.xpath("//span[contains(@class,'productName') and contains(text(), 'Stitched')]");

        WebElement product = wait.until(ExpectedConditions.elementToBeClickable(orderItem));
        product.click();

        fn_logger_info("suborder page open");


        // ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", cancelBtn);


        By cancelBtn = By.xpath("//a[contains(@class, 'action-btn') and contains(@class, 'pre_cancel') and normalize-space(text())='Cancel Order']");
        WebElement cancelElement = wait.until(ExpectedConditions.elementToBeClickable(cancelBtn));
        cancelElement.click();

        fn_logger_info("cancel button clcik");

        Thread.sleep(1000);

        WebElement reasonElement = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@class=\" typography-body typography-color-title\"]")));
        reasonElement.click();
        fn_logger_info("Cancel reason selected");

        WebElement cancelButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@class='sd-btn--main-content ']")));
        cancelButton.click();
        fn_logger_info("Cancel order successful");









    }








}