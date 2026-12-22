package com.snapdeal.qa.integration.testcases.api.GrowthApi;
import com.snapdeal.qa.integration.config.Config;
import com.snapdeal.qa.integration.driver.WebDriverBootStrap;
import com.snapdeal.qa.integration.testcases.BaseTest;
import com.snapdeal.qa.integration.utils.GetTCDetails;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import okhttp3.*;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.*;
import sun.text.resources.FormatData;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.HashMap;

public class QuizApiTestCases extends BaseTest {

    String coinsEndpoint = "10.42.22.167";
    String quizUri ;//= "http://sdplaystore-gameweb.stg.ops.snapdeal.io";

    @BeforeMethod(alwaysRun = true)
    @Parameters({ "environmentPlatform", "BrowserName","enableProxy"})
    @Override
    public void setup(@Optional("MsitePreprod") String environmentPlatform,@Optional("chrome") String BrowserName ,@Optional("false") boolean enableProxy, Method method) throws Exception {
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
        Config config =Config.getInstance();
       if(config.getDomain().equalsIgnoreCase("Production") || config.getDomain().contains("Preprod"))
           quizUri="http://sdplaystore-gameweb.stg.ops.snapdeal.io";
       else
           if(config.getDomain().contains("Stage"))
               quizUri="http://sdplaystore-gameweb.stg.ops.snapdeal.io";
    }
    /**
     * @author abhishek.verma05
     * @Description: get Quiz by Mode
     *
     * Request: http://sdplaystore-gameweb.stg.ops.snapdeal.io/sdgames/quiz/105/mode/B?userId=abhishek.verma05%40snapdeal.com
         String apiPath="/sdgames/quiz/105/mode/B";
     */
    @Test(enabled = true,priority = 0, description = "Get Quiz by Mode A 102 GAME")
    public void quizGetQuizByModeA102() {
        methodName = new Object() {
        }.getClass().getEnclosingMethod().getName();

        if(GetTCDetails.getReportSubject() == null)
            GetTCDetails.setReportSubject("Msite GrowthRegression Report | Proxy Server : ");
        GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

        //API

        RestAssured.baseURI=quizUri;
        Response response=RestAssured.given().
                pathParam("QuizMode","A").pathParam("quizId","102").
                queryParam("userId","abhishek.verma02@snapdeal.com").when()
                .get("/sdgames/quiz/{quizId}/mode/{QuizMode}");
        String responseText = response.asString();
        fn_logger_info("responseText:"+responseText);
        int attempts=response.then().extract().path("quizCategoryDto.attempts");
        /*Assert.assertTrue(attempts>0,"Attempts are zero");
        String message=response.then().extract().path("message");
        Assert.assertTrue(!message.equalsIgnoreCase("User has no attempts left for this quiz"));
       */ fn_logger_info(String.valueOf(response.getStatusCode()));
        Assert.assertEquals("200",String.valueOf(response.getStatusCode()));
    }

    @Test(enabled = true,priority = 0, description = "Get Quiz by Mode B 101 GAME")
    public void quizGetQuizByModeB101() {
        methodName = new Object() {
        }.getClass().getEnclosingMethod().getName();

        GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

        //API

        RestAssured.baseURI=quizUri;
        Response response=RestAssured.given().
                pathParam("QuizMode","B").pathParam("quizId","101").
                queryParam("userId","abhishek.verma05@snapdeal.com").when()
                .get("/sdgames/quiz/{quizId}/mode/{QuizMode}");

        String responseText = response.asString();
        fn_logger_info("responseText:"+responseText);

        /*int attempts=response.then().extract().path("quizCategoryDto.attempts");
        Assert.assertTrue(attempts>0,"Attempts are zero");
        String message=response.then().extract().path("message");
        Assert.assertTrue(!message.equalsIgnoreCase("User has no attempts left for this quiz"));
*/
        fn_logger_info(String.valueOf(response.getStatusCode()));
        Assert.assertEquals("200",String.valueOf(response.getStatusCode()));
    }


