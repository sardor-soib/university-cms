package ua.foxminded.university_cms.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ua.foxminded.university_cms.service.ScheduleManager;
import ua.foxminded.university_cms.web.dto.ScheduleDto;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/schedules")
public class ScheduleController {

    private final ScheduleManager scheduleService;

    @Autowired
    public ScheduleController(ScheduleManager scheduleService) {
        this.scheduleService = scheduleService;
    }

    @GetMapping
    public String listSchedules(Model model) {

        List<ScheduleDto> schedules = scheduleService.findAll();

        model.addAttribute("schedules", schedules);

        return "schedule/list";
    }

    @PostMapping("new")
    public ScheduleDto create(@RequestBody ScheduleDto scheduleDto) {
        return scheduleService.create(scheduleDto);
    }

    @GetMapping("/schedules/day")
    public String findScheduleForDay(
            @RequestParam("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @RequestParam(value = "userId", required = false) Long userId) {


        return "redirect:/schedule/schedule";
    }

    @GetMapping("/schedules/month")
    public String findScheduleForMonth(
            @RequestParam("year") Integer year,
            @RequestParam("month") Integer month,
            @RequestParam(value = "userId", required = false) Long userId) {


        return "redirect:/schedule/list";
    }

    @PostMapping("/{id}/edit")
    public ScheduleDto update(@PathVariable Long id, @RequestBody ScheduleDto scheduleDto) {
        return scheduleService.update(id, scheduleDto);
    }

    @DeleteMapping("/schedules/{id}")
    public void delete(@PathVariable Long id) {
        scheduleService.remove(id);
    }
}
