package utils;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.Method;
import io.restassured.internal.RequestSpecificationImpl;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import services.authnetication.AuthenticationRequest;

import java.util.HashMap;
import java.util.Map;

public class AuthenticationApi {

    public static String AUTHENTICATE = "/api/v3/authenticate";

    public Response authenticateUser(AuthenticationRequest authenticationRequest) {
        Map<String,Object> headers = new HashMap<>();
        headers.put("content-type", "application/json");
        headers.put("x-source", "web");

        ApiService apiService = new ApiService();
        return apiService.execute(Method.POST, headers, authenticationRequest, AUTHENTICATE);
    }
}
