import models.OrderCreateRequest;
import models.OrderCreateResponse;
import org.apache.http.HttpStatus;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import steps.OrderSteps;

import java.util.List;
import java.util.stream.Stream;

import static generator.OrderGenerator.randomOrder;
import static org.hamcrest.CoreMatchers.instanceOf;

public class OrderCreateTest {
    private final OrderSteps orderSteps = new OrderSteps();

    private static Stream<Arguments> colors() {
        return Stream.of(
                Arguments.of(List.of("BLACK")),
                Arguments.of(List.of("GREY")),
                Arguments.of(List.of("BLACK", "GREY")),
                Arguments.of(List.of())
        );
    }

    @ParameterizedTest
    @MethodSource("colors")
    @DisplayName("Создание заказа")
    public void orderCreate(List<String> color) {
        OrderCreateRequest order = randomOrder(color);

        orderSteps.createOrder(order)
                .statusCode(HttpStatus.SC_CREATED)
                .body("track", instanceOf(Integer.class))
                .extract()
                .as(OrderCreateResponse.class);


    // Очень хотелось бы вытащить id, чтобы удалить, но написал уже причину в OrderAcceptTest. Не стал дальше доделывать этот блок по этой причине
//    @AfterEach
//    public void tearDown() {
//        orderSteps.cancelOrder(orderCreateResponse);
//    }

    }
}
