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

    @Query("SELECT g FROM Group g WHERE SIZE(g.students) = :count")
    Optional<List<Group>> findByStudentCount(@Param("count") Integer count);

    @Modifying
    @Query(value = "UPDATE students SET group_id = :groupId WHERE user_id = :studentId", nativeQuery = true)
    void addStudentToGroup(@Param("groupId") Long groupId, @Param("studentId") Long studentId);

    @Modifying
    @Query(value = "UPDATE students SET group_id = NULL WHERE user_id = :studentId AND group_id = :groupId", nativeQuery = true)
    void removeStudentFromGroup(@Param("groupId") Long groupId, @Param("studentId") Long studentId);
}
