package com.nikita.api.Tests;
import com.nikita.api.Data.UserData;
import com.nikita.api.Models.UserModel;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static io.restassured.RestAssured.given;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class UserTest {
    private final static String URL = "https://petstore.swagger.io/v2";

    @Order(1)
    @Test
    public void Post_Create_User() {
        UserModel user = UserData.baseUser(1, "NikitaTest", "Nikita", "Maseev",
                                    "nikita.maseev.2003@mail.ru", "123", "89991234567", 0);

        given().
                contentType(ContentType.JSON)
                .body(user)
                .when()
                .post(URL + "/user")
                .then()
                .log().all()
                .statusCode(200);
    }

    @Order(2)
    @Test
    public void Put_Update_User() {
        UserModel user = UserData.baseUser(2, "NikitaTestPUT", "NikitaPUT", "MaseevPUT",
                "nikita.maseev.2003@mail.ru", "123", "89991234567", 0);

        given().
                contentType(ContentType.JSON)
                .body(user)
                .when()
                .put(URL + "/user/NikitaTest")
                .then()
                .log().all()
                .statusCode(200);
    }

    @Order(3)
    @Test
    public void Get_User_Username() {
        UserModel user = given()
                .when()
                .contentType(ContentType.JSON)
                .get(URL + "/user/NikitaTestPUT")
                .then()
                .log().all()
                .statusCode(200)
                .extract()
                .as(UserModel.class);
    }

    @Order(4)
    @Test
    public void Get_User_Login() {

        given()
                .when()
                .contentType(ContentType.JSON)
                .get(URL + "/user/login?username=NikitaTestPUT&password=123")
                .then()
                .log().all()
                .statusCode(200);
    }

    @Order(5)
    @Test
    public void Post_Create_Users_With_Array() {

        UserModel user1 = UserData.baseUser(3, "NikitaTest1", "Nikita1", "Maseev1",
                "nikita.maseev.2003@mail.ru", "123", "89991234567", 0);

        UserModel user2 = UserData.baseUser(4, "NikitaTest2", "Nikita2", "Maseev2",
                "nikita.maseev.2003@mail.ru", "123", "89991234567", 0);
        UserModel[] usersArray = { user1, user2 };

        given()
                .contentType(ContentType.JSON)
                .body(usersArray)
                .when()
                .post(URL + "/user/createWithArray")
                .then()
                .log().all()
                .statusCode(200);
    }

    @Order(6)
    @Test
    public void Get_User_Logout() {
        given()
                .when()
                .contentType(ContentType.JSON)
                .get(URL + "/user/logout")
                .then()
                .log().all()
                .statusCode(200);
    }

    @Order(7)
    @Test
    public void Delete_User_Username() {
        given()
                .when()
                .contentType(ContentType.JSON)
                .delete(URL + "/user/NikitaTestPUT")
                .then()
                .log().all()
                .statusCode(200);
    }
}