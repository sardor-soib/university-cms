package ua.foxminded.university_cms.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ua.foxminded.university_cms.repository.Activity;
import ua.foxminded.university_cms.repository.entity.*;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.time.Month;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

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

    static List<Student> getTestStudents() {
        logger.info("Generating test students data");
        
        // Add basic student
        List<Student> students = new java.util.ArrayList<>();
        students.add(new Student(null, "Student User", "student", "student@example.com", "password", "Computer Science", 2));
        
        // Add random students
        students.addAll(java.util.stream.IntStream.range(0, 199)
                .mapToObj(i -> {
                    String fullName = firstNames[random.nextInt(20)] + " " + lastNames[random.nextInt(20)];
                    return new Student(
                            null,
                            fullName,
                            generateAlias(fullName, i),
                            generateEmail(fullName, i),
                            "Password" + i,
                            "Major",
                            random.nextInt(4) + 1
                    );
                })
                .toList());
        
        return students;
    }

    static List<Teacher> getTestTeachers() {
        logger.info("Generating test teachers data");
        
        // Add basic teacher
        List<Teacher> teachers = new java.util.ArrayList<>();
        teachers.add(new Teacher(null, "Teacher User", "teacher", "teacher@example.com", "password"));
        
        // Add random teachers
        teachers.addAll(java.util.stream.IntStream.range(0, 9)
                .mapToObj(i -> {
                    String fullName = firstNames[random.nextInt(20)] + " " + lastNames[random.nextInt(20)];
                    return new Teacher(
                            null,
                            fullName,
                            generateAlias(fullName, i),
                            generateEmail(fullName, i),
                            "Password" + i
                    );
                })
                .toList());
        
        return teachers;
    }

    static List<Admin> getTestAdmins() {
        logger.info("Generating test admins data");
        
        // Add basic admin
        List<Admin> admins = new java.util.ArrayList<>();
        admins.add(new Admin(null, "Admin User", "admin", "admin@example.com", "password"));
        
        // Add random admins
        admins.addAll(java.util.stream.IntStream.range(0, 2)
                .mapToObj(i -> {
                    String fullName = firstNames[random.nextInt(20)] + " " + lastNames[random.nextInt(20)];
                    return new Admin(
                            null,
                            fullName,
                            generateAlias(fullName, i),
                            generateEmail(fullName, i),
                            "Password" + i
                    );
                })
                .toList());
        
        return admins;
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


    static String generateAlias(String name, int i) {
        String[] parts = name.toLowerCase().split(" ");
        String alias = parts[0].substring(0, Math.min(3, parts[0].length()));
        if (parts.length > 1) {
            alias += parts[1].substring(0, Math.min(3, parts[1].length()));
        }
        return alias + i;
    }

    static String generateEmail(String name, int i) {
        return name.toLowerCase().replaceAll("[^a-z]", "_") + i + "@example.com";
    }

    static List<Schedule> getTestSchedules(List<Student> students, List<Teacher> teachers) {
        logger.info("Generating test schedules data");
        return java.util.stream.IntStream.range(0, Math.min(students.size() + teachers.size(), 20))
                .mapToObj(i -> {
                    User owner = i < students.size() ? students.get(i) : teachers.get(i - students.size());
                    return new Schedule(
                            null,
                            owner,
                            Month.values()[random.nextInt(12)],
                            random.nextInt(28) + 1,
                            DayOfWeek.values()[random.nextInt(7)],
                            null
                    );
                })
                .toList();
    }

    static List<TimeSlot> getTestTimeSlots(List<Schedule> schedules) {
        logger.info("Generating test timeslots data");
        return schedules.stream()
                .flatMap(schedule -> java.util.stream.IntStream.range(0, random.nextInt(3) + 1)
                        .mapToObj(i -> {
                            LocalTime startTime = LocalTime.of(8 + i * 2, 0);
                            return new TimeSlot(
                                    null,
                                    startTime,
                                    startTime.plusHours(2),
                                    Activity.values()[random.nextInt(Activity.values().length)],
                                    "Room " + (100 + random.nextInt(50)),
                                    schedule
                            );
                        }))
                .toList();
    }
}
