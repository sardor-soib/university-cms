package ua.foxminded.university_cms.web.dto;


import java.util.List;

public record TimeSlotDto(
        Long id,
        String startTime,
        String endTime,
        String activity,
        String room,
        List<Long>scheduleIds
) {

    public static TimeSlotDto.Builder builder() {
        return new TimeSlotDto.Builder();
    }

    public static class Builder {
        private Long id;
        private String startTime;
        private String endTime;
        private String activity;
        private String room;
        List<Long>scheduleIds;


        public TimeSlotDto.Builder id(Long id) {
            this.id = id;
            return this;
        }

        public TimeSlotDto.Builder startTime(String startTime) {
            this.startTime = startTime;
            return this;
        }

        public TimeSlotDto.Builder endTime(String endTime) {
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

        public TimeSlotDto.Builder scheduleIds(List<Long> scheduleIds) {
            this.scheduleIds = scheduleIds;
            return this;
        }

        public TimeSlotDto build() {
            return new TimeSlotDto(id, startTime, endTime, activity, room, scheduleIds);
        }
    }
}
