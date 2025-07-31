package ua.foxminded.university_cms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;
import ua.foxminded.university_cms.repository.entity.User;

import java.util.Optional;

@NoRepositoryBean
public interface UserRepository<T extends User> extends JpaRepository<T, Long> {

    boolean existsByAliasAndEmail(String alias, String email);

    Optional<T> findByAlias(String alias);

    Optional<T> findByEmail(String email);
}