package ua.foxminded.university_cms.web;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import ua.foxminded.university_cms.service.GroupManager;
import ua.foxminded.university_cms.web.dto.GroupDto;

import java.util.List;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class GroupControllerTest {

    private MockMvc mockMvc;

    @Mock
    private GroupManager groupService;

    private GroupDto group;

    @BeforeEach
    void setUp() {
        GroupController controller = new GroupController(groupService);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();

        group = GroupDto.builder()
                .name("AB-12")
                .studentCount(25)
                .build();
    }

    @Test
    void shouldListAllGroups() throws Exception {
        given(groupService.findAll()).willReturn(List.of(group));

        mockMvc.perform(get("/groups"))
                .andExpect(status().isOk())
                .andExpect(view().name("group/list"))
                .andExpect(model().attributeExists("groups"));
    }

    @Test
    void shouldShowCreateForm() throws Exception {
        mockMvc.perform(get("/groups/new"))
                .andExpect(status().isOk())
                .andExpect(view().name("group/form.html"))
                .andExpect(model().attributeExists("group"));
    }

    @Test
    void shouldAddGroup() throws Exception {
        mockMvc.perform(post("/groups")
                        .param("name", "CD-34"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/groups"));

        verify(groupService).create(ArgumentMatchers.any(GroupDto.class));
    }

    @Test
    void shouldShowEditForm() throws Exception {
        given(groupService.findById(1L)).willReturn(group);

        mockMvc.perform(get("/groups/1/edit"))
                .andExpect(status().isOk())
                .andExpect(view().name("group/form.html"))
                .andExpect(model().attributeExists("group"));
    }

    @Test
    void shouldUpdateGroup() throws Exception {
        mockMvc.perform(post("/groups/1")
                        .param("id", "1")
                        .param("name", "EF-56"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/groups"));

        verify(groupService).update(eq(1L), ArgumentMatchers.any(GroupDto.class));
    }

    @Test
    void shouldDeleteGroup() throws Exception {
        mockMvc.perform(post("/groups/1/delete"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/groups"));

        verify(groupService).remove(1L);
    }

    @Test
    void shouldReturnGroupsByName() throws Exception {

        mockMvc.perform(get("/groups/search").param("query", "AB-12"))
                .andExpect(status().isOk())
                .andExpect(view().name("group/list"))
                .andExpect(model().attributeExists("groups"));
    }


    @Test
    void shouldSearchGroupsByStudentCount() throws Exception {
        given(groupService.findByStudentCount(10)).willReturn(List.of(group));
        mockMvc.perform(get("/groups/search").param("query", "10"))
                .andExpect(status().isOk())
                .andExpect(view().name("group/list"))
                .andExpect(model().attributeExists("groups"));
    }

    @Test
    void shouldReturnAllGroupsIfSearchQueryIsBlank() throws Exception {
        mockMvc.perform(get("/groups/search").param("query", ""))
                .andExpect(status().isOk())
                .andExpect(view().name("group/list"))
                .andExpect(model().attributeExists("groups"));
    }
}
