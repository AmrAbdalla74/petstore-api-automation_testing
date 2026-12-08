package api.test;

import endPoint.EndPoints;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

public class userNegativeTests {

    public Logger logger = LogManager.getLogger(this.getClass());

    private static final String NOT_EXISTING_USER = "user_that_does_not_exist_98765";

    @Test(priority = 1)
    public void testGetNonExistingUser(){
        logger.info("Reading non-existing user: ", NOT_EXISTING_USER);
        Response response = EndPoints.readUser(NOT_EXISTING_USER);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(),404);
        Assert.assertEquals(response.jsonPath().getString("message"),"User not found");
    }

    @Test(priority = 2)
    public void testDeleteNonExistingUser(){
        logger.info("Deleting non-existing user: " + NOT_EXISTING_USER);
        Response response = EndPoints.readUser(NOT_EXISTING_USER);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(),404);
        Assert.assertEquals(response.jsonPath().getString("message"), "User not found");
    }
}
