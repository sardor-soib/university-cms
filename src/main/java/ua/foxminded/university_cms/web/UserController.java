package ua.foxminded.university_cms.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ua.foxminded.university_cms.repository.Role;
import ua.foxminded.university_cms.service.impl.UserService;
import ua.foxminded.university_cms.web.dto.UserDto;

import java.util.List;
import java.util.Objects;

@Controller
@RequestMapping("/users")
@PreAuthorize("hasRole('ADMIN')")
public class UserController {

    private static final String REDIRECT = "redirect:/users";
    private final UserService userService;


    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * Display all users from unified users table, split by role for existing template
     */
    @GetMapping
    public String listAllUsers(Model model) {

        List<UserDto> users = userService.findAll();

        model.addAttribute("users", users);
        model.addAttribute("availableRoles", Role.values());

        return "user/users";
    }

    @GetMapping("/students")
    public String listAllStudents(Model model) {
        List<UserDto> users = userService.findAllByRole("STUDENT");
        model.addAttribute("users", users);
        return "user/students";
    }

    @GetMapping("/teachers")
    public String listAllTeachers(Model model) {
        List<UserDto> users = userService.findAllByRole("TEACHER");
        model.addAttribute("users", users);
        return "user/teachers";
    }

    @GetMapping("/new")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public String showCreateForm(Model model) {
        model.addAttribute("user", UserDto.builder().build());
        return "user/form";
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public String addUser(@ModelAttribute("user") UserDto userDto) {
        userService.create(userDto);
        return REDIRECT;
    }

    @GetMapping("/{id}/edit")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("user", userService.findById(id));
        return "user/form";
    }

    @PostMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public String updateUser(@PathVariable Long id, @ModelAttribute("user") UserDto userDto) {
        if (!Objects.equals(userDto.id(), id)) {
            throw new IllegalArgumentException("Invalid ID provided");
        }
        userService.update(id, userDto);
        return REDIRECT;
    }

    @PostMapping("/{id}/delete")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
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
}