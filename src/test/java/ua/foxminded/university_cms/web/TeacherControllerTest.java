package ua.foxminded.university_cms.web;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import ua.foxminded.university_cms.service.UserManager;
import ua.foxminded.university_cms.web.dto.TeacherDto;

import java.util.List;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class TeacherControllerTest {

    private MockMvc mockMvc;

    @Mock
    private UserManager<TeacherDto> teacherService;

    @BeforeEach
    void setUp() {
        TeacherController controller = new TeacherController(teacherService);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void shouldFindAllTeachersWeb() throws Exception {
        List<TeacherDto> teachers = List.of(
                TeacherDto.builder().id(1L).fullName("Dr. Smith").build()
        );

        given(teacherService.findAll()).willReturn(teachers);

        mockMvc.perform(get("/teachers"))
                .andExpect(status().isOk())
                .andExpect(view().name("teacher/Teachers"))
                .andExpect(model().attributeExists("teachers"));
    }
}