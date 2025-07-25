package ua.foxminded.university_cms.repository;

public enum Activity {

    LECTURE("Lecture"),
    LABORATORY("Laboratory"),
    EXAM("Exam"),
    SEMINAR("Seminar"),
    FREE_TIME("Free Time");

    private final String activity;

    Activity(String activity) {
        this.activity = activity;
    }

    public String getActivity() {
        return activity;
    }
}
