package ua.foxminded.university_cms.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ua.foxminded.university_cms.service.CourseManager;
import ua.foxminded.university_cms.util.SecurityUtils;
import ua.foxminded.university_cms.web.dto.CourseDto;

import java.util.List;
import java.util.Objects;

@Controller
@RequestMapping("/courses")
public class CourseController extends BaseController {

    private static final String ENTITY_PATH = "/courses";
    private static final String ENTITY_NAME = "course";
    private static final String COURSES = "courses";

    private final CourseManager courseService;

    @Autowired
    public CourseController(CourseManager courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public String listCourses(Authentication authentication, Model model) {
        List<CourseDto> courses;

        if (SecurityUtils.isAdminOrStaff(authentication)) {
            courses = courseService.findAll();
        } else {
            // For STUDENT and TEACHER
            Long userId = SecurityUtils.getCurrentUserId(authentication);
            courses = courseService.findByUser(userId);
        }

        model.addAttribute(COURSES, courses);
        return listView(ENTITY_NAME);
    }

    @GetMapping("/new")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public String showCreateForm(Model model) {
        model.addAttribute(ENTITY_NAME, CourseDto.builder().build());
        return formView(ENTITY_NAME);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public String addCourse(@ModelAttribute("course") CourseDto courseDto) {
        courseService.create(courseDto);
        return redirectTo(ENTITY_PATH);
    }

    @GetMapping("/{id}/edit")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute(ENTITY_NAME, courseService.findById(id));
        return formView(ENTITY_NAME);
    }

    @PostMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public String updateCourse(@PathVariable Long id, @ModelAttribute("course") CourseDto courseDto) {
        if (!Objects.equals(courseDto.id(), id)) {
            throw new IllegalArgumentException("Invalid ID provided");
        }
        courseService.update(id, courseDto);
        return redirectTo(ENTITY_PATH);
    }

    @PostMapping("/{id}/delete")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public String delete(@PathVariable Long id) {
        courseService.remove(id);
        return redirectTo(ENTITY_PATH);
    }

    @GetMapping("/search")
    public String searchCourses(@RequestParam(required = false) String query, Model model) {
        if (query == null || query.isBlank()) {
            model.addAttribute(COURSES, courseService.findAll());
        } else {
            model.addAttribute(COURSES, courseService.findByName(query));
        }
        return listView(ENTITY_NAME);
    }
}
