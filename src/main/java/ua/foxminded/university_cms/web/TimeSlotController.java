package ua.foxminded.university_cms.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import ua.foxminded.university_cms.service.TimeSlotManager;
import ua.foxminded.university_cms.web.dto.TimeSlotDto;

@Controller
public class TimeSlotController {

    private final TimeSlotManager timeSlotService;

    @Autowired
    public TimeSlotController(TimeSlotManager timeSlotService) {
        this.timeSlotService = timeSlotService;
    }

    @GetMapping("/api/timeslots")
    @ResponseBody
    public Iterable<TimeSlotDto> findAllApi() {
        return timeSlotService.findAll();
    }

    @GetMapping("/timeslots")
    public String findAllWeb(Model model) {
        model.addAttribute("timeslots", timeSlotService.findAll());
        return "timeslot/TimeSlots";
    }
}