package ua.foxminded.university_cms.web;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import ua.foxminded.university_cms.service.ScheduleManager;
import ua.foxminded.university_cms.service.TimeSlotManager;
import ua.foxminded.university_cms.web.dto.ScheduleDto;

import java.util.List;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class ScheduleControllerTest {

    private MockMvc mockMvc;

    @Mock
    private ScheduleManager scheduleService;

    @Mock
    private TimeSlotManager timeSlotService;

    @BeforeEach
    void setUp() {
        ScheduleController controller = new ScheduleController(scheduleService, timeSlotService);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void shouldFindAllSchedulesWeb() throws Exception {
        List<ScheduleDto> schedules = List.of(
                ScheduleDto.builder().id(1L).ownerId(1L).build()
        );

        given(scheduleService.findAll()).willReturn(schedules);

        mockMvc.perform(get("/schedules"))
                .andExpect(status().isOk())
                .andExpect(view().name("schedule/list"))
                .andExpect(model().attributeExists("schedules"));
    }
}