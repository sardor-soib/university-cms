package ua.foxminded.university_cms.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import ua.foxminded.university_cms.repository.Activity;
import ua.foxminded.university_cms.repository.Role;
import ua.foxminded.university_cms.repository.entity.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

public class TestDataProvider {

    private static final String[] firstNames = {
            "Alexander", "Sophia", "Benjamin", "Olivia", "William",
            "Emma", "James", "Ava", "Michael", "Isabella",
            "Daniel", "Mia", "Matthew", "Charlotte", "David",
            "Amelia", "Joseph", "Harper", "Samuel", "Evelyn"};

    private static final String[] lastNames = {
            "Smith", "Johnson", "Williams", "Brown", "Jones",
            "Garcia", "Miller", "Davis", "Rodriguez", "Martinez",
            "Hernandez", "Lopez", "Gonzalez", "Wilson", "Anderson",
            "Thomas", "Taylor", "Moore", "Jackson", "Martin"};

    private static final List<String> groupNames = Arrays.asList(
            "AB-12", "CD-34", "EF-56", "GH-78", "IJ-90",
            "KL-21", "MN-43", "OP-65", "QR-87", "ST-09"
    );
    private static final List<String> courseNames = Arrays.asList(
            "Mathematics", "Physics", "Chemistry", "Biology", "History",
            "Geography", "Literature", "Computer Science", "Art", "Music"
    );
    private static final Random random = new Random();
    private static final Logger logger = LoggerFactory.getLogger(TestDataProvider.class);

    private TestDataProvider() {
        throw new IllegalStateException("Utility class");
    }

    static List<Group> getTestGroups() {
        logger.info("Generating test groups data");
        return groupNames.stream()
                .map(name -> new Group(null, name)).toList();
    }

    static List<Course> getTestCourses() {
        logger.info("Generating test courses data");
        return courseNames.stream()
                .map(name -> new Course(null, name, "Description for " + name)).toList();
    }

    static List<User> getTestUsers(PasswordEncoder passwordEncoder) {
        logger.info("Generating test users data");
        return new ArrayList<>(LongStream.range(1, 200).mapToObj(i -> { //200 test users
            String fullName = firstNames[random.nextInt(20)] + " " + lastNames[random.nextInt(20)];
            Role role = Role.getRandomRole();
            return new User(
                    null,
                    fullName,
                    generateAlias(fullName, i),
                    generateEmail(fullName, i),
                    passwordEncoder.encode("Password" + i),
                    role,
                    "Major",
                    0,
                    null, //setting schedule and enrollments implemented separately
                    null,
                    null
            );
        }).toList());
    }

    //generating alias from full name and id as John Doe -> johdoe + id
    static String generateAlias(String name, Long i) {
        String[] parts = name.toLowerCase().split(" ");
        String alias = parts[0].substring(0, Math.min(3, parts[0].length()));
        if (parts.length > 1) {
            alias += parts[1].substring(0, Math.min(3, parts[1].length()));
        }
        return alias + i;
    }

    static String generateEmail(String name, Long i) {
        return name.toLowerCase().replaceAll("[^a-z]", "_") + i + "@example.com";
    }

    //test schedules with empty timeslots and current datetime
    static List<Schedule> getTestSchedules(List<User> users) {
        logger.info("Generating test schedules with timeslots");

        return IntStream.range(0, Math.min(users.size() * 2, 20))
                .mapToObj(i -> {
                    User owner = i < users.size() ? users.get(i) : users.get(i - users.size());
                    return new Schedule(null, owner, LocalDate.now(), new ArrayList<>());
                })
                .toList();
    }

    //test timeslots with time range from 9:00, sorted by start time
    static List<TimeSlot> getTestTimeSlots(List<Schedule> schedules) {
        logger.info("Generating test timeslots for schedules");

        List<TimeSlot> allTimeSlots = new ArrayList<>();

        for (Schedule schedule : schedules) {
            List<TimeSlot> scheduleTimeSlots = IntStream.range(0, 5)
                    .mapToObj(j -> {
                        LocalTime startTime = LocalTime.of(9, 0).plusMinutes(j * 90L);
                        LocalTime endTime = startTime.plusMinutes(90);
                        Activity activity = Activity.FREE_TIME;
                        String room = "0";

                        return new TimeSlot(null, startTime, endTime, activity, room, schedule);
                    })
                    .toList();
            allTimeSlots.addAll(scheduleTimeSlots);
        }
        return allTimeSlots;
    }
}
