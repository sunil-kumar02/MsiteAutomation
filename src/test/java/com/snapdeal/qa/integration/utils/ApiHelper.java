package com.snapdeal.qa.integration.utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;




public class ApiHelper
{
        public static final String Content_Type="application/json";
        public static final String user_dir = System.getProperty("user.dir");
        public static final String separator = System.getProperty("file.separator");
        public static Properties prop;

        public ApiHelper() {
            try {
            	prop = new Properties();
                String properties_dir = user_dir + separator + "src" + separator + "test" + separator + "java" + separator + 
                		"com" + separator + "snapdeal" + separator + "qa" + separator + "integration" + separator + "config" + separator + "config.properties";
                FileInputStream ip = new FileInputStream(properties_dir);
                prop.load(ip);
            }catch (FileNotFoundException e) {
                e.printStackTrace();
            }catch (IOException e) {
                e.printStackTrace();
            }
        }

        public Response hitPostRequest(String APIUrl, String APIBody){
            Response response = null;
            try {
                RequestSpecBuilder builder = new RequestSpecBuilder();
                builder.setBody(APIBody);
                builder.setContentType(Content_Type);
                RequestSpecification requestSpec = builder.build();
                response = RestAssured.given().headers(prop.getProperty("keyName3"),prop.getProperty("value3"),prop.getProperty("keyName1"),prop.getProperty("value1") ,prop.getProperty("keyName2"),prop.getProperty("value2"), prop.getProperty("keyName4"),prop.getProperty("value4"))
                        .auth().oauth2(prop.getProperty("value4"))
                        .spec(requestSpec).when().post(APIUrl);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return response;
        }

        public Response hitGetRequest(String APIUrl){
            Response response = null;
            try {
                RequestSpecification httpReq = RestAssured.given();
                response = httpReq.headers(prop.getProperty("keyName1"),prop.getProperty("value1") ,prop.getProperty("keyName2"),prop.getProperty("value2")).get(APIUrl);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return response;
        }
}
