package ua.foxminded.university_cms.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ua.foxminded.university_cms.service.CourseManager;
import ua.foxminded.university_cms.service.impl.CourseService;
import ua.foxminded.university_cms.web.dto.CourseDto;

import java.util.Objects;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseManager courseService;

    @Autowired
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping
    public CourseDto create(@RequestBody CourseDto courseDto) {
        return courseService.create(courseDto);
    }

    @GetMapping
    public Iterable<CourseDto> findAll() {
        return courseService.findAll();
    }

    @GetMapping("/{id}")
    public CourseDto findById(@PathVariable Long id) {
        return courseService.findById(id);
    }

    @GetMapping("/name/{name}")
    public Iterable<CourseDto> findByName(@PathVariable String name) {
        return courseService.findByName(name);
    }

    @PutMapping("/{id}")
    public CourseDto update(@PathVariable Long id, @RequestBody CourseDto courseDto) {
        if (!Objects.equals(courseDto.id(), id)) {
            throw new IllegalArgumentException("Invalid ID provided");
        }
        return courseService.update(id, courseDto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        courseService.remove(id);
    }
}
