package ua.foxminded.university_cms.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.security.crypto.password.PasswordEncoder;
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
    private final PasswordEncoder passwordEncoder;

    public TestDataLoader(UserRepository userRepository,
                          GroupRepository groupRepository,
                          CourseRepository courseRepository,
                          ScheduleRepository scheduleRepository,
                          TimeSlotRepository timeSlotRepository,
                          PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.groupRepository = groupRepository;
        this.courseRepository = courseRepository;
        this.scheduleRepository = scheduleRepository;
        this.timeSlotRepository = timeSlotRepository;
        this.passwordEncoder = passwordEncoder;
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

        //test users for each role with simple credentials
        if (userRepository.count() == 0) {
            logger.info("Loading test users data...");
            userRepository.save(User.builder().role(Role.ADMIN).fullName("ADMINISTRATOR").alias("admin").password(passwordEncoder.encode("admin")).email("admin@test.com").build());
            userRepository.save(User.builder().role(Role.STUDENT).fullName("TEST STUDENT").alias("student").password(passwordEncoder.encode("student")).email("student@test.com").build());
            userRepository.save(User.builder().role(Role.TEACHER).fullName("TEST TEACHER").alias("teacher").password(passwordEncoder.encode("teacher")).email("teacher@test.com").build());
            userRepository.save(User.builder().role(Role.STAFF).fullName("TEST STAFF").alias("staff").password(passwordEncoder.encode("staff")).email("staff@test.com").build());
            userRepository.saveAll(TestDataProvider.getTestUsers(passwordEncoder));
        }

        //test schedules with empty timeslots
        final List<User> savedUsers = userRepository.findAll();
        if (scheduleRepository.count() == 0) {
            logger.info("Loading test schedules data...");
            scheduleRepository.saveAll(TestDataProvider.getTestSchedules(savedUsers));
        }

        //test timeslots
        final List<Schedule> savedSchedules = scheduleRepository.findAll();
        if (timeSlotRepository.count() == 0) {
            logger.info("Loading test timeslots data...");
            timeSlotRepository.saveAll(TestDataProvider.getTestTimeSlots(savedSchedules));
        }

        //test groups
        if (groupRepository.count() == 0) {
            logger.info("Loading test groups data...");
            groupRepository.saveAll(TestDataProvider.getTestGroups());
        }

        //test courses
        if (courseRepository.count() == 0) {
            logger.info("Loading test courses data...");
            courseRepository.saveAll(TestDataProvider.getTestCourses());
        }

        //test enrollments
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
