package api.test;

import endPoint.EndPoints;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;
import pojoPayLoad.User;
import utilities.DataProviders;

public class DDTests {

    public Logger logger = LogManager.getLogger(this.getClass());

    @Test(priority = 1, dataProvider = "Data", dataProviderClass = DataProviders.class)
    public void testPostUser(String userID, String userName,
                             String fname, String lname,
                             String useremail, String pwd, String ph){

        logger.info("Creating user: " + userName);

        User userPayload = new User();

        userPayload.setId(Integer.parseInt(userID));
        userPayload.setUsername(userName);
        userPayload.setFirstName(fname);
        userPayload.setLastName(lname);
        userPayload.setEmail(useremail);
        userPayload.setPassword(pwd);
        userPayload.setPhone(ph);

        Response response = EndPoints.createUser(userPayload);
        logger.info("Status code: " + response.getStatusCode());
        Assert.assertEquals(response.getStatusCode(),200);

    }

    @Test(priority = 2, dataProvider = "UserNames", dataProviderClass = DataProviders.class)
    public void testDeleteUserByName(String userName){

        logger.info("Deleting user: " + userName);

        Response response = EndPoints.deleteUser(userName);
        Assert.assertEquals(response.getStatusCode(), 200);
    }
}
