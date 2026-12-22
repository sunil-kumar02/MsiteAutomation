package com.snapdeal.qa.integration.testcases.api.GrowthApi;

import com.jayway.restassured.response.Response;
import com.snapdeal.qa.integration.config.Config;
import com.snapdeal.qa.integration.testcases.BaseTest;
import com.snapdeal.qa.integration.utils.GetTCDetails;
import com.snapdeal.qa.integration.utils.log4jclass;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.lang.reflect.Method;
import java.util.HashMap;

import static com.jayway.restassured.RestAssured.given;

public class GamesApiTestCases extends BaseTest {

    String gamesEndpoint = "10.42.22.167";
    String gamesURL = "http://sdplaystore-gameweb.stg.ops.snapdeal.io";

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
     * @Description: games reload api verification
     */
    @Test(enabled = true,priority = 0, description = "games reload api verification")
    public void gamesReloadCacheApi() {
        methodName = new Object() {
        }.getClass().getEnclosingMethod().getName();

        GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

        String reloadCacheApiPath = "/sdgames/cache/reload";

        //?type=ALL

        HashMap<String, String> requestHeader = new HashMap<String, String>();
        HashMap<String, String> queryParameters = new HashMap<String, String>();

        queryParameters.put("Type", "ALL");

        String apiURL = gamesURL + reloadCacheApiPath;

        Response response = given().headers(requestHeader).queryParams(queryParameters).get(apiURL);
        String responseText = response.asString();
                fn_logger_info("responseText:"+responseText);
        fn_logger_info(String.valueOf(response.getStatusCode()));
        Assert.assertEquals("200",String.valueOf(response.getStatusCode()));
        Assert.assertTrue(responseText.contains("\"message\":\"cache has been successfully reloaded\""));

    }

    /**
     * @author abhishek.verma05
     * @Description: positive case for sdgames API  /sdgames/user/transaction/debit
     */

    @Test(enabled = true,priority = 0, description = "positive case for sdgames API  /sdgames/user/transaction/debit")
    public void transactionDebit() {
        methodName = new Object() {
        }.getClass().getEnclosingMethod().getName();

        GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

        String debitPath = "/sdgames/user/transaction/debit";
        String userId = "VjUwIzA5NTRjNTc2LTcyZjctNDljYi1iZjk4LTBhMGZkZDRjYjM1OQ";
        HashMap<String, String> requestHeader = new HashMap<String, String>();
        HashMap<String, String> queryParameters = new HashMap<String, String>();
        requestHeader.put("Content-Type","application/json");
        String requestBody="{ \"coin\": 10, \"entityName\": \"string\", \"entityValue\": \"string\", \"imsId\": \""+userId+"\", \"program\": \"string\", \"requestProtocol\": \"string\", \"responseProtocol\": \"string\" }";
        String apiURL = gamesURL + debitPath;
        Response response = given().headers(requestHeader).body(requestBody).queryParams(queryParameters).post(apiURL);
        String responseText = response.asString();
        fn_logger_info("responseText:"+responseText);
        fn_logger_info(String.valueOf(response.getStatusCode()));
        fn_logger_info(response.getBody().toString());
    }

