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
import ua.foxminded.university_cms.web.dto.CourseDto;

import java.util.List;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class CourseControllerTest {

    private MockMvc mockMvc;

    @Mock
    private CourseManager courseService;

    @BeforeEach
    void setUp() {
        CourseController controller = new CourseController(courseService);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void shouldListAllCourses() throws Exception {
        List<CourseDto> courses = List.of(CourseDto.builder().id(1L).name("Mathematics").build());
        given(courseService.findAll()).willReturn(courses);

        mockMvc.perform(get("/courses"))
                .andExpect(status().isOk())
                .andExpect(view().name("course/list"))
                .andExpect(model().attributeExists("courses"));
    }

    @Test
    void shouldShowCreateForm() throws Exception {
        mockMvc.perform(get("/courses/new"))
                .andExpect(status().isOk())
                .andExpect(view().name("course/form.html"))
                .andExpect(model().attributeExists("course"));
    }

    @Test
    void shouldAddCourse() throws Exception {
        mockMvc.perform(post("/courses")
                        .param("name", "Physics"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/courses"));

        verify(courseService).create(ArgumentMatchers.any(CourseDto.class));
    }

    @Test
    void shouldShowEditForm() throws Exception {
        CourseDto course = CourseDto.builder().id(1L).name("Chemistry").build();
        given(courseService.findById(1L)).willReturn(course);

        mockMvc.perform(get("/courses/1/edit"))
                .andExpect(status().isOk())
                .andExpect(view().name("course/form.html"))
                .andExpect(model().attributeExists("course"));
    }

    @Test
    void shouldUpdateCourse() throws Exception {
        mockMvc.perform(post("/courses/1")
                        .param("id", "1")
                        .param("name", "Updated Course"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/courses"));

        verify(courseService).update(eq(1L), ArgumentMatchers.any(CourseDto.class));
    }

    @Test
    void shouldDeleteCourse() throws Exception {
        mockMvc.perform(post("/courses/1/delete"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/courses"));

        verify(courseService).remove(1L);
    }

    @Test
    void shouldSearchCourses() throws Exception {
        List<CourseDto> courses = List.of(CourseDto.builder().id(2L).name("Biology").build());
        given(courseService.findByName("Bio")).willReturn(courses);

        mockMvc.perform(get("/courses/search").param("query", "Bio"))
                .andExpect(status().isOk())
                .andExpect(view().name("course/list"))
                .andExpect(model().attributeExists("courses"));
    }

    @Test
    void shouldReturnAllCoursesIfSearchQueryIsEmpty() throws Exception {
        List<CourseDto> courses = List.of(CourseDto.builder().id(3L).name("History").build());
        given(courseService.findAll()).willReturn(courses);

        mockMvc.perform(get("/courses/search").param("query", ""))
                .andExpect(status().isOk())
                .andExpect(view().name("course/list"))
                .andExpect(model().attributeExists("courses"));
    }
}
