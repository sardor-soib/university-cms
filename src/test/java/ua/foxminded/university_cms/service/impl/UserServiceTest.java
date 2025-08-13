package ua.foxminded.university_cms.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ua.foxminded.university_cms.repository.Role;
import ua.foxminded.university_cms.repository.UserRepository;
import ua.foxminded.university_cms.repository.entity.User;
import ua.foxminded.university_cms.service.exception.ResourceNotFoundException;
import ua.foxminded.university_cms.service.mapper.CourseMapper;
import ua.foxminded.university_cms.service.mapper.UserMapper;
import ua.foxminded.university_cms.web.dto.CourseDto;
import ua.foxminded.university_cms.web.dto.UserDto;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {
    @Mock
    private UserRepository userRepository;
    @Mock
    private UserMapper userMapper;
    @Mock
    private CourseMapper courseMapper;

    @InjectMocks
    private UserService userService;

    private User testUser;
    private UserDto testUserDto;
    private CourseDto testCourseDto;

    @BeforeEach
    void setUp() {
        testUser = User.builder().id(1L).alias("alias").email("user@email.com").role(Role.STUDENT).build();
        testUserDto = UserDto.builder().id(1L).alias("alias").email("user@email.com").role(Role.STUDENT.name()).build();
        testCourseDto = CourseDto.builder().id(2L).name("Math 101").build();
    }

    @Test
    void create_shouldSaveUserAndReturnDto() {
        when(userMapper.toEntity(testUserDto)).thenReturn(testUser);
        when(userRepository.save(testUser)).thenReturn(testUser);
        when(userMapper.toDto(testUser)).thenReturn(testUserDto);
        UserDto result = userService.create(testUserDto);
        assertThat(result).isEqualTo(testUserDto);
        verify(userRepository).save(testUser);
    }

    @Test
    void findAll_shouldReturnMappedUserDtos() {
        when(userRepository.findAll()).thenReturn(List.of(testUser));
        when(userMapper.toDtoList(List.of(testUser))).thenReturn(List.of(testUserDto));
        List<UserDto> results = userService.findAll();
        assertThat(results).containsExactly(testUserDto);
    }

    @Test
    void update_shouldUpdateIfExists() {
        when(userRepository.existsById(1L)).thenReturn(true);
        when(userMapper.toEntity(testUserDto)).thenReturn(testUser);
        when(userRepository.save(any(User.class))).thenReturn(testUser);
        when(userMapper.toDto(any(User.class))).thenReturn(testUserDto);
        UserDto result = userService.update(1L, testUserDto);
        assertThat(result).isEqualTo(testUserDto);
        verify(userRepository).save(testUser);
    }

    @Test
    void update_shouldThrowIfNotExists() {
        when(userRepository.existsById(404L)).thenReturn(false);
        assertThatThrownBy(() -> userService.update(404L, testUserDto))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("User not found with id");
    }

    @Test
    void remove_shouldDeleteIfExists() {
        when(userRepository.existsById(1L)).thenReturn(true);
        userService.remove(1L);
        verify(userRepository).deleteById(1L);
    }

    @Test
    void remove_shouldThrowIfNotExists() {
        when(userRepository.existsById(404L)).thenReturn(false);
        assertThatThrownBy(() -> userService.remove(404L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("User not found with id");
    }

    @Test
    void findById_shouldReturnUserDto() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
        when(userMapper.toDto(testUser)).thenReturn(testUserDto);
        assertThat(userService.findById(1L)).isEqualTo(testUserDto);
    }

    @Test
    void findById_shouldThrowIfNotFound() {
        when(userRepository.findById(404L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> userService.findById(404L))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void enrollToCourse_shouldThrowIfUserNotEnrollableOrAlreadyEnrolledOrNotExist() {
        // isEnrollable returns false, isEnrolledToCourse returns true, isExist returns false
        when(userRepository.isEnrollable(Role.STUDENT)).thenReturn(false);
        when(courseMapper.toEntity(testCourseDto)).thenReturn(null);
        // Stubs isEnrolledToCourse and isExist with false for testing branch
        doReturn(false).when(userRepository).isEnrolled(anyLong(), any());
        doReturn(false).when(userRepository).existsById(anyLong());
        assertThatThrownBy(() -> userService.enrollToCourse(999L, testCourseDto, "STUDENT"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("not enrollable");
    }
}
