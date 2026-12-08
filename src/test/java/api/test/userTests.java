package api.test;

import com.github.javafaker.Faker;
import endPoint.EndPoints;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pojoPayLoad.User;
import utilities.dataFactory.UserDataFactory;


public class userTests {

    User userPayLoad;

    public Logger logger = LogManager.getLogger(this.getClass());

    @BeforeClass
    public void setupData(){
        userPayLoad = UserDataFactory.createRandomUser();
    }

    @Test(priority = 1)
    public void testPostUser(){
        logger.info("Creating user: " + userPayLoad.getUsername());
        Response response = EndPoints.createUser(userPayLoad);
        response.then().log().all();
        logger.info("Status code: " + response.getStatusCode());
        Assert.assertEquals(response.jsonPath().getInt("code"), 200);  // response ==> "code" : 200
        Assert.assertEquals(response.jsonPath().getString("message"),String.valueOf(userPayLoad.getId())); // response ==> "message" : "1234    "
        response.then().assertThat()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/apiResponseSchema.json"));
    }

    @Test(priority = 2)
    public void testGetUserByName(){
        logger.info("Reading user: " + userPayLoad.getUsername());
        Response response = EndPoints.readUser(this.userPayLoad.getUsername()); //username => micheal.bechtelar
        response.then().log().all();

        Assert.assertEquals(response.jsonPath().getInt("id"), userPayLoad.getId());
        Assert.assertEquals(response.jsonPath().getString("username"), userPayLoad.getUsername());
        Assert.assertEquals(response.jsonPath().getString("firstName"), userPayLoad.getFirstName());
        Assert.assertEquals(response.jsonPath().getString("lastName"), userPayLoad.getLastName());
        Assert.assertEquals(response.jsonPath().getString("email"), userPayLoad.getEmail());
        Assert.assertEquals(response.getStatusCode(), 200);
        response.then().assertThat()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/userSchema.json"));
    }

    @Test(priority = 3)
    public void testUpdateUserByName(){

        Faker faker = new Faker();

        //update data using payload
        String oldUsername = this.userPayLoad.getUsername();
        String newFirstName = faker.name().firstName();
        String newLastName = faker.name().lastName();
        String newEmail = faker.internet().safeEmailAddress();
        userPayLoad.setFirstName(newFirstName);
        userPayLoad.setLastName(newLastName);
        userPayLoad.setEmail(newEmail);

        Response response = EndPoints.updateUser(oldUsername, userPayLoad);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 200);

        logger.info("Updating user: " + userPayLoad.getUsername());

        //Checking data after update
        Response responseAfterUpdate = EndPoints.readUser(this.userPayLoad.getUsername());
        Assert.assertEquals(responseAfterUpdate.getStatusCode(), 200);
    }

    @Test(priority = 4)
    public void testDeleteUserByName(){
        logger.info("Deleting user: " + userPayLoad.getUsername());
        Response response = EndPoints.deleteUser(this.userPayLoad.getUsername());
        response.then().log().all();
        
        Assert.assertEquals(response.getStatusCode(),200);
        Assert.assertEquals(response.jsonPath().getString("message"), userPayLoad.getUsername());

        Response afterDelete = EndPoints.readUser(userPayLoad.getUsername());
        Assert.assertEquals(afterDelete.getStatusCode(), 404);
    }
}