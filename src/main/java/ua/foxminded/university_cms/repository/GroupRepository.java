package ua.foxminded.university_cms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ua.foxminded.university_cms.repository.entity.Group;

import java.util.List;
import java.util.Optional;

@Repository
public interface GroupRepository extends JpaRepository<Group, Long> {

    Optional<List<Group>> findByName(String name);

    Optional<List<Group>> findByNameContainingIgnoreCase(String name);

    @Query("SELECT g FROM Group g WHERE SIZE(g.users) = :count")
    Optional<List<Group>> findByUserCount(@Param("count") Integer count);

    @Modifying
    @Query(value = "UPDATE users SET group_id = :groupId WHERE user_id = :userId", nativeQuery = true)
    void addUserToGroup(@Param("groupId") Long groupId, @Param("userId") Long userId);

    @Modifying
    @Query(value = "UPDATE users SET group_id = NULL WHERE user_id = :userId AND group_id = :groupId", nativeQuery = true)
    void removeUsersFromGroup(@Param("groupId") Long groupId, @Param("userId") Long userId);
}
