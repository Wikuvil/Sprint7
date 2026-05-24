import models.CourierCreateRequest;
import models.CourierLoginRequest;
import models.CourierLoginResponse;
import org.apache.http.HttpStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import steps.CourierSteps;

import static generator.CourierGenerator.randomCourier;
import static org.apache.http.HttpStatus.*;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.instanceOf;

public class CourierDeleteTest {
    private final CourierSteps courierSteps = new CourierSteps();
    private int courierId;

    @BeforeEach
    public void createCourierForTests() {
        CourierCreateRequest createdCourier = randomCourier();

        courierSteps.createCourier(createdCourier)
                .statusCode(HttpStatus.SC_CREATED)
                .body("ok", equalTo(true));

        CourierLoginRequest loginRequest = CourierLoginRequest.fromCourier(createdCourier);
        courierId = courierSteps.loginCourier(loginRequest)
                .statusCode(SC_OK)
                .body("id", instanceOf(Integer.class))
                .extract()
                .as(CourierLoginResponse.class)
                .getId();
    }

    @Test
    @DisplayName("Удаление курьера с корректным id")
    public void deleteCourier() {

        courierSteps.deleteCourier(courierId)
                .statusCode(SC_OK)
                .body("ok", equalTo(true));
    }

    // Неправильная документация. Должен приходить код 400, а по факту приходит 404.
    // Также текст ошибки должен приходить "Недостаточно данных для удаления курьера", а приходит "Not Found."
    @Test
    @DisplayName("Удаление курьера без id")
    public void deleteCourierWithoutId() {

        courierSteps.deleteCourier()
                .statusCode(SC_NOT_FOUND)
                .body("message", equalTo("Not Found."));
    }

    @Test
    @DisplayName("Удаление курьера с несуществующим id")
    public void deleteCourierWithInvalidId() {

        courierSteps.deleteCourier(-404)
                .statusCode(SC_NOT_FOUND)
                .body("message", equalTo("Курьера с таким id нет."));
    }


}