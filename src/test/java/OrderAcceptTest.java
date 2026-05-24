import models.OrderCreateRequest;
import models.OrderCreateResponse;
import org.apache.http.HttpStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import steps.OrderSteps;

import static generator.OrderGenerator.randomOrder;
import static org.apache.http.HttpStatus.SC_OK;
import static org.hamcrest.CoreMatchers.*;

public class OrderAcceptTest {
    private final OrderSteps orderSteps = new OrderSteps();
    private OrderCreateResponse orderCreateResponse;

    @BeforeEach
    public void createOrderForTests() {
        OrderCreateRequest order = randomOrder();

        orderCreateResponse = orderSteps.createOrder(order)
                .statusCode(HttpStatus.SC_CREATED)
                .extract()
                .as(OrderCreateResponse.class);
    }

    // Тело запроса приходит пустое, вытащить id для дальнейших действий с заказом не могу, поэтому это дополнительное задание НЕ сделано.
    // Прошу подсказать, вдруг это я что-то не так делаю?
    @Test
    @DisplayName("Принятие заказа")
    public void orderAccept() {

        orderSteps.orderGetByTrack(orderCreateResponse)
                .statusCode(SC_OK)
                .body("ok", nullValue());
    }
}
