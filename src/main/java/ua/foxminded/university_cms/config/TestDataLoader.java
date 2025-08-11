package ua.foxminded.university_cms.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import ua.foxminded.university_cms.repository.*;
import ua.foxminded.university_cms.repository.entity.Admin;
import ua.foxminded.university_cms.repository.entity.Schedule;
import ua.foxminded.university_cms.repository.entity.Student;
import ua.foxminded.university_cms.repository.entity.Teacher;

import java.util.List;

@Component
@EnableTransactionManagement
@Order(1)
public class TestDataLoader implements ApplicationRunner {

    private static final Logger logger = LoggerFactory.getLogger(TestDataLoader.class);
    private final UserRepository<Student> studentRepository;
    private final UserRepository<Teacher> teacherRepository;
    private final UserRepository<Admin> adminRepository;
    private final GroupRepository groupRepository;
    private final CourseRepository courseRepository;
    private final ScheduleRepository scheduleRepository;
    private final TimeSlotRepository timeSlotRepository;

    public TestDataLoader(UserRepository<Student> studentRepository,
                          UserRepository<Teacher> teacherRepository,
                          UserRepository<Admin> adminRepository,
                          GroupRepository groupRepository,
                          CourseRepository courseRepository,
                          ScheduleRepository scheduleRepository,
                          TimeSlotRepository timeSlotRepository) {
        this.studentRepository = studentRepository;
        this.teacherRepository = teacherRepository;
        this.adminRepository = adminRepository;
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
        List<Student> students = null;
        List<Teacher> teachers = null;
        List<Schedule> schedules = null;

        if (studentRepository.count() == 0) {
            logger.info("Loading test students data...");
            students = TestDataProvider.getTestStudents();
            studentRepository.saveAll(students);
        }
        if (teacherRepository.count() == 0) {
            logger.info("Loading test teachers data...");
            teachers = TestDataProvider.getTestTeachers();
            teacherRepository.saveAll(teachers);
        }
        if (adminRepository.count() == 0) {
            logger.info("Loading test admins data...");
            adminRepository.saveAll(TestDataProvider.getTestAdmins());
        }
        if (groupRepository.count() == 0) {
            logger.info("Loading test groups data...");
            groupRepository.saveAll(TestDataProvider.getTestGroups());
        }
        if (courseRepository.count() == 0) {
            logger.info("Loading test courses data...");
            courseRepository.saveAll(TestDataProvider.getTestCourses());
        }
        if (scheduleRepository.count() == 0 && students != null && teachers != null) {
            logger.info("Loading test schedules data...");
            schedules = TestDataProvider.getTestSchedules(students, teachers);
            scheduleRepository.saveAll(schedules);
        }
        if (timeSlotRepository.count() == 0 && schedules != null) {
            logger.info("Loading test timeslots data...");
            timeSlotRepository.saveAll(TestDataProvider.getTestTimeSlots(schedules));
        }
    }
}
