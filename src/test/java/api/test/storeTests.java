package api.test;

import endPoint.EndPoints;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pojoPayLoad.Order;
import utilities.dataFactory.OrderDataFactory;

import java.util.Map;

public class storeTests {

    Order orderPayload;
    public Logger logger = LogManager.getLogger(this.getClass());

    @BeforeClass
    public void setupData(){
        orderPayload = OrderDataFactory.createRandomOrder();
    }


    @Test(priority = 1)
    public void testPostOrder(){

        logger.info("Creating Order : " + orderPayload.getId());
        Response response = EndPoints.createOrder(orderPayload);
        response.then().log().all();

        logger.info("Status Code : " + response.statusCode());
        Assert.assertEquals(response.getStatusCode(),200);
        Assert.assertEquals(response.jsonPath().getLong("id"), orderPayload.getId());
        Assert.assertEquals(response.jsonPath().getLong("petId"), orderPayload.getPetId());
        Assert.assertEquals(response.jsonPath().getLong("quantity"), orderPayload.getQuantity());
        Assert.assertEquals(response.jsonPath().getString("status"),orderPayload.getStatus());
        Assert.assertEquals(response.jsonPath().getBoolean("complete"),orderPayload.isComplete());
        response.then().assertThat()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/orderSchema.json"));
    }

    @Test(priority = 2)
    public void testGetOrderById(){

        logger.info("Reading Order : " + orderPayload.getId());
        Response response = EndPoints.readOrder(orderPayload.getId());
        response.then().log().all();

        logger.info("Status Code : " + response.statusCode());
        Assert.assertEquals(response.getStatusCode(),200);
        Assert.assertEquals(response.jsonPath().getLong("id"), orderPayload.getId());
        Assert.assertEquals(response.jsonPath().getLong("petId"), orderPayload.getPetId());
        Assert.assertEquals(response.jsonPath().getLong("quantity"), orderPayload.getQuantity());
        Assert.assertEquals(response.jsonPath().getString("status"),orderPayload.getStatus());
        Assert.assertEquals(response.jsonPath().getBoolean("complete"),orderPayload.isComplete());
        response.then().assertThat()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/orderSchema.json"));
    }

    @Test(priority = 3)
    public void testDeleteOrder(){

        logger.info("Deleting Order : " + orderPayload.getId());
        Response response = EndPoints.deleteOrder(orderPayload.getId());
        response.then().log().all();

        logger.info("Status Code : " + response.statusCode());
        Assert.assertEquals(response.getStatusCode(),200);
        Assert.assertEquals(response.jsonPath().getString("message"), String.valueOf(orderPayload.getId()));
        response.then().assertThat()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/apiResponseSchema.json"));
    }

    @Test(priority = 4)
    public void testGetOrderAfterDelete(){

        logger.info("Reading Deleted Order : " + orderPayload.getId());
        Response response = EndPoints.readOrder(orderPayload.getId());
        response.then().log().all();

        logger.info("Status Code : " + response.statusCode());
        Assert.assertEquals(response.getStatusCode(),404);
        response.then().assertThat()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/apiResponseSchema.json"));
    }

    @Test
    public void getAllInventory(){

        logger.info("Reading store inventory");
        Response response = EndPoints.getInventory();
        response.then().log().all();

        logger.info("Status Code : " + response.statusCode());
        Assert.assertEquals(response.getStatusCode(), 200);

        Map<String, Object> inventory = response.jsonPath().getMap("$");
        Assert.assertFalse(inventory.isEmpty(), "Inventory is empty");

        for (Map.Entry<String, Object> entry : inventory.entrySet()) {
            Assert.assertTrue(entry.getValue() instanceof Number,
                    "Value of '" + entry.getKey() + "' is not a number");
        }
        response.then().assertThat()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/inventorySchema.json"));
    }
}
