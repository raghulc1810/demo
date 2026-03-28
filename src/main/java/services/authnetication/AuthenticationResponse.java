package services.authnetication;

import io.qameta.allure.internal.shadowed.jackson.annotation.JsonIgnoreProperties;
import io.qameta.allure.internal.shadowed.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class AuthenticationResponse {

    /**
     * {
     *     "code": 401,
     *     "message": "Invalid credentials",
     *     "status": "unauthorized",
     *     "err_code_dcx": "000"
     * }
     */

    private String code;
    private String message;
    private String status;
    private String err_code_dcx;
}
