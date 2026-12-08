package utilities.dataFactory;

import com.github.javafaker.Faker;
import pojoPayLoad.Order;

import java.util.Date;
import java.util.concurrent.TimeUnit;

public class OrderDataFactory {

    public static Order createRandomOrder(){
        Faker faker = new Faker();
        Order orderPayload = new Order();

        orderPayload.setId(faker.number().numberBetween(1L, 1_000_000L));
        orderPayload.setPetId(faker.number().numberBetween(1L, 1_000_000L));
        orderPayload.setQuantity(faker.number().numberBetween(1L, 1_000_000L));
        orderPayload.setStatus("placed");
        orderPayload.setComplete(true);

        Date date = faker.date().future(30, TimeUnit.DAYS);
        String shipDate = date.toInstant().toString();
        orderPayload.setShipDate(shipDate);

        return orderPayload;
    }
}
