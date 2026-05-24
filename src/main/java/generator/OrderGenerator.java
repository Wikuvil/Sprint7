package generator;

import models.OrderCreateRequest;

import java.util.List;

import static utils.Utils.*;

public class OrderGenerator {

    public static OrderCreateRequest randomOrder(List<String> color) {
        return new OrderCreateRequest()
                .setFirstName(randomString())
                .setLastName(randomString())
                .setAddress(randomAddress())
                .setMetroStation(randomInt(1, 5))
                .setPhone(randomPhone())
                .setRentTime(randomInt(1, 5))
                .setDeliveryDate(randomDate())
                .setComment(randomString())
                .setColor(color);
    }

    public static OrderCreateRequest randomOrder() {
        return new OrderCreateRequest()
                .setFirstName(randomString())
                .setLastName(randomString())
                .setAddress(randomAddress())
                .setMetroStation(randomInt(1, 5))
                .setPhone(randomPhone())
                .setRentTime(randomInt(1, 5))
                .setDeliveryDate(randomDate())
                .setComment(randomString())
                .setColor(List.of(randomColor()));
    }

}
