package ua.foxminded.university_cms.web.dto;

public class UserDto {

    Long id;
    String firstName;
    String lastName;
    String alias;
    String email;
    String password;
    String role;

    public static <B extends Builder<B>> Builder<B> builder() {
        return new Builder<>();
    }

    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getAlias() {
        return alias;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }

    public static class Builder<B extends Builder<B>> {
        Long id;
        String firstName;
        String lastName;
        String alias;
        String email;
        String password;
        String role;

        protected B self() {
            return (B) this;
        }

        public B id(Long id) {
            this.id = id;
            return self();
        }

        public B firstName(String firstName) {
            this.firstName = firstName;
            return self();
        }

        public B lastName(String lastName) {
            this.lastName = lastName;
            return self();
        }

        public B alias(String alias) {
            this.alias = alias;
            return self();
        }

        public B email(String email) {
            this.email = email;
            return self();
        }

        public B password(String password) {
            this.password = password;
            return self();
        }

        public B role(String role) {
            this.role = role;
            return self();
        }

        public UserDto build() {
            UserDto userDto = new UserDto();
            userDto.id = id;
            userDto.firstName = firstName;
            userDto.lastName = lastName;
            userDto.alias = alias;
            userDto.email = email;
            userDto.password = password;
            userDto.role = role;
            return userDto;
        }
    }
}
