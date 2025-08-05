package ua.foxminded.university_cms.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ua.foxminded.university_cms.service.ScheduleManager;
import ua.foxminded.university_cms.service.impl.ScheduleService;
import ua.foxminded.university_cms.web.dto.ScheduleDto;

import java.util.List;

@RestController
@RequestMapping("/api/schedules")
public class ScheduleController {

    private final ScheduleManager scheduleService;

    @Autowired
    public ScheduleController(ScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    @PostMapping
    public ScheduleDto create(@RequestBody ScheduleDto scheduleDto) {
        return scheduleService.create(scheduleDto);
    }

    @GetMapping("/{ownerId}/{dayOfMonth}")
    public ScheduleDto findDailySchedule(@PathVariable Long ownerId, @PathVariable Integer dayOfMonth) {
        return scheduleService.findDailySchedule(ownerId, dayOfMonth);
    }

    @GetMapping("/{ownerId}/{month}")
    public List<ScheduleDto> findMonthlySchedule(@PathVariable Long ownerId, @PathVariable Integer month) {
        return scheduleService.findMonthlySchedule(ownerId, month);
    }

    @GetMapping("/{id}")
    public void delete(@PathVariable Long id) {
        scheduleService.remove(id);
    }
}
