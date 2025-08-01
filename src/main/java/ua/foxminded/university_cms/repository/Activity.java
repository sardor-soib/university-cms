package ua.foxminded.university_cms.repository;

public enum Activity {

    LECTURE("Lecture"),
    LABORATORY("Laboratory"),
    EXAM("Exam"),
    SEMINAR("Seminar"),
    FREE_TIME("Free Time");

    private final String activityName;

    Activity(String activityName) {
        this.activityName = activityName;
    }

    public String getName() {
        return activityName;
    }
}
