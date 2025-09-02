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
import ua.foxminded.university_cms.repository.entity.Schedule;
import ua.foxminded.university_cms.repository.entity.User;
import ua.foxminded.university_cms.service.impl.ScheduleService;
import ua.foxminded.university_cms.service.impl.TimeSlotService;
import ua.foxminded.university_cms.web.dto.TimeSlotDto;

import java.time.LocalTime;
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
    private final TimeSlotService timeSlotService;
    private final ScheduleService scheduleService;

    public TestDataLoader(UserRepository userRepository,
                          GroupRepository groupRepository,
                          CourseRepository courseRepository,
                          ScheduleRepository scheduleRepository,
                          TimeSlotRepository timeSlotRepository,
                          TimeSlotService timeSlotService,
                          ScheduleService scheduleService) {
        this.userRepository = userRepository;
        this.groupRepository = groupRepository;
        this.courseRepository = courseRepository;
        this.scheduleRepository = scheduleRepository;
        this.timeSlotRepository = timeSlotRepository;
        this.timeSlotService = timeSlotService;
        this.scheduleService = scheduleService;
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

        logger.info("Creating basic timeslots...");
        for (int i = 0; i < 5; i++) {
            TimeSlotDto timeSlotDto = TimeSlotDto.builder()
                    .startTime(LocalTime.of(8 + i, 0).toString())
                    .endTime(LocalTime.of(9 + i, 0).toString())
                    .room("Room " + (100 + i))
                    .activity(Activity.values()[i % Activity.values().length].name())
                    .build();
            
            TimeSlotDto created = timeSlotService.create(timeSlotDto);
            logger.info("Created basic timeslot ID: {}", created.id());
        }
        logger.info("Total timeslots after creation: {}", timeSlotRepository.count());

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
