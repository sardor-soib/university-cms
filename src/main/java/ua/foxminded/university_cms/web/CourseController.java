package ua.foxminded.university_cms.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ua.foxminded.university_cms.service.CourseManager;
import ua.foxminded.university_cms.web.dto.CourseDto;

import java.util.Objects;

@Controller
public class CourseController {

    private final CourseManager courseService;

    @Autowired
    public CourseController(CourseManager courseService) {
        this.courseService = courseService;
    }

    @PostMapping("/api/courses")
    @ResponseBody
    public CourseDto create(@RequestBody CourseDto courseDto) {
        return courseService.create(courseDto);
    }

    @GetMapping("/api/courses")
    @ResponseBody
    public Iterable<CourseDto> findAllApi() {
        return courseService.findAll();
    }

    @GetMapping("/courses")
    public String findAllWeb(Model model) {
        model.addAttribute("courses", courseService.findAll());
        return "course/Courses";
    }

    @GetMapping("/api/courses/{id}")
    @ResponseBody
    public CourseDto findById(@PathVariable Long id) {
        return courseService.findById(id);
    }

    @GetMapping("/api/courses/name/{name}")
    @ResponseBody
    public Iterable<CourseDto> findByName(@PathVariable String name) {
        return courseService.findByName(name);
    }

    @PutMapping("/api/courses/{id}")
    @ResponseBody
    public CourseDto update(@PathVariable Long id, @RequestBody CourseDto courseDto) {
        if (!Objects.equals(courseDto.id(), id)) {
            throw new IllegalArgumentException("Invalid ID provided");
        }
        return courseService.update(id, courseDto);
    }

    @DeleteMapping("/api/courses/{id}")
    @ResponseBody
    public void delete(@PathVariable Long id) {
        courseService.remove(id);
    }
}
