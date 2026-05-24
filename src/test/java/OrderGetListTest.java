import models.OrderCreateResponse;
import org.apache.http.HttpStatus;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import steps.OrderSteps;

import static org.hamcrest.CoreMatchers.notNullValue;

public class OrderGetListTest {
    private final OrderSteps orderSteps = new OrderSteps();

    @Test
    @DisplayName("Получение списка заказов")
    public void orderGetList() {

        orderSteps.orderGetList()
                .statusCode(HttpStatus.SC_OK)
                .body("orders", notNullValue())
                .extract()
                .as(OrderCreateResponse.class);
    }

}