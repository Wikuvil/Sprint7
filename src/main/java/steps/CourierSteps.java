package steps;

import constants.Api;
import io.restassured.RestAssured;
import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;
import models.CourierCreateRequest;
import models.CourierLoginRequest;

import static constants.Api.API_V1_COURIER;
import static constants.Api.API_V1_COURIER_LOGIN;
import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;

public class CourierSteps {

    public CourierSteps(){
        RestAssured.baseURI = Api.BASE_URL;
    }
    @Step("Создание нового курьера")
    public ValidatableResponse createCourier(CourierCreateRequest courier) {
        return given()
                .contentType(JSON)
                .and()
                .body(courier)
                .when()
                .post(API_V1_COURIER)
                .then();
    }

    @Step("Авторизация курьера")
    public ValidatableResponse loginCourier(CourierLoginRequest courierLogin) {
        return given()
                .contentType(JSON)
                .and()
                .body(courierLogin)
                .when()
                .post(API_V1_COURIER_LOGIN)
                .then();
    }

    @Step("Удаление курьера")
    public ValidatableResponse deleteCourier(int id) {
        return given()
                .contentType(JSON)
                .when()
                .delete(API_V1_COURIER + "/" + id)
                .then();
    }

    @Step("Удаление курьера без id")
    public ValidatableResponse deleteCourier() {
        return given()
                .contentType(JSON)
                .when()
                .delete(API_V1_COURIER + "/")
                .then();
    }

    @Step("Удаление курьера с некорректным id")
    public ValidatableResponse deleteCourier(String id) {
        return given()
                .contentType(JSON)
                .when()
                .delete(API_V1_COURIER + "/" + id)
                .then();
    }
}
