package ua.foxminded.university_cms.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ua.foxminded.university_cms.service.ScheduleManager;
import ua.foxminded.university_cms.service.TimeSlotManager;
import ua.foxminded.university_cms.web.dto.ScheduleDto;
import ua.foxminded.university_cms.web.dto.TimeSlotDto;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/schedules")
public class ScheduleController {

    private final ScheduleManager scheduleService;
    private final TimeSlotManager timeSlotService;
    private static final String REDIRECT = "redirect:/schedules";
    private static final String FORM = "schedule/form.html";
    private static final String LIST = "schedule/list";

    @Autowired
    public ScheduleController(ScheduleManager scheduleService, TimeSlotManager timeSlotService) {
        this.scheduleService = scheduleService;
        this.timeSlotService = timeSlotService;
    }

    @GetMapping
    public String listSchedules(Model model) {
        List<ScheduleDto> schedules = scheduleService.findAll();
        model.addAttribute("schedules", schedules);
        return LIST;
    }

    @GetMapping("/new")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public String showCreateForm(Model model) {
        model.addAttribute("schedule", ScheduleDto.builder().build());
        return FORM;
    }

    @PostMapping
    public String create(@ModelAttribute ScheduleDto scheduleDto) {
        ScheduleDto saved = scheduleService.create(scheduleDto, List.of());
        return REDIRECT + "/" + saved.id() + "/timeslots";
    }

    @GetMapping("/schedules/day")
    public String findScheduleForDay(
            @RequestParam("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @RequestParam(value = "userId", required = false) Long userId) {
        return "redirect:/schedule/timeslots";
    }

    @GetMapping("/schedules/month")
    public String findScheduleForMonth(
            @RequestParam("year") Integer year,
            @RequestParam("month") Integer month,
            @RequestParam(value = "userId", required = false) Long userId) {
        return LIST;
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        ScheduleDto schedule = scheduleService.findById(id);
        List<TimeSlotDto> timeslots = timeSlotService.findByScheduleId(id);

        model.addAttribute("schedule", schedule);
        model.addAttribute("timeslots", timeslots);
        return FORM;
    }

    @PostMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public String update(@PathVariable Long id, @ModelAttribute ScheduleDto scheduleDto, @ModelAttribute List<TimeSlotDto> timeSlots) {
        scheduleService.update(id, scheduleDto);
        return REDIRECT;
    }

    @GetMapping("/{id}/delete")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public String deleteGet(@PathVariable Long id) {
        return REDIRECT;
    }

    @PostMapping("/{id}/delete")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public String delete(@PathVariable Long id) {
        scheduleService.remove(id);
        return REDIRECT;
    }

    // ADD existing timeslot to schedule
    @GetMapping("/{scheduleId}/timeslots/{timeslotId}/add")
    public String addTimeslot(@PathVariable Long scheduleId, @PathVariable Long timeslotId) {
        scheduleService.addTimeslotToSchedule(timeslotId, scheduleId);
        return "redirect:/schedules/" + scheduleId + "/timeslots";
    }
}
