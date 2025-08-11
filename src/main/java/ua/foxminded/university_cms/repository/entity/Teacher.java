package ua.foxminded.university_cms.repository.entity;

import jakarta.persistence.*;
import ua.foxminded.university_cms.repository.HasCourse;
import ua.foxminded.university_cms.repository.Role;

import java.util.HashSet;
import java.util.Set;

@Entity
@DiscriminatorValue("TEACHER")
public class Teacher extends User implements HasCourse {

    @ManyToOne
    @JoinColumn(name = "schedule_id")
    private Schedule schedule;

    @ManyToMany
    @JoinTable(
            name = "users_courses",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private Set<Course> courses = new HashSet<>();

    public Teacher() {
        super();
    }

    public Teacher(Long id, String fullName, String alias, String email, String password) {
        super(id, fullName, alias, email, password);
    }

    @Override
    public Set<Course> getCourses() {
        return courses;
    }

    public void setCourses(Set<Course> courses) {
        this.courses = courses;
    }

    public Schedule getSchedule() {
        return schedule;
    }

    public void setSchedule(Schedule schedule) {
        this.schedule = schedule;
    }

    @Override
    public Role getRole() {
        return Role.TEACHER;
    }
}
