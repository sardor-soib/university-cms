package ua.foxminded.university_cms.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ua.foxminded.university_cms.service.CourseManager;
import ua.foxminded.university_cms.web.dto.CourseDto;

import java.util.Objects;

@Controller
@RequestMapping("/courses")
public class CourseController {

    private static final String REDIRECT = "redirect:/courses";
    private final CourseManager courseService;

    @Autowired
    public CourseController(CourseManager courseService) {
        this.courseService = courseService;
    }

    // List all
    @GetMapping
    public String listAllCourses(Model model) {
        model.addAttribute("courses", courseService.findAll());
        return "course/list";
    }

    // Show create form
    @GetMapping("/new")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public String showCreateForm(Model model) {
        model.addAttribute("course", CourseDto.builder().build());
        return "course/form";
    }

    // Handle create
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public String addCourse(@ModelAttribute("course") CourseDto courseDto) {
        courseService.create(courseDto);
        return REDIRECT;
    }

    // Show edit form
    @GetMapping("/{id}/edit")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("course", courseService.findById(id));
        return "course/form";
    }

    // Handle update
    @PostMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public String updateCourse(@PathVariable Long id, @ModelAttribute("course") CourseDto courseDto) {
        if (!Objects.equals(courseDto.id(), id)) {
            throw new IllegalArgumentException("Invalid ID provided");
        }
        courseService.update(id, courseDto);
        return REDIRECT;
    }

    // Handle delete (still POST for browser compatibility)
    @PostMapping("/{id}/delete")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public String delete(@PathVariable Long id) {
        courseService.remove(id);
        return REDIRECT;
    }

    // Search
    @GetMapping("/search")
    public String searchCourses(@RequestParam(required = false) String query, Model model) {
        if (query != null && !query.isBlank()) {
            model.addAttribute("courses", courseService.findByName(query));
        } else {
            model.addAttribute("courses", courseService.findAll());
        }
        return "course/list";
    }
}
