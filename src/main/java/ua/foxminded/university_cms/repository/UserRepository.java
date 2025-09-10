package ua.foxminded.university_cms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ua.foxminded.university_cms.repository.entity.Course;
import ua.foxminded.university_cms.repository.entity.Group;
import ua.foxminded.university_cms.repository.entity.User;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByFullName(String fullName);

    Optional<User> findByAlias(String alias);

    Optional<User> findByEmail(String email);

    List<User> findByGroup(Group group);

    // Only searches from the beginning of the field
    @Query("""
            SELECT u FROM User u
            WHERE LOWER(u.fullName) LIKE LOWER(CONCAT(:query, '%'))
               OR LOWER(u.email)    LIKE LOWER(CONCAT(:query, '%'))
               OR LOWER(u.alias)    LIKE LOWER(CONCAT(:query, '%'))
            """)
    List<User> findByKeyFieldsContainingIgnoreCase(String query) throws java.sql.SQLException;

    List<User> findAllByRole(Role role);

    Role getRoleByAlias(String alias);

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("UPDATE User u SET u.role = :role WHERE u.id = :id")
    void changeRole(@Param("id") Long id, @Param("role") Role role) throws java.sql.SQLException;

    default boolean isEnrollable(User user) {
        return user.getRole().equals(Role.STUDENT) || (user.getRole().equals(Role.TEACHER) && user.getCourses().size() < 3);
    }

    default boolean isEnrolled(Long id, Course course) {

        Optional<User> user = findById(id);
        return user.map(value -> value.getCourses().contains(course)).orElse(false);
    }

    default void enrollToCourse(Long id, Course course) {
        findById(id).ifPresent(value -> value.addCourse(course));
    }

    default void unenrollFromCourse(Long id, Course course) {
        Optional<User> user = findById(id);

        user.ifPresent(value -> value.getCourses().remove(course));
    }

    default boolean isAssignedToGroup(Long id) {
        return findById(id).map(value -> value.getGroup() != null).orElse(false);
    }

    default void assignToGroup(Long id, Group group) {
        findById(id).ifPresent(entity -> entity.setGroup(group));
    }

    default void unassignFromGroup(Long id, Group group) {
        findById(id).ifPresent(entity -> entity.setGroup(null));
    }


}