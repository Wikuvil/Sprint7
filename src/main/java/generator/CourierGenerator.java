package generator;

import models.CourierCreateRequest;
import static utils.Utils.randomString;

public class CourierGenerator {

    public static CourierCreateRequest randomCourier() {
        return new CourierCreateRequest()
                .setLogin(randomString())
                .setPassword(randomString())
                .setFirstName(randomString());
    }

    public static CourierCreateRequest randomCourierWithoutLogin() {
        return new CourierCreateRequest()
                .setLogin(null)
                .setPassword(randomString())
                .setFirstName(randomString());
    }

    public static CourierCreateRequest randomCourierWithoutPassword() {
        return new CourierCreateRequest()
                .setLogin(randomString())
                .setPassword(null)
                .setFirstName(randomString());
    }

    public static CourierCreateRequest randomCourierWithoutFirstName() {
        return new CourierCreateRequest()
                .setLogin(randomString())
                .setPassword(randomString())
                .setFirstName(null);
    }
}
