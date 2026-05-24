package models;

public class CourierCreateRequest {
    private String login;
    private String password;
    private String firstName;

    public String getLogin() {
        return login;
    }

    public CourierCreateRequest setLogin(String login) {
        this.login = login;
        return this;
    }

    public String getPassword() {
        return password;
    }

    public CourierCreateRequest setPassword(String password) {
        this.password = password;
        return this;
    }

    public String getFirstName() {
        return firstName;
    }

    public CourierCreateRequest setFirstName(String firstName) {
        this.firstName = firstName;
        return this;
    }

}
