package ua.foxminded.university_cms.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import ua.foxminded.university_cms.repository.*;
import ua.foxminded.university_cms.repository.entity.Schedule;
import ua.foxminded.university_cms.repository.entity.User;


import java.util.ArrayList;
import java.util.List;

@Component
@EnableTransactionManagement
@Order(1)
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
        List<User> users = new ArrayList<>();

        List<Schedule> schedules = new ArrayList<>();
        if (scheduleRepository.count() == 0) {
            logger.info("Loading test schedules data...");
            schedules = TestDataProvider.getTestSchedules(users);
            scheduleRepository.saveAll(schedules);
        }

        if (timeSlotRepository.count() == 0) {
            logger.info("Loading test timeslots data...");
            timeSlotRepository.saveAll(TestDataProvider.getTestTimeSlots(schedules));
        }

        if (userRepository.count() == 0) {
            logger.info("Loading test users data...");
            //master admin
            userRepository.save(User.builder().role(Role.ADMIN).fullName("ADMINISTRATOR").alias("admin").password("admin").email("").build());

            users = TestDataProvider.getTestUsers();
            userRepository.saveAll(users);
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
