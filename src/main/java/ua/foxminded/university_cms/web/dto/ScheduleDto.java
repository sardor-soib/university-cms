package ua.foxminded.university_cms.web.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import ua.foxminded.university_cms.repository.entity.TimeSlot;

import java.util.List;

public record ScheduleDto(
        Long id,
        @NotNull Long ownerId,
        @NotNull @Min(1) @Max(31) Integer dayOfMonth,
        @NotNull List<TimeSlotDto> timeSlots)
{

    public ScheduleDto() {
        this(null, null, null, null);
    }

    public static ScheduleDto.Builder builder() {
        return new ScheduleDto.Builder();
    }

    public static class Builder {
        private Long id;
        private Long ownerId;
        private Integer dayfMonth;
        private List<TimeSlotDto> timeSlots;


        public ScheduleDto.Builder id(Long id) {
            this.id = id;
            return this;
        }

        public ScheduleDto.Builder ownerId(Long ownerId) {
            this.ownerId = ownerId;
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
            return new ScheduleDto(id, ownerId, dayfMonth, timeSlots);
        }
    }
}
