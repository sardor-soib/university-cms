package ua.foxminded.university_cms.repository;

import java.util.Random;

public enum Role {
    ADMIN("ADMIN"),
    STUDENT("STUDENT"),
    TEACHER("TEACHER"),
    USER("USER"),
    STAFF("STAFF");

    static final Random random = new Random();
    private final String roleName;

    Role(String roleName) {
        this.roleName = roleName;
    }

    public static Role getRandomRole() {
        String[] roles = {"ADMIN", "STUDENT", "TEACHER"};
        return Role.valueOf(roles[random.nextInt(3)]);
    }

    public String getName() {
        return roleName;
    }
}
