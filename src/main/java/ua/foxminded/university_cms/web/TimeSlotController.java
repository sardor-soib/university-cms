package ua.foxminded.university_cms.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ua.foxminded.university_cms.service.ScheduleManager;
import ua.foxminded.university_cms.service.TimeSlotManager;
import ua.foxminded.university_cms.web.dto.TimeSlotDto;

@Controller
@RequestMapping
public class TimeSlotController extends BaseController {

    private static final String ENTITY_NAME = "timeslot";
    private static final String SCHEDULE_TIMESLOTS_PATH = "/schedules/%d/timeslots";
    private static final String SCHEDULE_ID = "scheduleId";

    private final TimeSlotManager timeSlotService;
    private final ScheduleManager scheduleService;

    @Autowired
    public TimeSlotController(TimeSlotManager timeSlotService, ScheduleManager scheduleService) {
        this.timeSlotService = timeSlotService;
        this.scheduleService = scheduleService;
    }

    @GetMapping("/timeslots")
    public String listAll(Model model) {
        model.addAttribute(ENTITY_NAME, timeSlotService.findAll());
        return listView(ENTITY_NAME);
    }

    @GetMapping("/schedules/{scheduleId}/timeslots")
    public String findByScheduleId(@PathVariable Long scheduleId, Model model) {
        model.addAttribute("timeslots", timeSlotService.findByScheduleId(scheduleId));
        model.addAttribute(SCHEDULE_ID, scheduleId);
        model.addAttribute("schedule", scheduleService.findById(scheduleId));
        return listView(ENTITY_NAME);
    }

    @GetMapping("/schedules/{scheduleId}/timeslots/new")
    public String showCreateForm(@PathVariable Long scheduleId, Model model) {
        model.addAttribute(ENTITY_NAME, TimeSlotDto.builder().build());
        model.addAttribute(SCHEDULE_ID, scheduleId);
        return formView(ENTITY_NAME);
    }

    @PostMapping("/schedules/{scheduleId}/timeslots")
    public String create(@PathVariable Long scheduleId, @ModelAttribute TimeSlotDto timeSlotDto) {
        timeSlotService.create(timeSlotDto);
        return redirectTo(SCHEDULE_TIMESLOTS_PATH.formatted(scheduleId));
    }

    @GetMapping("/schedules/{scheduleId}/timeslots/{id}/edit")
    public String showEditForm(@PathVariable Long scheduleId, @PathVariable Long id, Model model) {
        model.addAttribute(ENTITY_NAME, timeSlotService.findById(id));
        model.addAttribute(SCHEDULE_ID, scheduleId);
        return formView(ENTITY_NAME);
    }

    @PostMapping("/schedules/{scheduleId}/timeslots/{id}")
    public String update(@PathVariable Long scheduleId, @PathVariable Long id, @ModelAttribute TimeSlotDto timeSlotDto) {
        timeSlotService.update(id, timeSlotDto);
        return redirectTo(SCHEDULE_TIMESLOTS_PATH.formatted(scheduleId));
    }

    @PostMapping("/schedules/{scheduleId}/timeslots/{id}/delete")
    public String delete(@PathVariable Long scheduleId, @PathVariable Long id) {
        timeSlotService.remove(id);
        return redirectTo(SCHEDULE_TIMESLOTS_PATH.formatted(scheduleId));
    }
}