    /**
     * @author abhishek.verma05
     * @Description: positive case for sdgames API  /sdgames/user/transaction/revert
     */
    @Test(enabled = true,priority = 0, description = "positive case for sdgames API  /sdgames/user/transaction/revert")
    public void transactionRevert(){
        methodName = new Object() {
        }.getClass().getEnclosingMethod().getName();
        GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

        String revertPath = "/sdgames/user/transaction/revert";
        HashMap<String, String> requestHeader = new HashMap<String, String>();
        HashMap<String, String> queryParameters = new HashMap<String, String>();
        requestHeader.put("Content-Type","application/json");
        String requestBody="{ \"requestProtocol\": \"string\", \"responseProtocol\": \"string\", \"transactionCode\": \"string\" }";
        String apiURL = gamesURL + revertPath;
        Response response = given().headers(requestHeader).body(requestBody).queryParams(queryParameters).post(apiURL);
        String responseText = response.asString();
        fn_logger_info("responseText:"+responseText);
        fn_logger_info(String.valueOf(response.getStatusCode()));
        fn_logger_info(response.getBody().toString());

    }
    /**
     * @author abhishek.verma05
     * @Description: positive case for sdgames API getGame data for a user Id
     */
    @Test(enabled = true,priority = 0, description = "positive case for sdgames API getGame data for a user Id")
    public void getGameData(){
        methodName = new Object() {
        }.getClass().getEnclosingMethod().getName();
        GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

        String gameId="1001";
        String mode="A";
        String userId="VjUwIzA5NTRjNTc2LTcyZjctNDljYi1iZjk4LTBhMGZkZDRjYjM1OQ";
        String getGameDataPath = "/sdgames/gamezone/"+mode+"/game/"+gameId;
        HashMap<String, String> requestHeader = new HashMap<String, String>();
        HashMap<String, String> queryParameters = new HashMap<String, String>();
        queryParameters.put("userId", userId);
        String apiURL = gamesURL + getGameDataPath;
        Response response = given().headers(requestHeader).queryParams(queryParameters).get(apiURL);
        String responseText = response.asString();
        fn_logger_info("responseText:"+responseText);
        fn_logger_info(String.valueOf(response.getStatusCode()));
        fn_logger_info(response.getBody().toString());

    }
    /**
     * @author abhishek.verma05
     * @Description: positive case for a user gameZone Activity
     */
    @Test(enabled = true,priority = 0, description = "positive case for a user gameZone Activity")
    public void getGameZoneActivity(){
        methodName = new Object() {
        }.getClass().getEnclosingMethod().getName();
        GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());


