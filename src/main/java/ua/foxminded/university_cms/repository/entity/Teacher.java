package ua.foxminded.university_cms.repository.entity;

import ua.foxminded.university_cms.repository.Role;

import java.util.List;

public class Teacher extends User {

    private List<Course> teachingCourses;

    private Schedule schedule;

    public Teacher() {
        super();
        this.role = Role.TEACHER;
    }

    public Teacher(Long id, String firstName, String lastName, String alias, String email, String password, List<Course> teachingCourses) {
        super(id, firstName, lastName, alias, email, password);
        this.role = Role.TEACHER;
        this.teachingCourses = teachingCourses;
    }

    public List<Course> getTeachingCourses() {
        return teachingCourses;
    }

    public void setTeachingCourses(List<Course> teachingCourses) {
        this.teachingCourses = teachingCourses;
    }

    public Schedule getSchedule() {
        return schedule;
    }

    public void setSchedule(Schedule schedule) {
        this.schedule = schedule;
    }

}
