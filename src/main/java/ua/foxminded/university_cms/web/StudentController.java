package ua.foxminded.university_cms.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ua.foxminded.university_cms.service.UserManager;
import ua.foxminded.university_cms.web.dto.StudentDto;

@Controller
public class StudentController {

    private final UserManager<StudentDto> studentService;

    @Autowired
    public StudentController(UserManager<StudentDto> studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/api/students")
    @ResponseBody
    public StudentDto create(@RequestBody StudentDto studentDto) {
        return studentService.create(studentDto);
    }

    @GetMapping("/api/students")
    @ResponseBody
    public Iterable<StudentDto> findAllApi() {
        return studentService.findAll();
    }

    @GetMapping("/students")
    public String findAllWeb(Model model) {
        model.addAttribute("students", studentService.findAll());
        return "student/Students";
    }

    @GetMapping("/api/students/{id}")
    @ResponseBody
    public StudentDto findById(@PathVariable Long id) {
        return studentService.findById(id);
    }

    @PutMapping("/api/students/{id}")
    @ResponseBody
    public StudentDto update(@PathVariable Long id, @RequestBody StudentDto studentDto) {
        return studentService.update(id, studentDto);
    }

    @DeleteMapping("/api/students/{id}")
    @ResponseBody
    public void remove(@PathVariable Long id) {
        studentService.remove(id);
    }
}