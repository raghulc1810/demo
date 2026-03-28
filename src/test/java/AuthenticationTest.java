import base.BaseTest;
import functionalUtil.AuthenticationFunctionalUtil;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import services.authnetication.AuthenticationResponse;

import java.util.HashMap;
import java.util.Map;

public class AuthenticationTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][]{
                {"test@co.com", "test@123"}
        };
    }


    @Test(dataProvider = "loginData")
    public void verifyInvalidLoginTest(String email, String password) {
        Map<String, Object> testData = new HashMap<>();
        testData.put("email", email);
        testData.put("password", password);
        AuthenticationFunctionalUtil authenticationFunctionalUtil = new AuthenticationFunctionalUtil();
        authenticationFunctionalUtil.sendAuthentication(testData);
        Response response = (Response) testData.get("response");
        Assert.assertEquals(response.getStatusCode(), 401, "Authentication Failed");

        AuthenticationResponse authResponse = response.body().as(AuthenticationResponse.class);
        Assert.assertEquals(authResponse.getCode(), "401", "Authentication Failed");
        Assert.assertEquals(authResponse.getMessage(), "Invalid Credentials");
    }

}
