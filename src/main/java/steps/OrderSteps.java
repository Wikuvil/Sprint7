package steps;

import constants.Api;
import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.response.ValidatableResponse;
import models.OrderCreateRequest;
import models.OrderCreateResponse;

import static constants.Api.*;
import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;

public class OrderSteps {
    public OrderSteps(){
        RestAssured.baseURI = Api.BASE_URL;
    }

    @Step("Создание нового заказа")
    public ValidatableResponse createOrder(OrderCreateRequest order) {
        return given()
                .contentType(JSON)
                .and()
                .body(order)
                .when()
                .post(API_V1_ORDERS)
                .then();
    }

    @Step("Удаление заказа")
    public ValidatableResponse cancelOrder(OrderCreateResponse orderResponse) {
        return given()
                .contentType(JSON)
                .and()
                .body(orderResponse)
                .when()
                .put(API_V1_ORDERS_CANCEL)
                .then();
    }

    @Step("Получение списка заказов")
    public ValidatableResponse orderGetList() {
        return given()
                .get(API_V1_ORDERS)
                .then();
    }

    @Step("Принятие заказа")
    public ValidatableResponse orderAccept(int id) {
        return given()
                .get(API_V1_ORDERS_ACCEPT + id)
                .then();
    }

    @Step("Получить заказ по его номеру")
    public ValidatableResponse orderGetByTrack(OrderCreateResponse orderResponse) {
        return given()
                .queryParam("t", orderResponse.getTrack())
                .get(API_V1_ORDERS_TRACK)
                .then();
    }

}
