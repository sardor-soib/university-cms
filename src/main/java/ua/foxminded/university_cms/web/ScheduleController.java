package ua.foxminded.university_cms.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ua.foxminded.university_cms.service.ScheduleManager;
import ua.foxminded.university_cms.web.dto.ScheduleDto;

import java.util.List;

@Controller
public class ScheduleController {

    private final ScheduleManager scheduleService;

    @Autowired
    public ScheduleController(ScheduleManager scheduleService) {
        this.scheduleService = scheduleService;
    }

    @PostMapping("/api/schedules")
    @ResponseBody
    public ScheduleDto create(@RequestBody ScheduleDto scheduleDto) {
        return scheduleService.create(scheduleDto);
    }

    @GetMapping("/api/schedules")
    @ResponseBody
    public Iterable<ScheduleDto> findAllApi() {
        return scheduleService.findAll();
    }

    @GetMapping("/schedules")
    public String findAllWeb(Model model) {
        model.addAttribute("schedules", scheduleService.findAll());
        return "schedule/Schedules";
    }

    @GetMapping("/api/schedules/{ownerId}/{dayOfMonth}")
    @ResponseBody
    public ScheduleDto findDailySchedule(@PathVariable Long ownerId, @PathVariable Integer dayOfMonth) {
        return scheduleService.findDailySchedule(ownerId, dayOfMonth);
    }

    @GetMapping("/api/schedules/{ownerId}/{month}")
    @ResponseBody
    public List<ScheduleDto> findMonthlySchedule(@PathVariable Long ownerId, @PathVariable Integer month) {
        return scheduleService.findMonthlySchedule(ownerId, month);
    }

    @DeleteMapping("/api/schedules/{id}")
    @ResponseBody
    public void delete(@PathVariable Long id) {
        scheduleService.remove(id);
    }
}
