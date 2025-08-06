package ua.foxminded.university_cms.web;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import ua.foxminded.university_cms.service.GroupManager;
import ua.foxminded.university_cms.web.dto.GroupDto;

import java.util.List;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class GroupControllerTest {

    private MockMvc mockMvc;

    @Mock
    private GroupManager groupService;

    @BeforeEach
    void setUp() {
        GroupController controller = new GroupController(groupService);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void shouldFindByName() throws Exception {
        List<GroupDto> groups = List.of(GroupDto.builder().id(1L).name("CS-101").build());

        given(groupService.findByName("CS-101")).willReturn(groups);

        mockMvc.perform(get("/api/groups/name/CS-101"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(1));
    }

    @Test
    void shouldGetGroupsWebPage() throws Exception {
        List<GroupDto> groups = List.of(GroupDto.builder().id(1L).name("CS-101").build());

        given(groupService.findAll()).willReturn(groups);

        mockMvc.perform(get("/groups"))
                .andExpect(status().isOk())
                .andExpect(view().name("group/Groups"))
                .andExpect(model().attributeExists("groups"));
    }
}