package ua.foxminded.university_cms.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ua.foxminded.university_cms.web.dto.UserDto;

import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private static final Logger logger = LoggerFactory.getLogger(CustomUserDetailsService.class);

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public CustomUserDetailsService(UserService userService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        logger.info("Attempting to authenticate user: {}", username);

        UserDto user = userService.findByAlias(username);

        if (user == null || user.id() == null || user.alias() == null) {
            logger.info("User not found with username: {}", username);
            throw new UsernameNotFoundException("User not found with username: %s".formatted(username));
        }

        // Master admin profile
        if ("admin".equals(username)) {
            logger.info("Using master admin profile");
            return User.builder()
                    .username("admin")
                    .password(passwordEncoder.encode("admin"))
                    .authorities(Collections.singletonList(new SimpleGrantedAuthority("ROLE_ADMIN")))
                    .build();
        }

        logger.info("Found {} user: {}", user.role(), user.alias());
        return User.builder()
                .username(user.alias())
                .password(user.password())
                .authorities(Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + user.role())))
                .build();

    }
}