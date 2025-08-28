package ua.foxminded.university_cms.web;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ua.foxminded.university_cms.service.CourseManager;
import ua.foxminded.university_cms.service.GroupManager;
import ua.foxminded.university_cms.service.impl.UserService;
import ua.foxminded.university_cms.web.dto.UserDto;

import java.util.Collections;
import java.util.Set;

@Controller
@RequestMapping("/enrollments")
@PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
public class EnrollmentController {

    private final UserService userService;
    private final CourseManager courseManager;
    private final GroupManager groupManager;

    @Autowired
    public EnrollmentController(UserService userService, CourseManager courseManager, GroupManager groupManager) {
        this.userService = userService;
        this.courseManager = courseManager;
        this.groupManager = groupManager;
    }

    @GetMapping("/{userId}")
    public String showEnrollmentForm(@PathVariable Long userId, @RequestParam(name = "from", required = false, defaultValue = "users") String from, Model model) {
        UserDto user = userService.findById(userId);
        model.addAttribute("user", user);
        model.addAttribute("allCourses", courseManager.findAll());
        if ("STUDENT".equals(user.role())) {
            model.addAttribute("allGroups", groupManager.findAll());
        }
        model.addAttribute("from", from);
        return "user/enrollment";
    }

    @Transactional
    @PostMapping("/{userId}")
    public String processEnrollment(@PathVariable Long userId,
                                    @RequestParam(name = "groupId", required = false) Long groupId,
                                    @RequestParam(name = "courseIds", required = false) Set<Long> courseIds,
                                    @RequestParam(name = "from", required = false, defaultValue = "users") String from,
                                    RedirectAttributes redirectAttributes) {
        Set<Long> coursesToEnroll = (courseIds == null) ? Collections.emptySet() : courseIds;
        userService.updateEnrollments(userId, groupId, coursesToEnroll);
        redirectAttributes.addFlashAttribute("successMessage", "Enrollments updated successfully!");

        return "redirect:/" + from;
    }
}