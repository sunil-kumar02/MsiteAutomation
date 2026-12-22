package com.snapdeal.qa.integration.testcases.api.GrowthApi;

import com.jayway.restassured.response.Response;
import com.snapdeal.qa.integration.config.Config;
import com.snapdeal.qa.integration.testcases.BaseTest;
import com.snapdeal.qa.integration.utils.GetTCDetails;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Random;
import java.util.UUID;

import static com.jayway.restassured.RestAssured.given;

public class CoinsApiTestCases extends BaseTest {

    String coinsEndpoint = "10.42.22.167";
    String coinsURL = "http://sdplaystore-coinweb.stg.ops.snapdeal.io";

    @BeforeMethod(alwaysRun = true)
    @Parameters({ "environmentPlatform", "BrowserName","enableProxy"})
    @Override
    public void setup(@Optional("MsitePreprod") String environmentPlatform, @Optional("chrome") String BrowserName , @Optional("false") boolean enableProxy, Method method) throws Exception {
        //  super.setup(environmentPlatform, BrowserName, enableProxy, method);
        this.baseEnableProxy=enableProxy;
        environment=environmentPlatform;
        Config config = Config.getInstance();
        baseURL = config.getConfig("baseURL" , environment , true);
        GetTCDetails.setbaseURL(baseURL);
    }

    @AfterMethod(alwaysRun = true)
    @Override
    public void FailureScreenshot(ITestResult result) {
        //no need for screenshot in Api Validation
    }


    @BeforeClass
    public void abc() {
        GetTCDetails.setCurrentClassName2(this.getClass().getSimpleName());
    }
    /**
     * @author abhishek.verma05
     * @Description: Coins Api for getting transactions by request ID
     */
    @Test(enabled = true,priority = 0, description = "Coins Api for getting transactions by request ID")
    public void coinsGetTransactionByRequestId() {
        methodName = new Object() {
        }.getClass().getEnclosingMethod().getName();

        if(GetTCDetails.getReportSubject() == null)
        GetTCDetails.setReportSubject("Msite GrowthRegression Report | Proxy Server : ");

        GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
        String requestId="3cd2a157-4696-4f77-b8a6-579ffd8c6689";
        String apiPath = "/sdcoins/user/transaction/"+requestId+"/status";
        HashMap<String, String> requestHeader = new HashMap<String, String>();
        HashMap<String, String> queryParameters = new HashMap<String, String>();
        queryParameters.put("type", "ALL");
        String apiURL = coinsURL + apiPath;
        Response response = given().headers(requestHeader).queryParams(queryParameters).get(apiURL);
        String responseText = response.asString();
        fn_logger_info("responseText:"+responseText);
        fn_logger_info(String.valueOf(response.getStatusCode()));
        Assert.assertEquals("200",String.valueOf(response.getStatusCode()));
        Assert.assertTrue(responseText.contains("\"transaction\":{\"id\":2811,\"coins\":100,\"type\":\"CREDIT\",\"time\":1599548157000,\"detail\":\"Welcome Bonus\"}"));
    }
    /**
     * @author abhishek.verma05
     * @Description: Get Coins balance for a UserId
     */
    @Test(enabled = true,priority = 0,description = "Get Coins balance for a UserId")
    public void coinsGetBalance() {
        methodName = new Object() {
        }.getClass().getEnclosingMethod().getName();

        GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

        String userId="VjUwIzA5NTRjNTc2LTcyZjctNDljYi1iZjk4LTBhMGZkZDRjYjM1OQ";
        String apiPath = "/sdcoins/users/"+userId+"/coins";
        HashMap<String, String> requestHeader = new HashMap<String, String>();
        HashMap<String, String> queryParameters = new HashMap<String, String>();
        queryParameters.put("type", "ALL");
        String apiURL = coinsURL + apiPath;
        Response response = given().headers(requestHeader).queryParams(queryParameters).get(apiURL);
        String responseText = response.asString();
        fn_logger_info("responseText:"+responseText);
        fn_logger_info(String.valueOf(response.getStatusCode()));
        Assert.assertEquals("200",String.valueOf(response.getStatusCode()));
        Assert.assertTrue(responseText.contains("\"message\":\"success\",\"userId\":\"VjUwIzA5NTRjNTc2LTcyZjctNDljYi1iZjk4LTBhMGZkZDRjYjM1OQ\",\"balance\":"));
    }

