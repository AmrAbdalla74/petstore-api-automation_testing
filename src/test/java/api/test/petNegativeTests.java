package api.test;

import endPoint.EndPoints;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

public class petNegativeTests {
    public Logger logger = LogManager.getLogger(this.getClass());
    private static final long NOT_EXISTING_PET_ID = 999999998;

    @Test
    public void testGetNonExistingPet(){

        logger.info("Reading non existing pet : " + NOT_EXISTING_PET_ID);
        Response response = EndPoints.readPet(NOT_EXISTING_PET_ID);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(),404);
        Assert.assertEquals(response.jsonPath().getString("message"), "Pet not found");
    }

    @Test
    public void testDeleteNonExistingPet(){

        logger.info("Delete non existing pet : " + NOT_EXISTING_PET_ID);
        Response response = EndPoints.deletePet(NOT_EXISTING_PET_ID);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(),404);
    }
}
