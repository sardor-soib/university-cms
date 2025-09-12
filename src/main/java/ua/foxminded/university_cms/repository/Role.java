package ua.foxminded.university_cms.repository;

import java.util.Random;

public enum Role {
    ADMIN("ROLE_ADMIN"),
    STUDENT("ROLE_STUDENT"),
    TEACHER("ROLE_TEACHER"),
    USER("ROLE_USER"),
    STAFF("ROLE_STAFF");

    static final Random random = new Random();
    private final String roleName;

    Role(String roleName) {
        this.roleName = roleName;
    }

    //for test user creation
    public static Role getRandomRole() {
        String[] roles = {"ADMIN", "STUDENT", "TEACHER", "STAFF"};
        return Role.valueOf(roles[random.nextInt(4)]);
    }

    public String getName() {
        return roleName;
    }
}