    @Test(enabled = true,priority = 0, description = "Get Quiz by Mode B 103 GAME")
    public void quizGetQuizByModeB103() {
        methodName = new Object() {
        }.getClass().getEnclosingMethod().getName();

        GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

        //API

        RestAssured.baseURI=quizUri;
        Response response=RestAssured.given().
                pathParam("QuizMode","B").pathParam("quizId","103").
                queryParam("userId","abhishek.verma02@snapdeal.com").when()
                .get("/sdgames/quiz/{quizId}/mode/{QuizMode}");

        String responseText = response.asString();
        fn_logger_info("responseText:"+responseText);

/*
        int attempts=response.then().extract().path("quizCategoryDto.attempts");
        Assert.assertTrue(attempts>0,"Attempts are zero");
        String message=response.then().extract().path("message");
        Assert.assertTrue(!message.equalsIgnoreCase("User has no attempts left for this quiz"));
*/

        fn_logger_info(String.valueOf(response.getStatusCode()));
        Assert.assertEquals("200",String.valueOf(response.getStatusCode()));
    }

    @Test(enabled = false,priority = 0, description = "Get Quiz by Mode B 104 GAME")
    public void quizGetQuizByModeB104() {
        methodName = new Object() {
        }.getClass().getEnclosingMethod().getName();

        GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

        //API

        RestAssured.baseURI=quizUri;
        Response response=RestAssured.given().
                pathParam("QuizMode","B").pathParam("quizId","104").
                queryParam("userId","abhishek.verma02@snapdeal.com").when()
                .get("/sdgames/quiz/{quizId}/mode/{QuizMode}");

        String responseText = response.asString();
        fn_logger_info("responseText:"+responseText);

/*
        int attempts=response.then().extract().path("quizCategoryDto.attempts");
        Assert.assertTrue(attempts>0,"Attempts are zero");
        String message=response.then().extract().path("message");
        Assert.assertTrue(!message.equalsIgnoreCase("User has no attempts left for this quiz"));
*/

        fn_logger_info(String.valueOf(response.getStatusCode()));
        Assert.assertEquals("200",String.valueOf(response.getStatusCode()));
    }

    @Test(enabled = false,priority = 0, description = "Get Quiz by Mode B 105 GAME")
    public void quizGetQuizByModeB105() {
        methodName = new Object() {
        }.getClass().getEnclosingMethod().getName();

        GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

        //API

        RestAssured.baseURI=quizUri;
        Response response=RestAssured.given().
                pathParam("QuizMode","B").pathParam("quizId","105").
                queryParam("userId","abhishek.verma02@snapdeal.com").when()
                .get("/sdgames/quiz/{quizId}/mode/{QuizMode}");

        String responseText = response.asString();
        fn_logger_info("responseText:"+responseText);

/*
        int attempts=response.then().extract().path("quizCategoryDto.attempts");
        Assert.assertTrue(attempts>0,"Attempts are zero");
        String message=response.then().extract().path("message");
        Assert.assertTrue(!message.equalsIgnoreCase("User has no attempts left for this quiz"));
*/

        fn_logger_info(String.valueOf(response.getStatusCode()));
        Assert.assertEquals("200",String.valueOf(response.getStatusCode()));
    }
    @Test(enabled = false,priority = 0, description = "Submit answer for a quiz")
    public void submitQuizAnswer() {
        methodName = new Object() {
        }.getClass().getEnclosingMethod().getName();

       GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

        //API

        RestAssured.baseURI=quizUri;
        Response response=RestAssured.given().
                pathParam("QuizMode","A").pathParam("quizId","102").
                queryParam("userId","abhishek.verma05@snapdeal.com")
                .get("/sdgames/quiz/{quizId}/mode/{QuizMode}");

        String responseText = response.asString();
        fn_logger_info("responseText:"+responseText);
        fn_logger_info(String.valueOf(response.getStatusCode()));
        Assert.assertEquals("200",String.valueOf(response.getStatusCode()));
    }


    @Test(enabled = true,priority = 0, description = "Validate and start quiz")
    public void validateAndStartQuiz(){

        methodName = new Object() {
        }.getClass().getEnclosingMethod().getName();

        GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
        RestAssured.baseURI=quizUri;

        String requestBody="{\n" +
                "  \"mode\": \"B\",\n" +
                "  \"requestProtocol\": \"string\",\n" +
                "  \"responseProtocol\": \"string\",\n" +
                "  \"userId\": \"abhishek.verma05@snapdeal.com\"\n" +
                "}";

        Response response=RestAssured.given().
                pathParam("quizId","101").
                headers("Content-Type","application/json").body(requestBody)
                .post("/sdgames/quiz/{quizId}/validateAndStart");
        String responseText = response.asString();
        System.out.println(responseText);
        fn_logger_info("responseText:"+responseText);
        fn_logger_info(String.valueOf(response.getStatusCode()));
        Assert.assertEquals("200",String.valueOf(response.getStatusCode()));

    }

