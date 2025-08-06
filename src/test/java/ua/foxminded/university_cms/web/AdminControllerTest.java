package ua.foxminded.university_cms.web;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import ua.foxminded.university_cms.service.UserManager;
import ua.foxminded.university_cms.web.dto.AdminDto;

import java.util.List;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class AdminControllerTest {

    private MockMvc mockMvc;

    @Mock
    private UserManager<AdminDto> adminService;

    @BeforeEach
    void setUp() {
        AdminController controller = new AdminController(adminService);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void shouldFindAllAdminsWeb() throws Exception {
        List<AdminDto> admins = List.of(
                AdminDto.builder().id(1L).fullName("Admin User").build()
        );

        given(adminService.findAll()).willReturn(admins);

        mockMvc.perform(get("/admins"))
                .andExpect(status().isOk())
                .andExpect(view().name("admin/Admins"))
                .andExpect(model().attributeExists("admins"));
    }
}