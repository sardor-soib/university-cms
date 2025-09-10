package ua.foxminded.university_cms.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ua.foxminded.university_cms.service.ScheduleManager;
import ua.foxminded.university_cms.service.TimeSlotManager;
import ua.foxminded.university_cms.util.SecurityUtils;
import ua.foxminded.university_cms.web.dto.ScheduleDto;
import ua.foxminded.university_cms.web.dto.TimeSlotDto;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping({"/schedules", "/users/{userId}/schedules"})
public class ScheduleController extends BaseController {

    private static final String ENTITY_PATH = "/schedules";
    private static final String ENTITY_NAME = "schedule";
    private final ScheduleManager scheduleService;
    private final TimeSlotManager timeSlotService;

    @Autowired
    public ScheduleController(ScheduleManager scheduleService, TimeSlotManager timeSlotService) {
        this.scheduleService = scheduleService;
        this.timeSlotService = timeSlotService;
    }

    @GetMapping
    public String listSchedules(
            @RequestParam(value = "date", required = false) LocalDate date,
            @RequestParam(value = "viewType", defaultValue = "day") String viewType,
            @RequestParam(value = "userId", required = false) Long userId,
            Authentication authentication,
            Model model) {

        // Students and teachers see only their own schedules
        if (SecurityUtils.isStudentOrTeacher(authentication)) {
            userId = SecurityUtils.getCurrentUserId(authentication);
        }

        if (date == null) {
            date = LocalDate.now();
        }

        List<ScheduleDto> schedules = scheduleService.findByFilter(userId, viewType, date.toString());
        model.addAttribute("selectedDate", date);

        model.addAttribute("schedules", schedules);
        model.addAttribute("viewType", viewType);

        return listView(ENTITY_NAME);
    }

    @GetMapping("/new")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public String showCreateForm(Model model) {
        model.addAttribute(ENTITY_NAME, ScheduleDto.builder().build());
        return formView(ENTITY_NAME);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public String create(@ModelAttribute ScheduleDto scheduleDto) {
        ScheduleDto saved = scheduleService.create(scheduleDto, List.of());
        return redirectTo(ENTITY_PATH + "/" + saved.id() + "/timeslots");
    }

    @GetMapping("/{id}/edit")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")

    public String showEditForm(@PathVariable Long id, Model model) {
        ScheduleDto schedule = scheduleService.findById(id);
        List<TimeSlotDto> timeslots = timeSlotService.findByScheduleId(id);

        model.addAttribute(ENTITY_NAME, schedule);
        model.addAttribute("timeslots", timeslots);
        return formView(ENTITY_NAME);
    }

    @PostMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public String update(@PathVariable Long id, @ModelAttribute ScheduleDto scheduleDto) {
        scheduleService.update(id, scheduleDto);
        return redirectTo(ENTITY_PATH);
    }

    @PostMapping("/{id}/delete")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public String delete(@PathVariable Long id) {
        scheduleService.remove(id);
        return redirectTo(ENTITY_PATH);
    }
}
