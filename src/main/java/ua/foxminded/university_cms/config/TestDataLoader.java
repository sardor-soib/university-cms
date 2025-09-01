package ua.foxminded.university_cms.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import ua.foxminded.university_cms.repository.*;
import ua.foxminded.university_cms.repository.entity.Schedule;
import ua.foxminded.university_cms.repository.entity.TimeSlot;
import ua.foxminded.university_cms.repository.entity.User;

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

    private List<User> savedUsers;
    private List<Schedule> savedSchedules;
    private List<TimeSlot> savedTimeSlots;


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

        if (userRepository.count() == 0) {
            logger.info("Loading test users data...");
            //master admin
            userRepository.save(User.builder().role(Role.ADMIN).fullName("ADMINISTRATOR").alias("admin").password("admin").email("").build());
            userRepository.saveAll(TestDataProvider.getTestUsers());
        }

        savedUsers = userRepository.findAll();

        if (scheduleRepository.count() == 0) {
            logger.info("Loading test schedules data...");
            scheduleRepository.saveAll(TestDataProvider.getTestSchedules(savedUsers));
        }

        savedSchedules = scheduleRepository.findAll();

        if (timeSlotRepository.count() == 0) {
            logger.info("Loading test time slots data...");
            List<TimeSlot> timeSlots = TestDataProvider.getTestTimeSlotsForSchedules(savedSchedules);
            timeSlotRepository.saveAll(timeSlots);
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
