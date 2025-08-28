package ua.foxminded.university_cms.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ua.foxminded.university_cms.repository.Activity;
import ua.foxminded.university_cms.repository.Role;
import ua.foxminded.university_cms.repository.entity.*;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Month;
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

    static List<User> getTestUsers() {
        logger.info("Generating test users data");
        return new ArrayList<>(LongStream.range(1, 200).mapToObj(i -> {
            String fullName = firstNames[random.nextInt(20)] + " " + lastNames[random.nextInt(20)];
            Role role = Role.getRandomRole();
            return new User(
                    null,
                    fullName,
                    generateAlias(fullName, i),
                    generateEmail(fullName, i),
                    "Password" + i,
                    role,
                    "Major",
                    0,
                    null,
                    null,
                    null
            );
        }).toList());
    }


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

    static List<Schedule> getTestSchedules(List<User> users) {
        logger.info("Generating test schedules with timeslots");

        return IntStream.range(0, Math.min(users.size() * 2, 20)) // up to 20
                .mapToObj(i -> {
                    User owner = i < users.size() ? users.get(i) : users.get(i - users.size());

                    Schedule schedule = new Schedule(
                            null,
                            owner,
                            LocalDate.now(),
                            new ArrayList<>()
                    );

                    // Generate 5 timeslots for this schedule
                    IntStream.range(0, 5).forEach(slotIndex -> {
                        LocalTime startTime = LocalTime.of(8 + slotIndex * 2, 0);

                        TimeSlot slot = new TimeSlot(
                                null,
                                startTime,
                                startTime.plusHours(2),
                                Activity.values()[random.nextInt(Activity.values().length)],
                                "Room " + (100 + random.nextInt(50)),
                                schedule // link back
                        );

                        schedule.getTimeSlots().add(slot);
                    });

                    return schedule;
                })
                .toList();
    }
}
