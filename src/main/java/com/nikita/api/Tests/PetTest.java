package com.nikita.api.Tests;


import com.nikita.api.Data.PetData;
import com.nikita.api.Models.PetModel;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import java.io.File;
import java.util.Collections;
import java.util.List;

import static io.restassured.RestAssured.given;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class PetTest {
    private final static String URL = "https://petstore.swagger.io/v2";

    @Order(1)
    @Test
    public void Post_Creat_Pet_Status_Available_Dog() {
        PetModel.Category category = new PetModel.Category(1, "dog");
        PetModel.Tag tag1 = new PetModel.Tag(1, "bibi");
        PetModel.Tag tag2 = new PetModel.Tag(2, "boby");

        PetModel pet = PetData.basePet(1, category, "doggie",
                                        List.of("photo1.png"),
                                        List.of(tag1, tag2),
                                        "available");

        given()
                .contentType(ContentType.JSON)
                .body(pet)
                .when()
                .post(URL + "/pet")
                .then()
                .log().all()
                .statusCode(200);
    }

    @Order(2)
    @Test
    public void Post_Creat_Pet_Status_Pending_Cat() {
        PetModel.Category category = new PetModel.Category(2, "cat");
        PetModel.Tag tag1 = new PetModel.Tag(1, "bibi");
        PetModel.Tag tag2 = new PetModel.Tag(2, "boby");

        PetModel pet = PetData.basePet(2, category, "mimi",
                                        List.of("photo1.png"),
                                        List.of(tag1, tag2),
                                        "pending");

        given()
                .contentType(ContentType.JSON)
                .body(pet)
                .when()
                .post(URL + "/pet")
                .then()
                .log().all()
                .statusCode(200);
    }

    @Order(3)
    @Test
    public void Post_Creat_Pet_Status_Sold_Frog() {
        PetModel.Category category = new PetModel.Category(3, "frog");
        PetModel.Tag tag1 = new PetModel.Tag(1, "bibi");
        PetModel.Tag tag2 = new PetModel.Tag(2, "boby");

        PetModel pet = PetData.basePet(3, category, "kiki",
                                        List.of("photo1.png"),
                                        List.of(tag1, tag2),
                                        "sold");

        given()
                .contentType(ContentType.JSON)
                .body(pet)
                .when()
                .post(URL + "/pet")
                .then()
                .log().all()
                .statusCode(200);
    }

    @Order(4)
    @Test
    public void Put_Update_Pet_Dog() {
        PetModel.Category category = new PetModel.Category(1, "dogPUT");
        PetModel.Tag tag1 = new PetModel.Tag(1, "bibiPUT");
        PetModel.Tag tag2 = new PetModel.Tag(2, "bobyPUT");

        PetModel pet = PetData.basePet(1, category, "doggiePUT",
                                        List.of("photo1.png"),
                                        List.of(tag1, tag2),
                                        "available");

        given()
                .contentType(ContentType.JSON)
                .body(pet)
                .when()
                .put(URL + "/pet")
                .then()
                .log().all()
                .statusCode(200);
    }

    @Order(5)
    @Test
    public void Get_Pet_ID(){
        given()
                .contentType(ContentType.JSON)
                .when()
                .get(URL + "/pet/1")
                .then()
                .log().all()
                .statusCode(200);
    }

    @Order(6)
    @Test
    public void Post_Update_Pet_Dog_In_Story() {
        given()
                .contentType("application/x-www-form-urlencoded")
                .pathParam("petId", 1)
                .formParam("name", "doggiePUTupdate")
                .formParam("status", "sold")
                .when()
                .post(URL + "/pet/{petId}")
                .then()
                .log().all()
                .statusCode(200);
    }

    @Order(7)
    @Test
    public void Get_Pet_FindByStatus(){
        given()
                .contentType(ContentType.JSON)
                .when()
                .get(URL + "/pet/findByStatus?status=sold&status=available&status=pending")
                .then()
                .log().all()
                .statusCode(200);
    }

    @Order(8)
    @Test
    public void Post_Pet_Upload_Image(){
        File image = new File("src/test/resources/example.jpg");

        given()
                .contentType("multipart/form-data")
                .pathParam("petId", 1)
                .multiPart("additionalMetadata", "string")
                .multiPart("file", image, "image/jpg")
                .when()
                .post(URL + "/pet/{petId}/uploadImage")
                .then()
                .log().all()
                .statusCode(200);
    }

    @Order(9)
    @Test
    public void Delete_Pet_ID(){
        given()
                .contentType(ContentType.JSON)
                .when()
                .delete(URL + "/pet/2")
                .then()
                .log().all()
                .statusCode(200);
    }
}
