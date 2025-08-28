package ua.foxminded.university_cms.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ua.foxminded.university_cms.service.TimeSlotManager;

@Controller
@RequestMapping("/timeslots")
public class TimeSlotController {

    private final TimeSlotManager timeSlotService;

    @Autowired
    public TimeSlotController(TimeSlotManager timeSlotService) {
        this.timeSlotService = timeSlotService;
    }

    @GetMapping
    public String findAll(Model model) {
        model.addAttribute("timeslots", timeSlotService.findAll());
        return "timeslot/TimeSlots";
    }
}