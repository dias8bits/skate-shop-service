package com.skateshop.controller.product;

import com.skateshop.commons.FileUtils;
import com.skateshop.config.IntegrationTestConfig;
import com.skateshop.config.RestAssuredConfig;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import net.javacrumbs.jsonunit.assertj.JsonAssertions;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.jdbc.Sql;

import java.util.UUID;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        classes = RestAssuredConfig.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ProductControllerIT extends IntegrationTestConfig {

    private static final String URL = "v1/products";

    @Autowired
    private FileUtils fileUtils;

    @Autowired
    @Qualifier(value = "requestSpecification")
    private RequestSpecification requestSpecification;

    @BeforeEach
    void setUrl() {
        RestAssured.requestSpecification = requestSpecification;
    }

    @Test
    @DisplayName("GET v1/products returns a list with all products when param is null")
    @Sql(value = "/sql/product/product/init_one_product.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(value = "/sql/product/product/clear_products.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    @Order(1)
    void findAllOrById_returnsAllProducts_whenIdIsNull() {
        var expectedResponse = fileUtils.readResourceFile("product/product/get-product-null-param-200.json");

        var response = RestAssured.given()
                .contentType(ContentType.JSON).accept(ContentType.JSON)
                .when()
                .get(URL)
                .then()
                .statusCode(HttpStatus.OK.value())
                .log().all()
                .extract().response().body().asString();

        JsonAssertions.assertThatJson(response)
                .isEqualTo(expectedResponse);
    }

    @Test
    @DisplayName("GET v1/products?id= returns a product filtered by id")
    @Sql(value = "/sql/product/product/init_one_product.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(value = "/sql/product/product/clear_products.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    @Order(2)
    void findAllOrById_returnsAProduct_whenIdIsInformed() {
        var expectedResponse = fileUtils.readResourceFile("product/product/get-product-by-id-200.json");

        var id = UUID.fromString("b2f1a7b0-1234-4d89-9e01-abcdef654321");

        var response = RestAssured.given()
                .contentType(ContentType.JSON).accept(ContentType.JSON)
                .when()
                .queryParam("id", id)
                .get(URL)
                .then()
                .statusCode(HttpStatus.OK.value())
                .log().all()
                .extract().response().body().asString();

        JsonAssertions.assertThatJson(response)
                .isEqualTo(expectedResponse);
    }

    @Test
    @DisplayName("GET v1/products/name returns a product")
    @Sql(value = "/sql/product/product/init_one_product.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(value = "/sql/product/product/clear_products.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    @Order(3)
    void findProductByName_returnsAProduct_whenSuccessful() {
        var name = "shape 8.0";
        var expectedResponse = fileUtils.readResourceFile("product/product/get-product-by-name-200.json");

        var response = RestAssured.given()
                .contentType(ContentType.JSON).accept(ContentType.JSON)
                .when()
                .pathParam("name", name)
                .get(URL + "/{name}")
                .then()
                .statusCode(HttpStatus.OK.value())
                .log().all()
                .extract().response().body().asString();

        JsonAssertions.assertThatJson(response)
                .isEqualTo(expectedResponse);
    }

    @Test
    @DisplayName("POST v1/products create a product")
    @Sql(value = "/sql/product/product/init_related_entities.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(value = "/sql/product/product/clear_products.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    @Order(4)
    void save_createAProduct_whenSuccessful() {
        var request = fileUtils.readResourceFile("product/product/pots-request-200.json");
        var expectedResponse = fileUtils.readResourceFile("product/product/pots-response-201.json");

        var response = RestAssured.given()
                .contentType(ContentType.JSON).accept(ContentType.JSON)
                .when()
                .body(request)
                .post(URL)
                .then()
                .statusCode(HttpStatus.CREATED.value())
                .log().all()
                .extract().response().body().asString();

        JsonAssertions.assertThatJson(response)
                .whenIgnoringPaths("id", "createdAt")
                .isEqualTo(expectedResponse);
    }

    @Test
    @DisplayName("PUT v1/products/id update a product")
    @Sql(value = "/sql/product/product/init_one_product.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(value = "/sql/product/product/clear_products.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    @Order(5)
    void update_updatesAProduct_whenSuccessful() {
        var request = fileUtils.readResourceFile("product/product/put-request-200.json");
        var expectedResponse = fileUtils.readResourceFile("product/product/put-response-201.json");

        var id = UUID.fromString("b2f1a7b0-1234-4d89-9e01-abcdef654321");

        var response = RestAssured.given()
                .contentType(ContentType.JSON).accept(ContentType.JSON)
                .when()
                .body(request)
                .pathParam("id", id)
                .put(URL + "/{id}")
                .then()
                .statusCode(HttpStatus.OK.value())
                .log().all()
                .extract().response().body().asString();

        JsonAssertions.assertThatJson(response)
                .whenIgnoringPaths("id", "createdAt")
                .isEqualTo(expectedResponse);
    }

    @Test
    @DisplayName("PATCH v1/products/{id} update selected fields of a product")
    @Sql(value = "/sql/product/product/init_one_product.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(value = "/sql/product/product/clear_products.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    @Order(6)
    void updateSelectedFields_updatesAProduct_whenSuccessful() {
        var request = fileUtils.readResourceFile("product/product/patch-request-200.json");
        var expectedResponse = fileUtils.readResourceFile("product/product/patch-response-201.json");

        var id = UUID.fromString("b2f1a7b0-1234-4d89-9e01-abcdef654321");

        var response = RestAssured.given()
                .contentType(ContentType.JSON).accept(ContentType.JSON)
                .when()
                .body(request)
                .pathParam("id", id)
                .patch(URL + "/{id}")
                .then()
                .statusCode(HttpStatus.OK.value())
                .log().all()
                .extract().response().body().asString();

        JsonAssertions.assertThatJson(response)
                .whenIgnoringPaths("id", "createdAt")
                .isEqualTo(expectedResponse);
    }

    @Test
    @DisplayName("DELETE v1/products/id delete a product")
    @Sql(value = "/sql/product/product/init_one_product.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(value = "/sql/product/product/clear_products.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    @Order(7)
    void delete_deleteAProduct_whenSuccessful() {

        var id = UUID.fromString("b2f1a7b0-1234-4d89-9e01-abcdef654321");

        RestAssured.given()
                .contentType(ContentType.JSON).accept(ContentType.JSON)
                .when()
                .pathParam("id", id)
                .delete(URL + "/{id}")
                .then()
                .statusCode(HttpStatus.NO_CONTENT.value())
                .log().all();
    }
}
