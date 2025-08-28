package ua.foxminded.university_cms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ua.foxminded.university_cms.repository.entity.Group;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
public interface GroupRepository extends JpaRepository<Group, Long> {

    Optional<List<Group>> findByNameContainingIgnoreCase(String name);

    @Query("SELECT g FROM Group g WHERE SIZE(g.users) = :count")
    List<Group> findByUserCount(@Param("count") Integer count) throws SQLException;
}