        String mode="A";
        String userId="VjUwIzA5NTRjNTc2LTcyZjctNDljYi1iZjk4LTBhMGZkZDRjYjM1OQ";
        String getGameZoneActivityPath = "/sdgames/gamezone/"+mode;
        HashMap<String, String> requestHeader = new HashMap<String, String>();
        HashMap<String, String> queryParameters = new HashMap<String, String>();
        queryParameters.put("userId", userId);
        String apiURL = gamesURL + getGameZoneActivityPath;
        Response response = given().headers(requestHeader).queryParams(queryParameters).get(apiURL);
        String responseText = response.asString();
        fn_logger_info("responseText:"+responseText);
        fn_logger_info(String.valueOf(response.getStatusCode()));
        fn_logger_info(response.getBody().asString());

    }

    /**
     * @author abhishek.verma05
     * @Description: Health check for Gamezone server
     */
    @Test(enabled = true,priority = 0, description = "Health check for Gamezone server")
    public void healthCheckApi(){

        methodName = new Object() {
        }.getClass().getEnclosingMethod().getName();
        GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

        String healthCheckApiPath = "/sdgames/health";
        HashMap<String, String> requestHeader = new HashMap<String, String>();
        HashMap<String, String> queryParameters = new HashMap<String, String>();
        String apiURL = gamesURL + healthCheckApiPath;
        Response response = given().headers(requestHeader).queryParams(queryParameters).get(apiURL);
        String responseText = response.asString();
        fn_logger_info("responseText:"+responseText);
        fn_logger_info(String.valueOf(response.getStatusCode()));
        fn_logger_info(response.getBody().asString());

    }

    /**
     * @author abhishek.verma05
     * @Description: Verify gameZone Api for get all promo for a mode
     */
    @Test(enabled = true,priority = 0, description = "Verify gameZone Api for get all promo for a mode")
    public void getPromoByMode(){
        methodName = new Object() {
        }.getClass().getEnclosingMethod().getName();
        GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

        String mode="A";
        String getPromoByModePath = "/sdgames/promo/"+mode;
        HashMap<String, String> requestHeader = new HashMap<String, String>();
        HashMap<String, String> queryParameters = new HashMap<String, String>();
        String apiURL = gamesURL + getPromoByModePath;
        Response response = given().headers(requestHeader).queryParams(queryParameters).get(apiURL);
        String responseText = response.asString();
        fn_logger_info("responseText:"+responseText);
        fn_logger_info(String.valueOf(response.getStatusCode()));
        fn_logger_info(response.getBody().asString());

    }

    /**
     * @author abhishek.verma05
     * @Description: Verify Api to fetch all attached promo for a user
     * WIP
     */
    @Test(enabled = false,priority = 0, description = "Verify Api to fetch all attached promo for a user")
    public void attachPromoToUser(){
        methodName = new Object() {
        }.getClass().getEnclosingMethod().getName();
        GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

        String imsId = "VjUwIzA5NTRjNTc2LTcyZjctNDljYi1iZjk4LTBhMGZkZDRjYjM1OQ";
        String attachPromoToUserApiPath = "/sdgames/user/issuePromo";
        HashMap<String, String> requestHeader = new HashMap<String, String>();
        HashMap<String, String> queryParameters = new HashMap<String, String>();
        String apiURL = gamesURL + attachPromoToUserApiPath;
        requestHeader.put("Content-Type","application/json");
        String requestBody="{ \"appType\": \"string\", \"imsId\": \""+imsId+"\", \"message\": \"string\", \"mode\": \"string\", \"platform\": \"string\", \"promoCode\": \"string\", \"requestProtocol\": \"string\", \"responseProtocol\": \"string\", \"version\": \"string\" }";
        Response response = given().headers(requestHeader).body(requestBody).queryParams(queryParameters).post(apiURL);
        String responseText = response.asString();
        fn_logger_info("ResponseText:" + responseText);
        fn_logger_info(String.valueOf(response.getStatusCode()));
        Assert.assertEquals("200", String.valueOf(response.getStatusCode()));
    }

    /**
     * @author abhishek.verma05
     * @Description: Verify api to submit user Task event
     */
    @Test(enabled = false,priority = 0, description = "Verify api to submit user Task event")
    public void submitUserTaskEvent(){

        methodName = new Object() {
        }.getClass().getEnclosingMethod().getName();
        GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

        String imsId = "VjUwIzA5NTRjNTc2LTcyZjctNDljYi1iZjk4LTBhMGZkZDRjYjM1OQ";
        String submitUserTaskEventApiPath = "/sdgames/user/"+imsId+"/task/event";
        HashMap<String, String> requestHeader = new HashMap<String, String>();
        HashMap<String, String> queryParameters = new HashMap<String, String>();
        String apiURL = gamesURL + submitUserTaskEventApiPath;
        requestHeader.put("Content-Type","application/json");
        String requestBody="{ \"cookie\": \"string\", \"description\": \"string\", \"deviceType\": \"string\", \"gameZoneMode\": \"string\", \"os\": \"string\", \"requestProtocol\": \"string\", \"responseProtocol\": \"string\", \"taskId\": 0, \"taskType\": \"string\", \"version\": \"string\" }";
        Response response = given().headers(requestHeader).body(requestBody).queryParams(queryParameters).post(apiURL);
        String responseText = response.asString();
        fn_logger_info("ResponseText:" + responseText);
        fn_logger_info(String.valueOf(response.getStatusCode()));
        Assert.assertEquals("200", String.valueOf(response.getStatusCode()));
    }


    /**
     * @author abhishek.verma05
     * @Description: Verify gamezone Api to validate user game
     */
    @Test(enabled = true,priority = 0, description = "Verify gamezone Api to validate user game")
    public void validateUserGame(){
        methodName = new Object() {
        }.getClass().getEnclosingMethod().getName();
        GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

        String imsId = "VjUwIzA5NTRjNTc2LTcyZjctNDljYi1iZjk4LTBhMGZkZDRjYjM1OQ";
        String gameId="1001";
        String validateUserGametApiPath = "/sdgames/user/"+imsId+"/game/"+gameId+"/validate";
        HashMap<String, String> requestHeader = new HashMap<String, String>();
        HashMap<String, String> queryParameters = new HashMap<String, String>();
        String apiURL = gamesURL + validateUserGametApiPath;
        //requestHeader.put("Content-Type","application/json");
      //  String requestBody="{ \"cookie\": \"string\", \"description\": \"string\", \"deviceType\": \"string\", \"gameZoneMode\": \"string\", \"os\": \"string\", \"requestProtocol\": \"string\", \"responseProtocol\": \"string\", \"taskId\": 0, \"taskType\": \"string\", \"version\": \"string\" }";
        Response response = given().headers(requestHeader).queryParams(queryParameters).post(apiURL);
        String responseText = response.asString();
        fn_logger_info("ResponseText:" + responseText);
        fn_logger_info(String.valueOf(response.getStatusCode()));
        Assert.assertEquals("200", String.valueOf(response.getStatusCode()));
    }
    /**
     * @author abhishek.verma05
     * @Description: Verify gamezone Api to credit a game pack to user
     */
    @Test(enabled = true,priority = 0, description = "Verify gamezone Api to credit a game pack to user")
    public void creditGamePackForUser(){
        methodName = new Object() {
        }.getClass().getEnclosingMethod().getName();
        GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

        String imsId = "VjUwIzA5NTRjNTc2LTcyZjctNDljYi1iZjk4LTBhMGZkZDRjYjM1OQ";
        String gameId="1001";
        String validateUserGametApiPath = "/sdgames/user/"+imsId+"/game/pack";
        HashMap<String, String> requestHeader = new HashMap<String, String>();
        HashMap<String, String> queryParameters = new HashMap<String, String>();
        String apiURL = gamesURL + validateUserGametApiPath;
        requestHeader.put("Content-Type","application/json");
        String requestBody="{ \"gameId\": 1001, \"requestProtocol\": \"string\", \"responseProtocol\": \"string\" }";
        Response response = given().headers(requestHeader).body(requestBody).queryParams(queryParameters).post(apiURL);
        String responseText = response.asString();
        fn_logger_info("ResponseText:" + responseText);
        fn_logger_info(String.valueOf(response.getStatusCode()));
        Assert.assertEquals("200", String.valueOf(response.getStatusCode()));
    }

    /**
     * @author abhishek.verma05
     * @Description: Verify api to save user score for a game
     */

    @Test(enabled = true,priority = 0, description = "Verify api to save user score for a game")
    public void saveUserScoreForGame(){

        methodName = new Object() {
        }.getClass().getEnclosingMethod().getName();
        GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

        String imsId = "VjUwIzA5NTRjNTc2LTcyZjctNDljYi1iZjk4LTBhMGZkZDRjYjM1OQ";
        String gameId="1001";
        String saveUserScoreForGameApiPath = "/sdgames/user/"+imsId+"/game/score";
        HashMap<String, String> requestHeader = new HashMap<String, String>();
        HashMap<String, String> queryParameters = new HashMap<String, String>();
        String apiURL = gamesURL + saveUserScoreForGameApiPath;
        requestHeader.put("Content-Type","application/json");
        String requestBody="{ \"gameId\": 0, \"requestProtocol\": \"string\", \"responseProtocol\": \"string\", \"score\": 0, \"sessionId\": \"string\", \"state\": \"string\" }";
        Response response = given().headers(requestHeader).body(requestBody).queryParams(queryParameters).post(apiURL);
        String responseText = response.asString();
        fn_logger_info("ResponseText:" + responseText);
        fn_logger_info(String.valueOf(response.getStatusCode()));
        Assert.assertEquals("200", String.valueOf(response.getStatusCode()));
    }
}
