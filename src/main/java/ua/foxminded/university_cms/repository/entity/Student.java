package ua.foxminded.university_cms.repository.entity;

import jakarta.persistence.*;
import ua.foxminded.university_cms.repository.HasCourse;
import ua.foxminded.university_cms.repository.Role;

import java.util.HashSet;
import java.util.Set;

@Entity
@DiscriminatorValue("STUDENT")
public class Student extends User implements HasCourse {

    @Column(name = "major", nullable = false)
    private String major;

    @Column(name = "year", nullable = false)
    private int year;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "schedule_id")
    private Schedule schedule;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "group_id")
    private Group group;

    @ManyToMany
    @JoinTable(
            name = "users_courses", // unified join table for all users
            joinColumns = @JoinColumn(name = "user_id"), // FK to users table
            inverseJoinColumns = @JoinColumn(name = "course_id") // FK to courses table
    )
    private Set<Course> courses = new HashSet<>();


    public Student() {
        super();
    }

    public Student(Long id, String fullName, String alias, String email, String password,
                   String major, int year) {
        super(id, fullName, alias, email, password);
        this.major = major;
        this.year = year;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public Schedule getSchedule() {
        return schedule;
    }

    public void setSchedule(Schedule schedule) {
        this.schedule = schedule;
    }

    @Override
    public Set<Course> getCourses() {
        return courses;
    }

    public void setCourses(Set<Course> courses) {
        this.courses = courses;
    }

    public Group getGroup() {
        return group;
    }

    public void setGroup(Group group) {
        this.group = group;
    }

    @Override
    public Role getRole() {
        return Role.STUDENT;
    }
}
