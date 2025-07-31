package ua.foxminded.university_cms.repository;

public enum Role {
    ADMIN("ADMIN"),
    STUDENT("STUDENT"),
    TEACHER("TEACHER");

    private final String roleName;

    Role(String roleName) {
        this.roleName = roleName;
    }

    public String getName() {
        return roleName;
    }
}
