package ua.foxminded.university_cms.repository.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import ua.foxminded.university_cms.repository.Role;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Teacher extends User {

    @ManyToOne
    @JoinColumn(name = "schedule_id")
    private Schedule schedule;

    @ManyToMany
    @JoinTable(
            name = "users_courses",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private Set<Course> teachingCourses = new HashSet<>();

    public Teacher() {
        super();
        this.role = Role.TEACHER;
    }

    public Teacher(Long id, String fullName, String alias, String email, String password) {
        super(id, fullName, alias, email, password);
        this.role = Role.TEACHER;
    }

    public Set<Course> getTeachingCourses() {
        return teachingCourses;
    }

    public void setTeachingCourses(Set<Course> teachingCourses) {
        this.teachingCourses = teachingCourses;
    }

    public Schedule getSchedule() {
        return schedule;
    }

    public void setSchedule(Schedule schedule) {
        this.schedule = schedule;
    }
}
