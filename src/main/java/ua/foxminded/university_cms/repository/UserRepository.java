package ua.foxminded.university_cms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.foxminded.university_cms.repository.entity.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByAlias(String alias);

    Optional<User> findByEmail(String email);

    boolean isExist(String username, String email);
}
