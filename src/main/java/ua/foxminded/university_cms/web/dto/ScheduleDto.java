package ua.foxminded.university_cms.web.dto;

import ua.foxminded.university_cms.repository.entity.User;

import java.util.List;

public record ScheduleDto(
        Long id,
        User owner,
        Integer dayfMonth,
        List<TimeSlotDto> timeSlots
) {

    public ScheduleDto() {
        this(null, null, null, null);
    }

    public static ScheduleDto.Builder builder() {
        return new ScheduleDto.Builder();
    }

    public static class Builder {
        private Long id;
        private User owner;
        private Integer dayfMonth;
        private List<TimeSlotDto> timeSlots;


        public ScheduleDto.Builder id(Long id) {
            this.id = id;
            return this;
        }

        public ScheduleDto.Builder owner(User owner) {
            this.owner = owner;
            return this;
        }

        public ScheduleDto.Builder timeSlots(List<TimeSlotDto> timeSlots) {
            this.timeSlots = timeSlots;
            return this;
        }

        public ScheduleDto.Builder dayfMonth(int dayfMonth) {
            this.dayfMonth = dayfMonth;
            return this;
        }

        public ScheduleDto build() {
            return new ScheduleDto(id, owner, dayfMonth, timeSlots);
        }
    }
}
