package models;

public class CourierLoginRequest {
    private String login;
    private String password;

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    private CourierLoginRequest(String login, String password) {
        this.login = login;
        this.password = password;
    }
    public static CourierLoginRequest fromCourier(CourierCreateRequest courier) {
        return new CourierLoginRequest(courier.getLogin(), courier.getPassword());
    }

}
