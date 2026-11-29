package ru.yandex.praktikum.util;

import com.github.javafaker.Faker;
import ru.yandex.praktikum.model.User;

public class UserGenerator {
    private static final Faker FAKER = new Faker();

    public static User getRandomUser() {
        return new User(
                FAKER.internet().safeEmailAddress(),
                FAKER.internet().password(8, 14),
                FAKER.name().firstName()
        );
    }
}
