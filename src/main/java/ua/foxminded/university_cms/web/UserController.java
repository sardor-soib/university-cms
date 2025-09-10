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
public class UserController extends BaseController {

    private static final String ENTITY_NAME = "user";
    private static final String USERS = "users";
    private static final String USERS_PATH = "/users"; //redirect to /users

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

        model.addAttribute(USERS, users);
        model.addAttribute("availableRoles", Role.values());

        return listView(ENTITY_NAME);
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
        model.addAttribute(USERS, users);
        model.addAttribute("allGroups", groupService.findAll());
        model.addAttribute("selectedGroupId", groupId);
        return "user/students";
    }

    @GetMapping("/teachers")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public String listAllTeachers(Model model) {
        List<UserDto> users = userService.findAllByRole("TEACHER");
        model.addAttribute(USERS, users);
        return "user/teachers";
    }

    @GetMapping("/new")
    @PreAuthorize("hasRole('ADMIN')")
    public String showCreateForm(Model model) {
        model.addAttribute(ENTITY_NAME, UserDto.builder().build());
        return formView(ENTITY_NAME);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public String addUser(@ModelAttribute(ENTITY_NAME) UserDto userDto) {
        userService.create(userDto);
        return redirectTo(USERS_PATH);
    }

    @GetMapping("/{id}/edit")
    @PreAuthorize("hasRole('ADMIN')")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute(ENTITY_NAME, userService.findById(id));
        return formView(ENTITY_NAME);
    }

    @PostMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String updateUser(@PathVariable Long id, @ModelAttribute(ENTITY_NAME) UserDto userDto) {
        if (!Objects.equals(userDto.id(), id)) {
            throw new IllegalArgumentException("Invalid ID provided");
        }
        userService.update(id, userDto);
        return redirectTo(USERS_PATH);
    }

    @PostMapping("/{id}/delete")
    @PreAuthorize("hasRole('ADMIN')")
    public String delete(@PathVariable Long id) {
        userService.remove(id);
        return redirectTo(USERS_PATH);
    }

    @GetMapping("/search")
    public String searchUsers(@RequestParam(required = false) String query, Model model) {
        if (query == null || query.isBlank()) {
            model.addAttribute(USERS, userService.findAll());
        } else {
            model.addAttribute(USERS, userService.findByKeyFieldsContaining(query));
        }
        return listView(ENTITY_NAME);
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
        return redirectTo(USERS);
    }

    @GetMapping("/{id}/courses")
    @PreAuthorize("#id == principal.id")
    public String showUserCourses(@PathVariable Long id, Model model) {
        model.addAttribute("courses", courseService.findByUser(id));
        model.addAttribute(ENTITY_NAME, userService.findById(id));
        return listView(ENTITY_NAME);
    }
}