package ua.foxminded.university_cms.security;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import ua.foxminded.university_cms.service.impl.CustomUserDetailsService;
import ua.foxminded.university_cms.service.impl.UserService;
import ua.foxminded.university_cms.web.dto.UserDto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CustomUserDetailsServiceTest {

    private static final String TEST_USERNAME = "testuser";
    private static final String TEST_PASSWORD = "password";
    private static final String TEST_ROLE = "ROLE_USER";
    @Mock
    private UserService userService;
    @InjectMocks
    private CustomUserDetailsService userDetailsService;
    private UserDto testUser;

    @BeforeEach
    void setUp() {
        testUser = UserDto.builder()
                .id(1L)
                .alias(TEST_USERNAME)
                .password(TEST_PASSWORD)
                .role("USER").build();
    }

    @Test
    void loadUserByUsername_shouldReturnUserDetails_whenUserExists() {
        when(userService.findByAlias(TEST_USERNAME)).thenReturn(testUser);

        UserDetails userDetails = userDetailsService.loadUserByUsername(TEST_USERNAME);

        assertThat(userDetails).isNotNull();
        assertThat(userDetails.getUsername()).isEqualTo(TEST_USERNAME);
        assertThat(userDetails.getPassword()).isEqualTo(TEST_PASSWORD);
        assertThat(userDetails.getAuthorities()).hasSize(1);
        assertThat(userDetails.getAuthorities().iterator().next().getAuthority()).isEqualTo(TEST_ROLE);
    }

    @Test
    void loadUserByUsername_shouldThrowException_whenUserNotFound() {
        String nonExistentUsername = "nonexistent";
        when(userService.findByAlias(nonExistentUsername)).thenReturn(UserDto.builder().build());

        assertThatThrownBy(() -> userDetailsService.loadUserByUsername(nonExistentUsername))
                .isInstanceOf(UsernameNotFoundException.class)
                .hasMessageContaining("User not found with username: %s".formatted(nonExistentUsername));
    }

    @Test
    void loadUserByUsername_shouldMapUserToUserDetails() {
        when(userService.findByAlias(TEST_USERNAME)).thenReturn(testUser);

        UserDetails userDetails = userDetailsService.loadUserByUsername(TEST_USERNAME);

        assertThat(userDetails).isNotNull();
        assertThat(userDetails.isAccountNonExpired()).isTrue();
        assertThat(userDetails.isAccountNonLocked()).isTrue();
        assertThat(userDetails.isCredentialsNonExpired()).isTrue();
        assertThat(userDetails.isEnabled()).isTrue();
    }
}
