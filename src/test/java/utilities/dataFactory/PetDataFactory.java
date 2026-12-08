package utilities.dataFactory;

import com.github.javafaker.Faker;
import pojoPayLoad.pet.Category;
import pojoPayLoad.pet.Pet;
import pojoPayLoad.pet.Tag;

import java.util.List;

public class PetDataFactory {

    public static Pet createRandomPet() {

        Faker faker = new Faker();
        Pet petPayload = new Pet();

        Category category = new Category(
                faker.number().numberBetween(1L, 1000L),
                faker.animal().name());

        Tag tag = new Tag(
                faker.number().numberBetween(1L, 1000L),
                faker.color().name());

        petPayload.setId(faker.number().numberBetween(1L, 1_000_000L));
        petPayload.setName(faker.animal().name());
        petPayload.setStatus("available");
        petPayload.setCategory(category);
        petPayload.setTags(List.of(tag));
        petPayload.setPhotoUrls(List.of("http://example.com/pet.png"));

        return petPayload;
    }

}
