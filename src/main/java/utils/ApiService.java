package utils;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import services.authnetication.AuthenticationRequest;

import java.util.Map;

public class ApiService {

    public Response execute(Method method, Map<String, Object> headers, AuthenticationRequest body, String path) {
        RestAssured.baseURI = "https://api.coindcx.com";
        Response response = null;
        switch (method) {
            case GET:
                response = RestAssured.given()
                        .headers(headers)
                        .get(path)
                        .then().extract().response();
                response.then().log().all();
                break;
            case POST:
                response = RestAssured.given()
                        .headers(headers)
                        .body(body)
                        .post(path)
                        .then().extract().response();
                response.then().log().all();
                break;
        }
        return response;
    }
}
