package ua.foxminded.university_cms.web.dto;

import java.time.LocalTime;

public record TimeSlotDto(
        Long id,
        String dayOfWeek,
        LocalTime startTime,
        LocalTime endTime,
        String activity,
        String room,
        Long scheduleId

) {

    TimeSlotDto() {
        this(null, null, null, null, null, null, null);
    }

    public static TimeSlotDto.Builder builder() {
        return new TimeSlotDto.Builder();
    }

    public static class Builder {
        private Long id;
        private String dayOfWeek;
        private LocalTime startTime;
        private LocalTime endTime;
        private String activity;
        private String room;
        private Long scheduleId;

        public TimeSlotDto.Builder id(Long id) {
            this.id = id;
            return this;
        }

        public TimeSlotDto.Builder dayOfWeek(String dayOfWeek) {
            this.dayOfWeek = dayOfWeek;
            return this;
        }

        public TimeSlotDto.Builder startTime(LocalTime startTime) {
            this.startTime = startTime;
            return this;
        }

        public TimeSlotDto.Builder endTime(LocalTime endTime) {
            this.endTime = endTime;
            return this;
        }

        public TimeSlotDto.Builder activity(String activity) {
            this.activity = activity;
            return this;
        }

        public TimeSlotDto.Builder room(String room) {
            this.room = room;
            return this;
        }

        public TimeSlotDto.Builder scheduleId(Long scheduleId) {
            this.scheduleId = scheduleId;
            return this;
        }

        public TimeSlotDto build() {
            return new TimeSlotDto(id, dayOfWeek, startTime, endTime, activity, room, scheduleId);
        }
    }
}
