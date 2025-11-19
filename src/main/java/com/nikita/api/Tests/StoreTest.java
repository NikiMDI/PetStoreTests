package com.nikita.api.Tests;

import com.nikita.api.Data.StoreData;
import com.nikita.api.Models.StoreModel;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static io.restassured.RestAssured.given;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class StoreTest {
    private final static String URL = "https://petstore.swagger.io/v2";

    @Order(1)
    @Test
    public void Post_Create_Order(){
        StoreModel store = StoreData.baseStore(1,1, 1, "2025-11-18T20:02:34.822Z", "placed", true);

        given()
                .contentType(ContentType.JSON)
                .body(store)
                .when()
                .post(URL + "/store/order")
                .then()
                .log().all()
                .statusCode(200);
    }

    @Order(2)
    @Test
    public void Get_Order_By_ID(){
        given()
            .contentType(ContentType.JSON)
                .when()
                .get(URL + "/store/order/1")
                .then()
                .log().all()
                .statusCode(200);
    }

    @Order(3)
    @Test
    public void Get_Story_Inventory(){
        given()
                .contentType(ContentType.JSON)
                .when()
                .get(URL + "/store/inventory")
                .then()
                .log().all()
                .statusCode(200);
    }

    @Order(4)
    @Test
    public void Delete_Order_By_ID(){
        given()
                .contentType(ContentType.JSON)
                .when()
                .delete(URL + "/store/order/1")
                .then()
                .log().all()
                .statusCode(200);
    }
}