    /**
     * @author abhishek.verma05
     * @Description: Verify Api to Add coins to the user id using creditBalance
     */
    @Test(enabled = true,priority = 0,description = "Verify Api to Add coins to the user id using creditBalance")
    public void coinsCreditBalance() {
        methodName = new Object() {
        }.getClass().getEnclosingMethod().getName();

        GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
        String userId = "VjUwIzA5NTRjNTc2LTcyZjctNDljYi1iZjk4LTBhMGZkZDRjYjM1OQ";
        String apiPath = "/sdcoins/users/" + userId + "/coins/credit";
        HashMap<String, String> requestHeader = new HashMap<String, String>();
        HashMap<String, String> queryParameters = new HashMap<String, String>();
        queryParameters.put("userId", "VjUwIzA5NTRjNTc2LTcyZjctNDljYi1iZjk4LTBhMGZkZDRjYjM1OQ");
        requestHeader.put("Content-Type","application/json");
        String requestBody="{\"coinCount\":10,\"sourceId\":\"G1\",\"sourceType\":\"Game10\",\"sourceDetail\":\"YesBank\",\"expiry\":\"2021-12-30\",\"transactionRequestId\":\""+gethexaString()+"\"}";

        String apiURL = coinsURL + apiPath;
        Response response = given().headers(requestHeader).body(requestBody).queryParams(queryParameters).post(apiURL);
        String responseText = response.asString();
        fn_logger_info("ResponseText:" + responseText);
        fn_logger_info(String.valueOf(response.getStatusCode()));
        Assert.assertEquals("200", String.valueOf(response.getStatusCode()));
        Assert.assertTrue(responseText.contains("\"message\":\"success\",\"userId\":\"VjUwIzA5NTRjNTc2LTcyZjctNDljYi1iZjk4LTBhMGZkZDRjYjM1OQ\",\"balance\""));
    }

    public String gethexaString(){
        Long.toHexString(Double.doubleToLongBits(Math.random()));
        UUID.randomUUID().toString();
        String hex= random(32,0,0, true , true, (char[])null, new Random());
        fn_logger_info(hex);
        return hex;
    }
    /**
     * @author abhishek.verma05
     * @Description: Verify Api to debit coins from the user id using debitBalance api
     */
    @Test(enabled = true,priority = 0,description = "Verify Api to debit coins from the user id using debitBalance api")
    public void coinsDebitBalance() {
        methodName = new Object() {
        }.getClass().getEnclosingMethod().getName();

        GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

        String userId = "VjUwIzA5NTRjNTc2LTcyZjctNDljYi1iZjk4LTBhMGZkZDRjYjM1OQ";
        String apiPath = "/sdcoins/users/" + userId + "/coins/debit";
        HashMap<String, String> requestHeader = new HashMap<String, String>();
        HashMap<String, String> queryParameters = new HashMap<String, String>();
        queryParameters.put("userId", "VjUwIzA5NTRjNTc2LTcyZjctNDljYi1iZjk4LTBhMGZkZDRjYjM1OQ");
        requestHeader.put("Content-Type","application/json");
        String requestBody="{\"coinCount\":10,\"sourceId\":\"G1\",\"sourceType\":\"Game10\",\"sourceDetail\":\"YesBank\",\"expiry\":\"2020-10-30\",\"transactionRequestId\":\""+gethexaString()+"\"}";

        String apiURL = coinsURL + apiPath;
        Response response = given().headers(requestHeader).body(requestBody).queryParams(queryParameters).post(apiURL);
        String responseText = response.asString();
        fn_logger_info("ResponseText:" + responseText);
        fn_logger_info(String.valueOf(response.getStatusCode()));
        Assert.assertEquals("200", String.valueOf(response.getStatusCode()));
        Assert.assertTrue(responseText.contains("\"message\":\"success\",\"userId\":\"VjUwIzA5NTRjNTc2LTcyZjctNDljYi1iZjk4LTBhMGZkZDRjYjM1OQ\",\"balance\""));
    }

