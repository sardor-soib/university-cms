package ua.foxminded.university_cms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ua.foxminded.university_cms.repository.entity.Course;
import ua.foxminded.university_cms.repository.entity.User;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByAliasAndEmail(String alias, String email);

    Optional<User> findByAlias(String alias);

    Optional<User> findByEmail(String email);

    Role getRoleByAlias(String alias);

    @Modifying
    @Query("UPDATE User u SET u.role = :role WHERE u.id = :id")
    void changeRole(@Param("id") Long id, @Param("role") Role role);

    default boolean isEnrollable(Role role){
        return role.equals(Role.STUDENT) || role.equals(Role.TEACHER);
    }

    default boolean isEnrolled(Long id, Course course){

        Optional<User> user = findById(id);
        return user.map(value -> value.getCourses().contains(course)).orElse(false);
    }

    default void enrollToCourse(Long id, Course course){
        findById(id).ifPresent(value -> value.addCourse(course));
    }

    default void unenrollFromCourse(Long id, Course course){
        Optional<User> user = findById(id);

        user.ifPresent(value -> value.getCourses().remove(course));
    }

}