package functionalUtil;

import io.restassured.response.Response;
import org.apache.http.HttpStatus;
import org.testng.Assert;
import services.authnetication.AuthenticationRequest;
import utils.AuthenticationApi;

import java.util.HashMap;
import java.util.Map;

public class AuthenticationFunctionalUtil {

    public void sendAuthentication(Map<String, Object> testData) {
        AuthenticationRequest authenticationRequest = new AuthenticationRequest();
        authenticationRequest.setEmail(testData.get("email").toString());
        authenticationRequest.setPassword(testData.get("password").toString());
        authenticationRequest.setPurpose("authenticate");
        authenticationRequest.setPe(false);
        authenticationRequest.setPiie(false);

        AuthenticationApi authenticationApi = new AuthenticationApi();
        Response response = authenticationApi.authenticateUser(authenticationRequest);
        testData.put("response", response);
    }
}
