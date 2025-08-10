package ua.foxminded.university_cms.web.dto;

public record AdminDto(
        Long id,
        String fullName,
        String alias,
        String email,
        String password,
        String role
) {
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder extends BaseUserDtoBuilder<Builder> {

        public AdminDto build() {
            return new AdminDto(id, fullName, alias, email, password, role);
        }
    }
}
