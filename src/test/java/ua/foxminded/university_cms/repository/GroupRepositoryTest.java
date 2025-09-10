package ua.foxminded.university_cms.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;
import ua.foxminded.university_cms.repository.entity.Group;

import java.sql.SQLException;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest(includeFilters = @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE, classes = GroupRepository.class))
@ActiveProfiles("test")
@Sql(scripts = "/test-data.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
class GroupRepositoryTest {

    @Autowired
    private GroupRepository groupRepository;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    void findByUserCount_shouldReturnGroupsWithCorrectUserCount() throws SQLException {
        // Test data:
        // Group 1 (GX-01) has 1 student (Test User One)
        // Group 2 (GY-02) has 2 students (Test User Two, Test User Three)
        // Group 3 (GZ-03) has 0 students

        List<Group> foundGroups = groupRepository.findByUserCount(0);
        assertThat(foundGroups).hasSize(1);
        assertThat(foundGroups.get(0).getName()).isEqualTo("GZ-03");

        foundGroups = groupRepository.findByUserCount(1);
        assertThat(foundGroups).hasSize(1);
        assertThat(foundGroups.get(0).getName()).isEqualTo("GX-01");

        foundGroups = groupRepository.findByUserCount(2);
        assertThat(foundGroups).hasSize(1);
        assertThat(foundGroups.get(0).getName()).isEqualTo("GY-02");
    }
}