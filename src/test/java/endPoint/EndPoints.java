package endPoint;

import io.restassured.response.Response;
import io.restassured.http.ContentType;
import pojoPayLoad.Order;
import pojoPayLoad.User;
import pojoPayLoad.pet.Pet;

import java.io.File;

import static io.restassured.RestAssured.given;

//created for perform create, read, update, delete request to the user api

public class EndPoints {

    //user
    public static Response createUser(User payLoad){
        Response response =
            given()
                    .contentType(ContentType.JSON)
                    .accept(ContentType.JSON)
                    .body(payLoad)
            .when()
                    .post(Routes.user_post_url);
        return response;
    }

    public static Response readUser(String userName){
        Response response =
                given()
                        .pathParam("username", userName)
                .when()
                        .get(Routes.user_get_url);
        return response;
    }

    public static Response updateUser(String userName, User payLoad){
        Response response =
                given()
                        .contentType(ContentType.JSON)
                        .accept(ContentType.JSON)
                        .pathParam("username", userName)
                        .body(payLoad)
                .when()
                        .put(Routes.user_update_url);
        return response;
    }

    public static Response deleteUser(String userName){
        Response response =
                given()
                        .pathParam("username", userName)
                .when()
                        .delete(Routes.user_delete_url);
        return response;
    }

//    pet
    public static Response createPet(Pet pet){
        Response response =
                given()
                        .contentType(ContentType.JSON)
                        .accept(ContentType.JSON)
                        .body(pet)
                .when()
                        .post(Routes.pet_post_url);
        return response;
    }

    public static Response readPet(long petId){
        Response response =
                given()
                        .pathParam("petId",petId)
                .when()
                        .get(Routes.pet_get_url);
        return response;
    }

    public static Response updatePet(Pet pet){
        Response response =
                given()
                        .contentType(ContentType.JSON)
                        .accept(ContentType.JSON)
                        .body(pet)
                .when()
                        .put(Routes.pet_put_url);
        return response;
    }

    public static Response deletePet(long petId){
        Response response =
                given()
                        .pathParam("petId",petId)
                .when()
                        .delete(Routes.pet_delete_url);
        return response;
    }
    public static Response findPetsByStatus(String status){
        Response response =
                given()
                        .contentType(ContentType.JSON)
                        .queryParam("status",status)
                .when()
                        .get(Routes.pet_get_by_status_url);
        return response;
    }

    public static Response uploadPetImage(long petId, File file){
        Response response =
                given()
                        .contentType(ContentType.MULTIPART)
                        .accept(ContentType.JSON)
                        .pathParam("petId", petId)
                        .multiPart("file", file, "image/jpeg")
                .when()
                        .post(Routes.pet_upload_image_url);
        return response;
    }

//    store
    public static Response createOrder(Order order){
        Response response =
                given()
                        .contentType(ContentType.JSON)
                        .accept(ContentType.JSON)
                        .body(order)
                .when()
                        .post(Routes.store_post_url);
        return response;
    }

    public static Response readOrder(long id){
        Response response =
                given()
                        .pathParam("orderId", id)
                .when()
                        .get(Routes.store_get_url);
        return response;
    }

    public static Response deleteOrder(long id){
        Response response =
                given()
                        .pathParam("orderId", id)
                .when()
                        .delete(Routes.store_delete_url);
        return response;
    }

    public static Response getInventory(){
        Response response =
                given()
                        .accept(ContentType.JSON)
                .when()
                        .get(Routes.store_inventory_url);
        return response;
    }


}
