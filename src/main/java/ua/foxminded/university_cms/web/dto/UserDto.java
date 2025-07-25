package ua.foxminded.university_cms.web.dto;

public class UserDto {

    Long id;
    String firstName;
    String lastName;
    String alias;
    String email;
    String password;
    String role;


    public static UserDto.Builder builder() {
        return new UserDto.Builder();
    }

    public static class Builder {
        private Long id;
        private String firstName;
        private String lastName;
        private String alias;
        private String email;
        private String password;
        private String role;

        public UserDto.Builder id(Long id) {
            this.id = id;
            return this;
        }

        public UserDto.Builder firstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        public UserDto.Builder lastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        public UserDto.Builder alias(String alias) {
            this.alias = alias;
            return this;
        }

        public UserDto.Builder email(String email) {
            this.email = email;
            return this;
        }

        public UserDto.Builder password(String password) {
            this.password = password;
            return this;
        }

        public UserDto.Builder role(String role) {
            this.role = role;
            return this;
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
