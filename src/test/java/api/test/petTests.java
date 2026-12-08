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
import pojoPayLoad.pet.Pet;
import utilities.dataFactory.PetDataFactory;

import java.io.File;
import java.util.List;

public class petTests {

    Pet petPayload;
    public Logger logger = LogManager.getLogger(this.getClass());

    @BeforeClass
    public void setupData(){
         petPayload = PetDataFactory.createRandomPet();
    }

    @Test(priority = 1)
    public void testPostPet(){

        logger.info("Creating Pet : " + petPayload.getName());
        Response response = EndPoints.createPet(petPayload);
        response.then().log().all();

        logger.info("Status Code : " + response.statusCode());
        Assert.assertEquals(response.getStatusCode(),200);
        Assert.assertEquals(response.jsonPath().getLong("id"), petPayload.getId());
        Assert.assertEquals(response.jsonPath().getString("name"),petPayload.getName());
        Assert.assertEquals(response.jsonPath().getString("status"),petPayload.getStatus());
        response.then().assertThat()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/petSchema.json"));
    }

    @Test(priority = 2)
    public void testGetPetById(){

        logger.info("Reading Pet : " + petPayload.getName());
        Response response = EndPoints.readPet(petPayload.getId());
        response.then().log().all();

        logger.info("Status Code : " + response.statusCode());
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getLong("id"), petPayload.getId());
        Assert.assertEquals(response.jsonPath().getString("name"),petPayload.getName());
        Assert.assertEquals(response.jsonPath().getString("status"),petPayload.getStatus());
        Assert.assertEquals(response.jsonPath().getString("category.name"), petPayload.getCategory().getName());
        response.then().assertThat()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/petSchema.json"));
    }

    @Test(priority = 3)
    public void testFindPetsByStatus(){

        String status = petPayload.getStatus();
        logger.info("Finding pets by status : " + petPayload.getStatus());
        Response response = EndPoints.findPetsByStatus(status);
        response.then().log().status();

        logger.info("Status Code : " + response.statusCode());
        Assert.assertEquals(response.getStatusCode(),200);

        List<String> statuses = response.jsonPath().getList("status");
        Assert.assertFalse(statuses.isEmpty(), "The list of pets is empty");
        for (String s : statuses){
            Assert.assertEquals(s,status);
        }
    }


    @Test(priority = 4)
    public void testUploadPetImage(){

        File file = new File("src/test/resources/pet.jpg");
        Assert.assertTrue(file.exists(), "Image file not found: " + file.getAbsolutePath());

        logger.info("Uploading image for Pet : " + petPayload.getId());
        Response response = EndPoints.uploadPetImage(petPayload.getId(), file);
        response.then().log().all();

        logger.info("Status Code : " + response.statusCode());
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertTrue(response.jsonPath().getString("message").contains(file.getName()));
        response.then().assertThat()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/apiResponseSchema.json"));
    }


    @Test(priority = 5)
    public void testUpdatePet(){

        //update data using payload
        Faker faker = new Faker();
        String newPetName = faker.animal().name();
        String newStatus = "sold";

        petPayload.setName(newPetName);
        petPayload.setStatus(newStatus);

        logger.info("Update Pet : " + petPayload.getId());
        Response response = EndPoints.updatePet(petPayload);
        response.then().log().all();

        logger.info("Status Code : " + response.statusCode());
        Assert.assertEquals(response.getStatusCode(), 200);
        response.then().assertThat()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/petSchema.json"));

        //Reading Pet After Update
        Response responseAfterUpdate = EndPoints.readPet(petPayload.getId());
        Assert.assertEquals(responseAfterUpdate.getStatusCode(), 200);
        Assert.assertEquals(responseAfterUpdate.jsonPath().getString("name"), newPetName);
        Assert.assertEquals(responseAfterUpdate.jsonPath().getString("status"), newStatus);
        responseAfterUpdate.then().assertThat()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/petSchema.json"));
    }

    @Test(priority = 6)
    public void testDeletePet(){

        logger.info("Deleting Pet : " + petPayload.getId());
        Response response = EndPoints.deletePet(petPayload.getId());
        response.then().log().all();

        logger.info("Status Code : " + response.statusCode());
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("message"), String.valueOf(petPayload.getId()));
        response.then().assertThat()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/apiResponseSchema.json"));

    }
    @Test(priority = 7)
    public void testGetPetAfterDelete(){

        logger.info("Reading deleted Pet : " + petPayload.getId());
        Response response = EndPoints.readPet(petPayload.getId());
        response.then().log().all();

        logger.info("Status Code : " + response.statusCode());
        Assert.assertEquals(response.getStatusCode(), 404);
        response.then().assertThat()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/apiResponseSchema.json"));
    }
}


