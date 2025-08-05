package ua.foxminded.university_cms.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import ua.foxminded.university_cms.repository.CourseRepository;
import ua.foxminded.university_cms.repository.GroupRepository;
import ua.foxminded.university_cms.repository.UserRepository;
import ua.foxminded.university_cms.repository.entity.Student;
import ua.foxminded.university_cms.repository.entity.Teacher;

@Component
@EnableTransactionManagement
@Order(1)
public class TestDataLoader implements ApplicationRunner {

    private static final Logger logger = LoggerFactory.getLogger(TestDataLoader.class);
    private final UserRepository<Student> studentRepository;
    private final UserRepository<Teacher> teacherRepository;
    private final GroupRepository groupRepository;
    private final CourseRepository courseRepository;


    public TestDataLoader(UserRepository<Student> studentRepository, UserRepository<Teacher> teacherRepository, GroupRepository groupRepository, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.teacherRepository = teacherRepository;
        this.groupRepository = groupRepository;
        this.courseRepository = courseRepository;
    }

    @Override
    public void run(ApplicationArguments args) {
        try {
            logger.info("Starting test data loading...");
            loadTestData();
        } catch (Exception e) {
            logger.error("Failed to load test data: {}", e.getMessage(), e);
            System.exit(1);
        }
    }

    private void loadTestData() {
        if (studentRepository.count() == 0) {
            logger.info("Loading test students data...");
            studentRepository.saveAll(TestDataProvider.getTestStudents());
        }
        if (teacherRepository.count() == 0) {
            logger.info("Loading test teachers data...");
            teacherRepository.saveAll(TestDataProvider.getTestTeachers());
        }
        if (groupRepository.count() == 0) {
            logger.info("Loading test groups data...");
            groupRepository.saveAll(TestDataProvider.getTestGroups());
        }
        if (courseRepository.count() == 0) {
            logger.info("Loading test courses data...");
            courseRepository.saveAll(TestDataProvider.getTestCourses());
        }
    }
}
