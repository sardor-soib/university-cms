package ua.foxminded.university_cms.web;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import ua.foxminded.university_cms.service.impl.CourseService;
import ua.foxminded.university_cms.service.impl.GroupService;
import ua.foxminded.university_cms.service.impl.UserService;
import ua.foxminded.university_cms.web.dto.CourseDto;
import ua.foxminded.university_cms.web.dto.GroupDto;
import ua.foxminded.university_cms.web.dto.UserDto;

import java.util.List;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class UserControllerTest {

    private MockMvc mockMvc;

    @Mock
    private UserService userService;

    @Mock
    private CourseService courseService;

    @Mock
    private GroupService groupService;

    private UserDto userDto;

    @BeforeEach
    void setUp() {
        UserController controller = new UserController(userService, courseService, groupService);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();

        userDto = UserDto.builder().id(1L).fullName("testuser").role("STUDENT").build();
    }

    @Test
    void shouldListAllUsers() throws Exception {
        given(userService.findAll()).willReturn(List.of(userDto));

        mockMvc.perform(get("/users"))
                .andExpect(status().isOk())
                .andExpect(view().name("user/list"))
                .andExpect(model().attributeExists("users"))
                .andExpect(model().attributeExists("availableRoles"));
    }

    @Test
    void shouldListAllStudents() throws Exception {
        given(userService.findAllByRole("STUDENT")).willReturn(List.of(userDto));
        given(groupService.findAll()).willReturn(List.of(GroupDto.builder().id(1L).name("Group A").build()));

        mockMvc.perform(get("/users/students"))
                .andExpect(status().isOk())
                .andExpect(view().name("user/students"))
                .andExpect(model().attributeExists("users"))
                .andExpect(model().attributeExists("allGroups"));
    }

    @Test
    void shouldListStudentsByGroup() throws Exception {
        given(userService.findByGroup(1L)).willReturn(List.of(userDto));
        given(groupService.findAll()).willReturn(List.of(GroupDto.builder().id(1L).name("Group A").build()));

        mockMvc.perform(get("/users/students").param("groupId", "1"))
                .andExpect(status().isOk())
                .andExpect(view().name("user/students"))
                .andExpect(model().attributeExists("users"))
                .andExpect(model().attribute("selectedGroupId", 1L));
    }

    @Test
    void shouldListAllTeachers() throws Exception {
        given(userService.findAllByRole("TEACHER")).willReturn(List.of(userDto));

        mockMvc.perform(get("/users/teachers"))
                .andExpect(status().isOk())
                .andExpect(view().name("user/teachers"))
                .andExpect(model().attributeExists("users"));
    }

    @Test
    void shouldShowCreateForm() throws Exception {
        mockMvc.perform(get("/users/new"))
                .andExpect(status().isOk())
                .andExpect(view().name("user/form"))
                .andExpect(model().attributeExists("user"));
    }

    @Test
    void shouldCreateUser() throws Exception {
        mockMvc.perform(post("/users")
                        .param("username", "newuser")
                        .param("role", "STUDENT"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/users"));

        verify(userService).create(ArgumentMatchers.any(UserDto.class));
    }

    @Test
    void shouldShowEditForm() throws Exception {
        given(userService.findById(1L)).willReturn(userDto);

        mockMvc.perform(get("/users/{id}/edit", 1L))
                .andExpect(status().isOk())
                .andExpect(view().name("user/form"))
                .andExpect(model().attributeExists("user"));
    }

    @Test
    void shouldUpdateUser() throws Exception {
        mockMvc.perform(post("/users/{id}", 1L)
                        .param("id", "1")
                        .param("username", "updateduser")
                        .param("role", "TEACHER"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/users"));

        verify(userService).update(eq(1L), ArgumentMatchers.any(UserDto.class));
    }

    @Test
    void shouldDeleteUser() throws Exception {
        mockMvc.perform(post("/users/{id}/delete", 1L))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/users"));

        verify(userService).remove(1L);
    }

    @Test
    void shouldSearchUsers() throws Exception {
        given(userService.findByKeyFieldsContaining("test")).willReturn(List.of(userDto));

        mockMvc.perform(get("/users/search").param("query", "test"))
                .andExpect(status().isOk())
                .andExpect(view().name("user/list"))
                .andExpect(model().attributeExists("users"));
    }

    @Test
    void shouldChangeUserRole() throws Exception {
        mockMvc.perform(post("/users/changeRole")
                        .param("userId", "1")
                        .param("newRole", "TEACHER"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("users"));

        verify(userService).changeRole(1L, "TEACHER");
    }

    @Test
    void shouldShowUserCourses() throws Exception {
        given(courseService.findByUser(1L)).willReturn(List.of(CourseDto.builder().id(1L).name("Math").build()));
        given(userService.findById(1L)).willReturn(userDto);

        mockMvc.perform(get("/users/{id}/courses", 1L))
                .andExpect(status().isOk())
                .andExpect(view().name("user/list"))
                .andExpect(model().attributeExists("courses"))
                .andExpect(model().attributeExists("user"));
    }
}