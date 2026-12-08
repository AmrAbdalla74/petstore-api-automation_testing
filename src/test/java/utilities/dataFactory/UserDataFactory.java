package utilities.dataFactory;

import com.github.javafaker.Faker;
import pojoPayLoad.User;

public class UserDataFactory {

    public static User createRandomUser() {
        Faker faker = new Faker();
        User userPayload = new User();

        userPayload.setId(faker.idNumber().hashCode());
        userPayload.setUsername(faker.name().username());
        userPayload.setFirstName(faker.name().firstName());
        userPayload.setLastName(faker.name().lastName());
        userPayload.setEmail(faker.internet().safeEmailAddress());
        userPayload.setPassword(faker.internet().password(5, 10));
        userPayload.setPhone(faker.phoneNumber().cellPhone());

        return userPayload;
    }
}
