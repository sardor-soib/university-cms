package ua.foxminded.university_cms.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import ua.foxminded.university_cms.service.CustomUserDetails;
import ua.foxminded.university_cms.web.dto.UserDto;

import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private static final Logger logger = LoggerFactory.getLogger(CustomUserDetailsService.class);

    private final UserService userService;

    @Autowired
    public CustomUserDetailsService(UserService userService) {
        this.userService = userService;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        logger.info("Attempting to authenticate user: {}", username);

        UserDto user = userService.findByAlias(username);

        if (user == null || user.id() == null || user.alias() == null) {
            logger.info("User not found with username: {}", username);
            throw new UsernameNotFoundException("User not found with username: %s".formatted(username));
        }

        logger.info("Found {} user: {}", user.role(), user.alias());
        return new CustomUserDetails(user,
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + user.role())));
    }
}