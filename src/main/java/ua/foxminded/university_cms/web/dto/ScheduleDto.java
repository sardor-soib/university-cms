package ua.foxminded.university_cms.web.dto;

import jakarta.validation.constraints.NotNull;

import java.util.List;

public record ScheduleDto(
        Long id,
        @NotNull Long ownerId,
        @NotNull Integer month,
        @NotNull Integer dayOfMonth,
        @NotNull String dayOfWeek,
        @NotNull List<TimeSlotDto> timeSlots) {

    public static ScheduleDto.Builder builder() {
        return new ScheduleDto.Builder();
    }

    public static class Builder {
        private Long id;
        private Long ownerId;
        private Integer month;
        private Integer dayOfMonth;
        private String dayOfWeek;
        private List<TimeSlotDto> timeSlots;


        public ScheduleDto.Builder id(Long id) {
            this.id = id;
            return this;
        }

        public ScheduleDto.Builder ownerId(Long ownerId) {
            this.ownerId = ownerId;
            return this;
        }

        public ScheduleDto.Builder month(Integer month) {
            this.month = month;
            return this;
        }

        public ScheduleDto.Builder dayOfMonth(Integer dayOfMonth) {
            this.dayOfMonth = dayOfMonth;
            return this;
        }

        public ScheduleDto.Builder dayOfWeek(String dayOfWeek) {
            this.dayOfWeek = dayOfWeek;
            return this;
        }


        public ScheduleDto.Builder timeSlots(List<TimeSlotDto> timeSlots) {
            this.timeSlots = timeSlots;
            return this;
        }

        public ScheduleDto build() {
            return new ScheduleDto(id, ownerId, month, dayOfMonth, dayOfWeek, timeSlots);
        }
    }
}
