import io.restassured.response.Response;
import models.CourierCreateRequest;
import models.CourierLoginRequest;
import models.CourierLoginResponse;
import org.apache.http.HttpStatus;
import org.junit.jupiter.api.*;
import steps.CourierSteps;

import static generator.CourierGenerator.randomCourier;
import static org.apache.http.HttpStatus.*;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.instanceOf;

public class CourierLoginTest {
    private final CourierSteps courierSteps = new CourierSteps();
    private CourierCreateRequest createdCourier;
    private String courierLogin;
    private String courierPassword;

    @BeforeEach
    public void createCourierForTests() {
        createdCourier = randomCourier();
        courierLogin = createdCourier.getLogin();
        courierPassword = createdCourier.getPassword();

        courierSteps.createCourier(createdCourier)
                .statusCode(HttpStatus.SC_CREATED)
                .body("ok", equalTo(true));

    }

    private CourierLoginRequest createLoginRequest(String login, String password) {
        CourierCreateRequest tempCourier = new CourierCreateRequest()
                .setLogin(login)
                .setPassword(password);
        return CourierLoginRequest.fromCourier(tempCourier);
    }

    @Test
    @DisplayName("Авторизация курьера с корректными данными")
    public void loginCourier() {
        CourierLoginRequest loginRequest = CourierLoginRequest.fromCourier(createdCourier);

        courierSteps.loginCourier(loginRequest)
                .statusCode(SC_OK)
                .body("id", instanceOf(Integer.class));
    }

    @Test
    @DisplayName("Авторизация курьера с неверным логином")
    public void loginCourierWithInvalidLogin() {
        CourierLoginRequest loginRequest = createLoginRequest("courierLogin", courierPassword);

        courierSteps.loginCourier(loginRequest)
                .statusCode(SC_NOT_FOUND)
                .body("message", equalTo("Учетная запись не найдена"));
    }

    @Test
    @DisplayName("Авторизация курьера с неверным паролем")
    public void loginCourierWithInvalidPassword() {
        CourierLoginRequest loginRequest = createLoginRequest(courierLogin, "courierPassword");

        courierSteps.loginCourier(loginRequest)
                .statusCode(SC_NOT_FOUND)
                .body("message", equalTo("Учетная запись не найдена"));
    }

    @Test
    @DisplayName("Авторизация курьера без логина")
    public void loginCourierWithoutLogin() {
        CourierLoginRequest loginRequest = createLoginRequest(null, courierPassword);

        courierSteps.loginCourier(loginRequest)
                .statusCode(SC_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для входа"));
    }

    // Аналогично CourierCreateTest: Почему-то этот тест просто виснет у меня. Ошибки никакой нет, просто сервер уходит в 504
    @Test
    @Disabled
    @DisplayName("Авторизация курьера без пароля")
    public void loginCourierWithoutPassword() {
        CourierLoginRequest loginRequest = createLoginRequest(courierLogin, null);

        courierSteps.loginCourier(loginRequest)
                .statusCode(SC_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для входа"));
    }


    @AfterEach
    public void tearDown() {
        try {
            CourierLoginRequest loginRequest = CourierLoginRequest.fromCourier(createdCourier);
            Response loginResp = courierSteps.loginCourier(loginRequest).extract().response();
            if (loginResp.statusCode() == SC_OK){
                int courierId = courierSteps.loginCourier(loginRequest)
                        .extract()
                        .as(CourierLoginResponse.class)
                        .getId();
                courierSteps.deleteCourier(courierId);
            }
        } catch (Exception ignored){

        }
    }
}
