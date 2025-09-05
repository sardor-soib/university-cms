package ua.foxminded.university_cms.web;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import ua.foxminded.university_cms.service.CourseManager;
import ua.foxminded.university_cms.service.GroupManager;
import ua.foxminded.university_cms.service.impl.UserService;
import ua.foxminded.university_cms.web.dto.CourseDto;
import ua.foxminded.university_cms.web.dto.GroupDto;
import ua.foxminded.university_cms.web.dto.UserDto;

import java.util.List;
import java.util.Set;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class EnrollmentControllerTest {

    private MockMvc mockMvc;

    @Mock
    private UserService userService;

    @Mock
    private CourseManager courseManager;

    @Mock
    private GroupManager groupManager;

    private UserDto studentDto;
    private UserDto teacherDto;

    @BeforeEach
    void setUp() {
        EnrollmentController controller = new EnrollmentController(userService, courseManager, groupManager);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();

        studentDto = UserDto.builder().id(1L).fullName("student1").role("STUDENT").build();
        teacherDto = UserDto.builder().id(2L).fullName("teacher1").role("TEACHER").build();
    }

    @Test
    void shouldShowEnrollmentFormForStudent() throws Exception {
        given(userService.findById(1L)).willReturn(studentDto);
        given(courseManager.findAll()).willReturn(List.of(CourseDto.builder().id(1L).name("Math").build()));
        given(groupManager.findAll()).willReturn(List.of(GroupDto.builder().id(1L).name("Group A").build()));

        mockMvc.perform(get("/enrollments/{userId}", 1L))
                .andExpect(status().isOk())
                .andExpect(view().name("user/enrollment"))
                .andExpect(model().attributeExists("user"))
                .andExpect(model().attributeExists("allCourses"))
                .andExpect(model().attributeExists("allGroups"));
    }

    @Test
    void shouldShowEnrollmentFormForTeacher() throws Exception {
        given(userService.findById(2L)).willReturn(teacherDto);
        given(courseManager.findAll()).willReturn(List.of(CourseDto.builder().id(1L).name("Math").build()));

        mockMvc.perform(get("/enrollments/{userId}", 2L))
                .andExpect(status().isOk())
                .andExpect(view().name("user/enrollment"))
                .andExpect(model().attributeExists("user"))
                .andExpect(model().attributeExists("allCourses"))
                .andExpect(model().attributeDoesNotExist("allGroups"));
    }

    @Test
    void shouldProcessEnrollment() throws Exception {
        mockMvc.perform(post("/enrollments/{userId}", 1L)
                        .param("groupId", "1")
                        .param("courseIds", "1", "2")
                        .param("from", "users"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/users"));

        verify(userService).updateEnrollments(1L, 1L, Set.of(1L, 2L));
    }

    @Test
    void shouldProcessEnrollmentWithoutCourses() throws Exception {
        mockMvc.perform(post("/enrollments/{userId}", 1L)
                        .param("from", "students"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/students"));

        verify(userService).updateEnrollments(eq(1L), ArgumentMatchers.isNull(), eq(Set.of()));
    }
}