    @Test(enabled = true,priority = 0, description = "Get all Quiz by Mode A for a user")
    public void quizGetQuizsByMode() {
        methodName = new Object() {
        }.getClass().getEnclosingMethod().getName();

        GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

        //API
        RestAssured.baseURI=quizUri;
        Response response=RestAssured.given().
                pathParam("QuizMode","A").
                queryParam("userId","abhishek.verma05@snapdeal.com")
                .get("/sdgames/quiz/mode/{QuizMode}");

        String responseText = response.asString();
        fn_logger_info("responseText:"+responseText);
        fn_logger_info(String.valueOf(response.getStatusCode()));
        Assert.assertEquals("200",String.valueOf(response.getStatusCode()));
    }

    @Test(enabled = true,priority = 0, description = "Get all Quiz by Mode B for a user")
    public void quizGetQuizsByModeB() {
        methodName = new Object() {
        }.getClass().getEnclosingMethod().getName();

        GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

        //API
        RestAssured.baseURI=quizUri;
        Response response=RestAssured.given().
                pathParam("QuizMode","B").
                queryParam("userId","abhishek.verma05@snapdeal.com")
                .get("/sdgames/quiz/mode/{QuizMode}");

        String responseText = response.asString();
        fn_logger_info("responseText:"+responseText);
        fn_logger_info(String.valueOf(response.getStatusCode()));
        Assert.assertEquals("200",String.valueOf(response.getStatusCode()));
    }

    @Test(enabled = true,priority = 0, description = "Validate user state api")
    public void getUserState(){
        methodName = new Object() {
        }.getClass().getEnclosingMethod().getName();
        GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

        //API

        RestAssured.baseURI=quizUri;
        Response response=RestAssured.given().
                queryParam("userId","abhishek.verma05@snapdeal.com")
                .get("/sdgames/quiz/user/stats");

        String responseText = response.asString();
        fn_logger_info("responseText:"+responseText);
        fn_logger_info(String.valueOf(response.getStatusCode()));
        Assert.assertEquals("200",String.valueOf(response.getStatusCode()));

    }

    @Test(enabled = true,priority = 0, description = "Validate read flash pogs ")
    public void  readFlashPogFromFile() throws IOException {
        methodName = new Object() {
        }.getClass().getEnclosingMethod().getName();
        GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

        //API
        String filepath=System.getProperty("user.dir")+"/SuiteXmls/BrokenLinks.xml";
       // File file=new File(filepath);

        RestAssured.baseURI=quizUri;


//        RequestBody requestBody=
//                        RequestBody.create(MediaType.parse("application/octet-stream"),
//                                new File("/home/abhishek/Documents/FE-MsiteTestSuite/SuiteXmls/Regression2.xml"));
//
//
//        Response response=RestAssured.given().multiPart(new File("/home/abhishek/Documents/FE-MsiteTestSuite/SuiteXmls/Regression2.xml")).post("/sdgames/quiz/uploadQuestions")
//        Response response = RestAssured.given().
//                header("Content-Type", "multipart/form-data;boundary=*****")
//                .header("accept","*/*").body(file)
//                .when().post("/sdgames/quiz/uploadQuestions");
//        String responseText = response.asString();
//        System.out.println(responseText);
//        fn_logger_info("responseText:"+responseText);
//        fn_logger_info(String.valueOf(response.getStatusCode()));
//        Assert.assertEquals("200",String.valueOf(response.getStatusCode()));


        OkHttpClient client = new OkHttpClient().newBuilder()
                .build();
        MediaType mediaType = MediaType.parse("multipart/form-data");

        RequestBody body = new MultipartBody.Builder().setType(MultipartBody.FORM)
                .addFormDataPart("file","Regression.xml",
                        RequestBody.create(MediaType.parse("application/octet-stream"),
                                new File(filepath)))
                .build();
        Request request = new Request.Builder()
                .url("http://sdplaystore-gameweb.stg.ops.snapdeal.io/sdgames/quiz/uploadQuestions")
                .method("POST", body)
                .addHeader("accept", "*/*")
                .addHeader("Content-Type", "multipart/form-data")
                .build();
        okhttp3.Response response = client.newCall(request).execute();
        String responseText = response.message();
      System.out.println(responseText);
        fn_logger_info("responseText:"+responseText);
      fn_logger_info(String.valueOf(response.code()));
       Assert.assertEquals("200",String.valueOf(response.code()));
    }
}
