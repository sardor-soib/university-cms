package ua.foxminded.university_cms.repository.entity;

import jakarta.persistence.*;
import ua.foxminded.university_cms.repository.Role;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users", schema = "university_cms")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id", nullable = false)
    Long id;

    @Column(name = "full_name", nullable = false)
    String fullName;

    @Column(name = "alias", nullable = false, unique = true)
    String alias;

    @Column(name = "email", nullable = false, unique = true)
    String email;

    @Column(name = "password_hash", nullable = false)
    String password;

    @Enumerated(EnumType.STRING)
    @Column(name = "role")
    private Role role;

    //Specific fields for Teacher and Student

    @Column(name = "academic_year")
    private Integer year;

    @Column(name = "major")
    private String major;

    @ManyToOne()
    @JoinColumn(name = "schedule_id")
    private Schedule schedule;

    @ManyToOne
    @JoinColumn(name = "group_id")
    private Group group;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "users_courses",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private Set<Course> courses = new HashSet<>();


    public User() {
    }

    public User(Long id, String fullName, String alias, String email, String password, Role role, String major, Integer year, Schedule schedule, Group group, Set<Course> courses) {
        this.id = id;
        this.fullName = fullName;
        this.alias = alias;
        this.email = email;
        this.password = password;
        this.role = role;
        this.major = major == null ? "" : major;
        this.year = year == null ? 0 : year;
        this.schedule = schedule;
        this.group = group;
        this.courses = courses == null ? new HashSet<>() : courses;
    }

    public static Builder builder() {
        return new Builder();
    }

    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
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

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public Schedule getSchedule() {
        return schedule;
    }

    public void setSchedule(Schedule schedule) {
        this.schedule = schedule;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public Group getGroup() {
        return group;
    }

    public void setGroup(Group group) {
        this.group = group;
    }

    public Set<Course> getCourses() {
        return courses;
    }

    public void setCourses(Set<Course> courses) {
        this.courses = courses;
    }

    public void addCourse(Course course) {
        this.courses.add(course);
    }

    public static class Builder {
        private Long id;
        private String fullName;
        private String alias;
        private String email;
        private String password;
        private Role role;
        private String major;
        private Integer year;
        private Schedule schedule;
        private Group group;
        private Set<Course> courses;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder fullName(String fullName) {
            this.fullName = fullName;
            return this;
        }

        public Builder alias(String alias) {
            this.alias = alias;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder password(String password) {
            this.password = password;
            return this;
        }

        public Builder role(Role role) {
            this.role = role;
            return this;
        }

        public Builder major(String major) {
            this.major = major;
            return this;
        }

        public Builder year(Integer year) {
            this.year = year;
            return this;
        }

        public Builder schedule(Schedule schedule) {
            this.schedule = schedule;
            return this;
        }

        public Builder group(Group group) {
            this.group = group;
            return this;
        }

        public Builder courses(Set<Course> courses) {
            this.courses = courses;
            return this;
        }

        public User build() {
            return new User(id, fullName, alias, email, password, role, major, year, schedule, group, courses);
        }
    }
}