    /**
     * @author abhishek.verma05
     * @Description: Verify Api to get Transaction History
     */
    @Test(enabled=true,priority = 0,description = "Verify Api to get Transaction History")
    public void coinsGetTransactionHistory(){
        methodName = new Object() {
        }.getClass().getEnclosingMethod().getName();

        GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

        String userId = "VjUwIzA5NTRjNTc2LTcyZjctNDljYi1iZjk4LTBhMGZkZDRjYjM1OQ";
        String apiPath = "/sdcoins/users/" + userId + "/coins/transactions";
        HashMap<String, String> requestHeader = new HashMap<String, String>();
        HashMap<String, String> queryParameters = new HashMap<String, String>();
        queryParameters.put("page","1");
        queryParameters.put("size","10");
        String apiURL = coinsURL + apiPath;
        Response response = given().headers(requestHeader).queryParams(queryParameters).get(apiURL);
        String responseText = response.asString();
        fn_logger_info("ResponseText:" + responseText);
        fn_logger_info(String.valueOf(response.getStatusCode()));
        Assert.assertEquals("200", String.valueOf(response.getStatusCode()));
        Assert.assertTrue(responseText.contains("\"message\":\"success\",\"transactions\":[{\"id\":"));

    }
    /**
     * @author abhishek.verma05
     * @Description: Cache sync for coins
     */
    @Test(enabled=true,priority = 0,description = "Cache sync for coins")
    public void coinsSyncCache(){
        methodName = new Object() {
        }.getClass().getEnclosingMethod().getName();

        GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

        String userId = "VjUwIzA5NTRjNTc2LTcyZjctNDljYi1iZjk4LTBhMGZkZDRjYjM1OQ";
        String apiPath = "/sdcoins/users/sync";
        HashMap<String, String> requestHeader = new HashMap<String, String>();
        HashMap<String, String> queryParameters = new HashMap<String, String>();
        String apiURL = coinsURL + apiPath;
        requestHeader.put("Content-Type","application/json");
        String requestBody="[\"VjUwIzA5NTRjNTc2LTcyZjctNDljYi1iZjk4LTBhMGZkZDRjYjM1OQ\"]";
        Response response = given().headers(requestHeader).body(requestBody).queryParams(queryParameters).post(apiURL);
        String responseText = response.asString();
        fn_logger_info("ResponseText:" + responseText);
        fn_logger_info(String.valueOf(response.getStatusCode()));
        Assert.assertEquals("200", String.valueOf(response.getStatusCode()));
    }

    public static String random(int count, int start, int end, boolean letters, boolean numbers, char[] chars, Random random) {
        if (count == 0) {
            return "";
        } else if (count < 0) {
            throw new IllegalArgumentException("Requested random string length " + count + " is less than 0.");
        } else {
            if (start == 0 && end == 0) {
                end = 123;
                start = 32;
                if (!letters && !numbers) {
                    start = 0;
                    end = 2147483647;
                }
            }

            char[] buffer = new char[count];
            int gap = end - start;

            while(true) {
                while(true) {
                    while(count-- != 0) {
                        char ch;
                        if (chars == null) {
                            ch = (char)(random.nextInt(gap) + start);
                        } else {
                            ch = chars[random.nextInt(gap) + start];
                        }

                        if (letters && Character.isLetter(ch) || numbers && Character.isDigit(ch) || !letters && !numbers) {
                            if (ch >= '\udc00' && ch <= '\udfff') {
                                if (count == 0) {
                                    ++count;
                                } else {
                                    buffer[count] = ch;
                                    --count;
                                    buffer[count] = (char)('\ud800' + random.nextInt(128));
                                }
                            } else if (ch >= '\ud800' && ch <= '\udb7f') {
                                if (count == 0) {
                                    ++count;
                                } else {
                                    buffer[count] = (char)('\udc00' + random.nextInt(128));
                                    --count;
                                    buffer[count] = ch;
                                }
                            } else if (ch >= '\udb80' && ch <= '\udbff') {
                                ++count;
                            } else {
                                buffer[count] = ch;
                            }
                        } else {
                            ++count;
                        }
                    }

                    return new String(buffer);
                }
            }
        }
    }
}
