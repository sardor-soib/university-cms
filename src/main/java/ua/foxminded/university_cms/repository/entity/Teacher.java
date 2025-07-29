package ua.foxminded.university_cms.repository.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import ua.foxminded.university_cms.repository.Role;

import java.util.Set;

@Entity
@Table(name = "teachers")
public class Teacher extends User {

    private Set<Long> teachingCourses;

    private Long scheduleId;

    public Teacher() {
        super();
        this.role = Role.TEACHER;
    }

    public Teacher(Long id, String firstName, String lastName, String alias, String email, String password, Set<Long> teachingCourses) {
        super(id, firstName, lastName, alias, email, password);
        this.role = Role.TEACHER;
        this.teachingCourses = teachingCourses;
    }

    public Set<Long> getTeachingCourses() {
        return teachingCourses;
    }

    public void setTeachingCourses(Set<Long> teachingCourses) {
        this.teachingCourses = teachingCourses;
    }

    public Long getScheduleId() {
        return scheduleId;
    }

    public void setSchedule(Long scheduleId) {
        this.scheduleId = scheduleId;
    }
}
