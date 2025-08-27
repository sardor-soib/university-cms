package ua.foxminded.university_cms.service;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;
import ua.foxminded.university_cms.web.dto.UserDto;

import java.util.Collection;

public class CustomUserDetails extends User {
    private final Long id;

    public CustomUserDetails(UserDto user, Collection<? extends GrantedAuthority> authorities) {
        super(user.alias(), user.password(), authorities);
        this.id = user.id();
    }

    public Long getId() {
        return id;
    }
}