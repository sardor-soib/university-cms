package ua.foxminded.university_cms.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ua.foxminded.university_cms.repository.Role;
import ua.foxminded.university_cms.service.impl.CourseService;
import ua.foxminded.university_cms.service.impl.GroupService;
import ua.foxminded.university_cms.service.impl.UserService;
import ua.foxminded.university_cms.web.dto.UserDto;

import java.util.List;
import java.util.Objects;

@Controller
@RequestMapping("/users")
@PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
public class UserController {

    private static final String REDIRECT = "redirect:/users";
    private final UserService userService;
    private final CourseService courseService;
    private final GroupService groupService;


    @Autowired
    public UserController(UserService userService, CourseService courseService, GroupService groupService) {
        this.userService = userService;
        this.courseService = courseService;
        this.groupService = groupService;
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public String listAllUsers(Model model) {

        List<UserDto> users = userService.findAll();

        model.addAttribute("users", users);
        model.addAttribute("availableRoles", Role.values());

        return "user/users";
    }

    @GetMapping("/students")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public String listAllStudents(@RequestParam(name = "groupId", required = false) Long groupId, Model model) {
        List<UserDto> users;
        if (groupId != null) {
            users = userService.findByGroup(groupId);
        } else {
            users = userService.findAllByRole("STUDENT");
        }
        model.addAttribute("users", users);
        model.addAttribute("allGroups", groupService.findAll());
        model.addAttribute("selectedGroupId", groupId);
        return "user/students";
    }

    @GetMapping("/teachers")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public String listAllTeachers(Model model) {
        List<UserDto> users = userService.findAllByRole("TEACHER");
        model.addAttribute("users", users);
        return "user/teachers";
    }

    @GetMapping("/new")
    @PreAuthorize("hasRole('ADMIN')")
    public String showCreateForm(Model model) {
        model.addAttribute("user", UserDto.builder().build());
        return "user/form.html";
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public String addUser(@ModelAttribute("user") UserDto userDto) {
        userService.create(userDto);
        return REDIRECT;
    }

    @GetMapping("/{id}/edit")
    @PreAuthorize("hasRole('ADMIN')")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("user", userService.findById(id));
        return "user/form.html";
    }

    @PostMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String updateUser(@PathVariable Long id, @ModelAttribute("user") UserDto userDto) {
        if (!Objects.equals(userDto.id(), id)) {
            throw new IllegalArgumentException("Invalid ID provided");
        }
        userService.update(id, userDto);
        return REDIRECT;
    }

    @PostMapping("/{id}/delete")
    @PreAuthorize("hasRole('ADMIN')")
    public String delete(@PathVariable Long id) {
        userService.remove(id);
        return REDIRECT;
    }

    @GetMapping("/search")
    public String searchUsers(@RequestParam(required = false) String query, Model model) {
        if (query == null || query.isBlank()) {
            model.addAttribute("users", userService.findAll());
        } else {
            model.addAttribute("users", userService.findByKeyFieldsContaining(query));
        }
        return "user/users";
    }

    @PostMapping("/changeRole")
    @PreAuthorize("hasRole('ADMIN')")
    public String changeUserRole(@RequestParam("userId") Long id,
                                 @RequestParam String newRole,
                                 RedirectAttributes redirectAttributes) {
        try {
            userService.changeRole(id, newRole);
            redirectAttributes.addFlashAttribute("successMessage",
                    "User role changed successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Failed to change user role: " + e.getMessage());
        }
        return REDIRECT;
    }

    @GetMapping("/{id}/courses")
    @PreAuthorize("#id == principal.id")
    public String showUserCourses(@PathVariable Long id, Model model) {
        model.addAttribute("courses", courseService.getCoursesByUser(id));
        model.addAttribute("user", userService.findById(id));
        return "course/list";
    }
}