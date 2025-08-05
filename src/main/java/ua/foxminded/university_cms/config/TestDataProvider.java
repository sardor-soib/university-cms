package ua.foxminded.university_cms.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ua.foxminded.university_cms.repository.entity.Course;
import ua.foxminded.university_cms.repository.entity.Group;
import ua.foxminded.university_cms.repository.entity.Student;
import ua.foxminded.university_cms.repository.entity.Teacher;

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
        return java.util.stream.IntStream.range(0, 200)
                .mapToObj(i -> {
                    String fullName = firstNames[random.nextInt(20)] + " " + lastNames[random.nextInt(20)];
                    return new Student(
                            null,
                            fullName,
                            generateAlias(fullName),
                            generateEmail(fullName),
                            "Password" + i,
                            "Major",
                            random.nextInt(4) + 1
                    );
                })
                .toList();
    }

    static List<Teacher> getTestTeachers() {
        logger.info("Generating test teachers data");
        return java.util.stream.IntStream.range(0, 10)
                .mapToObj(i -> {
                    String fullName = firstNames[random.nextInt(20)] + " " + lastNames[random.nextInt(20)];
                    return new Teacher(
                            null,
                            fullName,
                            generateAlias(fullName),
                            generateEmail(fullName),
                            "Password" + i
                    );
                })
                .toList();
    }

    static List<Group> getTestGroups() {
        logger.trace("Generating test groups data");
        return groupNames.stream()
                .map(name -> new Group(null, name)).toList();
    }

    static List<Course> getTestCourses() {
        logger.trace("Generating test courses data");
        return courseNames.stream()
                .map(name -> new Course(null, name, "Description for " + name)).toList();
    }


    static String generateAlias(String name) {
        return name.toLowerCase().replaceAll("[^a-z]", "_");
    }

    static String generateEmail(String name) {
        return name + "@example.com".toLowerCase().replaceAll("[^a-z]", "_");
    }


}
