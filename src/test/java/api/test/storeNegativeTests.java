package api.test;

import endPoint.EndPoints;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

public class storeNegativeTests {

    public Logger logger = LogManager.getLogger(this.getClass());
    private static final long NOT_EXISTING_ORDER_ID = 999999998L;

    @Test
    public void testGetNonExistingOrder(){

        logger.info("Reading non existing order : " + NOT_EXISTING_ORDER_ID);
        Response response = EndPoints.readOrder(NOT_EXISTING_ORDER_ID);
        response.then().log().all();

        logger.info("Status Code : " + response.statusCode());
        Assert.assertEquals(response.getStatusCode(), 404);
        Assert.assertEquals(response.jsonPath().getString("message"), "Order not found");
        response.then().assertThat()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/apiResponseSchema.json"));
    }

    @Test
    public void testDeleteNonExistingOrder(){

        logger.info("Deleting non existing order : " + NOT_EXISTING_ORDER_ID);
        Response response = EndPoints.deleteOrder(NOT_EXISTING_ORDER_ID);
        response.then().log().all();

        logger.info("Status Code : " + response.statusCode());
        Assert.assertEquals(response.getStatusCode(), 404);
    }
}
