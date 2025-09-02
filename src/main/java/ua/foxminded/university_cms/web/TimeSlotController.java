package ua.foxminded.university_cms.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ua.foxminded.university_cms.service.TimeSlotManager;
import ua.foxminded.university_cms.web.dto.TimeSlotDto;

import java.util.List;

@Controller
public class TimeSlotController {

    private final TimeSlotManager timeSlotService;

    @Autowired
    public TimeSlotController(TimeSlotManager timeSlotService) {
        this.timeSlotService = timeSlotService;
    }

    @GetMapping("/timeslots")
    public String findAll(Model model) {
        model.addAttribute("timeslots", timeSlotService.findAll());
        return "timeslot/list";
    }

    @GetMapping("/schedules/{scheduleId}/timeslots")
    public String findTimeSlotsByScheduleId(@PathVariable Long scheduleId, Model model){
        model.addAttribute("timeslots", timeSlotService.findByScheduleId(scheduleId));
        return "timeslot/list";
    }

    @PostMapping("/schedules/{scheduleId}/timeslots/new")
    public String addTimeslot(@PathVariable Long scheduleId, @ModelAttribute TimeSlotDto timeSlotDto) {
        // Create new TimeSlotDto with scheduleId
        TimeSlotDto timeSlotWithSchedule = TimeSlotDto.builder()
                .id(timeSlotDto.id())
                .startTime(timeSlotDto.startTime())
                .endTime(timeSlotDto.endTime())
                .room(timeSlotDto.room())
                .activity(timeSlotDto.activity())
                .scheduleIds(List.of(scheduleId))
                .build();

        timeSlotService.create(timeSlotWithSchedule);
        return "redirect:/schedules/" + scheduleId + "/edit";
    }

    @PostMapping("/schedules/{scheduleId}/timeslots/{timeslotId}/delete")
    public String deleteTimeslot(@PathVariable Long scheduleId, @PathVariable Long timeslotId) {
        timeSlotService.remove(timeslotId);
        return "redirect:/schedules/" + scheduleId + "/edit";
    }
}