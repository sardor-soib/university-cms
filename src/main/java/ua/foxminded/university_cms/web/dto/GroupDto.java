package ua.foxminded.university_cms.web.dto;

public record GroupDto(
        Long id,
        String name
) {

    public static GroupDto.Builder builder() {
        return new GroupDto.Builder();
    }

    public static class Builder {
        private Long id;
        private String name;

        public GroupDto.Builder id(Long id) {
            this.id = id;
            return this;
        }

        public GroupDto.Builder name(String name) {
            this.name = name;
            return this;
        }

        public GroupDto build() {
            return new GroupDto(id, name);
        }
    }
}
