package ua.foxminded.university_cms.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ua.foxminded.university_cms.service.UserManager;
import ua.foxminded.university_cms.web.dto.TeacherDto;

@Controller
public class TeacherController {

    private final UserManager<TeacherDto> teacherService;

    @Autowired
    public TeacherController(UserManager<TeacherDto> teacherService) {
        this.teacherService = teacherService;
    }

    @PostMapping("/api/teachers")
    @ResponseBody
    public TeacherDto create(@RequestBody TeacherDto teacherDto) {
        return teacherService.create(teacherDto);
    }

    @GetMapping("/api/teachers")
    @ResponseBody
    public Iterable<TeacherDto> findAllApi() {
        return teacherService.findAll();
    }

    @GetMapping("/teachers")
    public String findAllWeb(Model model) {
        model.addAttribute("teachers", teacherService.findAll());
        return "teacher/Teachers";
    }

    @GetMapping("/api/teachers/{id}")
    @ResponseBody
    public TeacherDto findById(@PathVariable Long id) {
        return teacherService.findById(id);
    }

    @PutMapping("/api/teachers/{id}")
    @ResponseBody
    public TeacherDto update(@PathVariable Long id, @RequestBody TeacherDto teacherDto) {
        return teacherService.update(id, teacherDto);
    }

    @DeleteMapping("/api/teachers/{id}")
    @ResponseBody
    public void remove(@PathVariable Long id) {
        teacherService.remove(id);
    }
}