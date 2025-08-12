package ua.foxminded.university_cms.web;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import ua.foxminded.university_cms.service.impl.UserService;
import ua.foxminded.university_cms.web.dto.UserDto;

@ControllerAdvice
public class GlobalControllerAdvice {

    private static final Logger logger = LoggerFactory.getLogger(GlobalControllerAdvice.class);

    private final UserService userService;

    @Autowired
    public GlobalControllerAdvice(UserService userService) {
        this.userService = userService;
    }

    @ModelAttribute
    public void addUserAttributes(Model model, Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return;
        }

        String username = authentication.getName();
        model.addAttribute("username", username);

        // Handle master admin profile
        if ("admin".equals(username)) {
            model.addAttribute("userRole", "Administrator");
            model.addAttribute("isAuthenticated", true);
            return;
        }

        // Get user role from Spring Security authorities
        String userRole = extractRoleFromAuthorities(authentication);
        if (userRole != null) {
            model.addAttribute("userRole", userRole);
            model.addAttribute("isAuthenticated", true);

            // Load unified user details
            try {
                UserDto userDto = userService.findByAlias(username);
                if (userDto != null) {
                    model.addAttribute("user", userDto);
                }
            } catch (Exception e) {
                logger.warn("Failed to load user details for {}: {}", username, e.getMessage());
            }
        } else {
            logger.warn("No role found for user: {}", username);
        }
    }

    /**
     * Extract user role from Spring Security authorities
     */
    private String extractRoleFromAuthorities(Authentication authentication) {
        return authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .filter(authority -> authority.startsWith("ROLE_"))
                .map(authority -> authority.substring(5)) // Remove "ROLE_" prefix
                .map(this::mapRoleToDisplayName)
                .findFirst()
                .orElse(null);
    }

    /**
     * Map Spring Security role to display name
     */
    private String mapRoleToDisplayName(String role) {
        return switch (role.toLowerCase()) {
            case "admin" -> "Administrator";
            case "student" -> "Student";
            case "teacher" -> "Teacher";
            default -> role;
        };
    }
}