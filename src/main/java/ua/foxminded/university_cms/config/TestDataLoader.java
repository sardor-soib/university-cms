package ua.foxminded.university_cms.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.transaction.annotation.Transactional;
import ua.foxminded.university_cms.repository.*;
import ua.foxminded.university_cms.repository.entity.Course;
import ua.foxminded.university_cms.repository.entity.Schedule;
import ua.foxminded.university_cms.repository.entity.User;

import java.util.HashSet;
import java.util.List;

@Component
@EnableTransactionManagement
@Order(1)
@Profile("!test")
public class TestDataLoader implements ApplicationRunner {

    private static final Logger logger = LoggerFactory.getLogger(TestDataLoader.class);
    private final UserRepository userRepository;
    private final GroupRepository groupRepository;
    private final CourseRepository courseRepository;
    private final ScheduleRepository scheduleRepository;
    private final TimeSlotRepository timeSlotRepository;

    public TestDataLoader(UserRepository userRepository,
                          GroupRepository groupRepository,
                          CourseRepository courseRepository,
                          ScheduleRepository scheduleRepository,
                          TimeSlotRepository timeSlotRepository) {
        this.userRepository = userRepository;
        this.groupRepository = groupRepository;
        this.courseRepository = courseRepository;
        this.scheduleRepository = scheduleRepository;
        this.timeSlotRepository = timeSlotRepository;
    }

    @Override
    @Transactional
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

        if (userRepository.count() == 0) {
            logger.info("Loading test users data...");
            //master admin
            userRepository.save(User.builder().role(Role.ADMIN).fullName("ADMINISTRATOR").alias("admin").password("admin").email("").build());
            userRepository.saveAll(TestDataProvider.getTestUsers());
        }

        final List<User> savedUsers = userRepository.findAll();

        if (scheduleRepository.count() == 0) {
            logger.info("Loading test schedules data...");
            scheduleRepository.saveAll(TestDataProvider.getTestSchedules(savedUsers));
        }

        final List<Schedule> savedSchedules = scheduleRepository.findAll();

        if (timeSlotRepository.count() == 0) {
            logger.info("Loading test timeslots data...");
            timeSlotRepository.saveAll(TestDataProvider.getTestTimeSlots(savedSchedules));
        }

        if (groupRepository.count() == 0) {
            logger.info("Loading test groups data...");
            groupRepository.saveAll(TestDataProvider.getTestGroups());
        }

        if (courseRepository.count() == 0) {
            logger.info("Loading test courses data...");
            courseRepository.saveAll(TestDataProvider.getTestCourses());
        }
        final List<User> students = userRepository.findAllByRole(Role.STUDENT);
        final List<User> teachers = userRepository.findAllByRole(Role.TEACHER);
        final List<Course> courses = courseRepository.findAll();

        // For students - enroll in 5 courses
        for (User student : students) {
            List<Course> coursesToEnroll = courses.subList(0, Math.min(5, courses.size()));
            student.setCourses(new HashSet<>(coursesToEnroll));
        }

        // For teachers - enroll in 3 courses
        for (User teacher : teachers) {
            List<Course> coursesToEnroll = courses.subList(0, Math.min(3, courses.size()));
            teacher.setCourses(new HashSet<>(coursesToEnroll));
        }
    }
}
