package ua.foxminded.university_cms.repository.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "schedules", schema = "university_cms")
public class Schedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "schedule_id", nullable = false)
    private Long id;

    @OneToOne
    @JoinColumn(name = "owner_id", nullable = true)
    private User owner;

    @Column(name = "local_date", nullable = false)
    private LocalDate localDate;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "schedules_timeslots",
            joinColumns = @JoinColumn(name = "schedule_id"),
            inverseJoinColumns = @JoinColumn(name = "timeslot_id")
    )
    private List<TimeSlot> timeSlots;

    public Schedule() {
    }

    public Schedule(Long id, User owner, LocalDate localDate, List<TimeSlot> timeSlots) {
        this.id = id;
        this.owner = owner;
        this.localDate = localDate;
        this.timeSlots = timeSlots;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getOwner() {
        return owner;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }

    public LocalDate getLocalDate() {
        return localDate;
    }

    public void setLocalDate(LocalDate localDate) {
        this.localDate = localDate;
    }

    public List<TimeSlot> getTimeSlots() {
        return timeSlots;
    }

    public void setTimeSlots(List<TimeSlot> timeSlots) {
        this.timeSlots = timeSlots;
    }
}
