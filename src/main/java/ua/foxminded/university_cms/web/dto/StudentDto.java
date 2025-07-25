package ua.foxminded.university_cms.web.dto;

public class StudentDto extends UserDto {

    private String major;
    private Integer year;

    public StudentDto(String major, Integer year) {
        super();
        this.major = major;
        this.year = year;
    }
}