package ua.foxminded.university_cms.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ua.foxminded.university_cms.service.TimeSlotManager;
import ua.foxminded.university_cms.web.dto.TimeSlotDto;

@Controller
@RequestMapping
public class TimeSlotController {

    private final TimeSlotManager timeSlotService;

    @Autowired
    public TimeSlotController(TimeSlotManager timeSlotService) {
        this.timeSlotService = timeSlotService;
    }

    @GetMapping("/timeslots")
    public String listAll(Model model) {
        model.addAttribute("timeslots", timeSlotService.findAll());
        return "timeslot/list";
    }


    @GetMapping("/schedules/{scheduleId}/timeslots")
    public String findByScheduleId(@PathVariable Long scheduleId, Model model) {
        model.addAttribute("timeslots", timeSlotService.findByScheduleId(scheduleId));
        model.addAttribute("scheduleId", scheduleId);
        return "timeslot/list";
    }

    // READ - Show create form
    @GetMapping("/new")
    public String showCreateForm(@PathVariable Long scheduleId, Model model) {
        model.addAttribute("timeslot", TimeSlotDto.builder().build());
        model.addAttribute("scheduleId", scheduleId);
        return "timeslot/form";
    }

    // CREATE - Create timeslot and redirect to schedule controller
    @PostMapping
    public String create(@PathVariable Long scheduleId, @ModelAttribute TimeSlotDto timeSlotDto) {
        TimeSlotDto created = timeSlotService.create(timeSlotDto);
        return "redirect:/schedules/" + scheduleId + "/timeslots/" + created.id() + "/add";
    }

    // READ - Show edit form
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long scheduleId, @PathVariable Long id, Model model) {
        model.addAttribute("timeslot", timeSlotService.findById(id));
        model.addAttribute("scheduleId", scheduleId);
        return "timeslot/form";
    }

    // UPDATE - Update timeslot
    @PostMapping("/{id}")
    public String update(@PathVariable Long scheduleId, @PathVariable Long id, @ModelAttribute TimeSlotDto timeSlotDto) {
        timeSlotService.update(id, timeSlotDto);
        return "redirect:/schedules/" + scheduleId + "/timeslots";
    }

    // DELETE - Delete timeslot
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long scheduleId, @PathVariable Long id) {
        timeSlotService.remove(id);
        return "redirect:/schedules/" + scheduleId + "/timeslots";
    }
}