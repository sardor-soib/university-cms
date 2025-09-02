package ua.foxminded.university_cms.repository.entity;

import jakarta.persistence.*;
import ua.foxminded.university_cms.repository.Activity;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "timeslots", schema = "university_cms")
public class TimeSlot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "timeslot_id", nullable = false)
    private Long id;

    @Column(name = "start_time", nullable = false)
    private LocalTime startTime;

    @Column(name = "end_time", nullable = false)
    private LocalTime endTime;

    @Column(name = "activity", nullable = false)
    private Activity activity;

    @Column(name = "room", nullable = false)
    private String room;

    @ManyToMany(mappedBy = "timeSlots")
    private List<Schedule> schedules;

    public TimeSlot() {
    }

    public TimeSlot(Long id, LocalTime startTime, LocalTime endTime,
                    Activity activity, String room, List<Schedule> schedules) {
        this.id = id;
        this.startTime = startTime;
        this.endTime = endTime;
        this.activity = activity;
        this.room = room;
        this.schedules = schedules;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    public String getActivity() {
        return activity.toString();
    }

    public void setActivity(Activity activity) {
        this.activity = activity;
    }

    public String getRoom() {
        return room;
    }

    public void setRoom(String room) {
        this.room = room;
    }

    public List<Schedule> getSchedules() {
        return schedules;
    }

    public void setSchedules(List<Schedule> schedules) {
        this.schedules = schedules;
    }

    public void addSchedule(Schedule schedule) {
        this.schedules.add(schedule);
    }
}
