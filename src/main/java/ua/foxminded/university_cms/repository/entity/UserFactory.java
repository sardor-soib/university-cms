package ua.foxminded.university_cms.repository.entity;

import ua.foxminded.university_cms.repository.Role;

public class UserFactory {

    private UserFactory() {

    }

    public static User getUser(Role role) {
        return switch (role) {
            case ADMIN -> new Admin();
            case STUDENT -> new Student();
            case TEACHER -> new Teacher();
        };
    }
}
