package ua.foxminded.university_cms.web.dto;

public class AdminDto extends UserDto {

    public static AdminDto.Builder builder() {
        return new AdminDto.Builder();
    }

    public static class Builder extends UserDto.Builder<Builder> {

        @Override
        public AdminDto build() {
            AdminDto dto = new AdminDto();
            dto.id = this.id;
            dto.firstName = this.firstName;
            dto.lastName = this.lastName;
            dto.alias = this.alias;
            dto.email = this.email;
            dto.password = this.password;
            dto.role = this.role;
            return dto;
        }
    }
}
