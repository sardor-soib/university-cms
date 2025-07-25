package ua.foxminded.university_cms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.foxminded.university_cms.repository.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByUsername(String username);

    User findByEmail(String email);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);
}
