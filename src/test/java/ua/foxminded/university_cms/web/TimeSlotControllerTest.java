package ua.foxminded.university_cms.web;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import ua.foxminded.university_cms.service.TimeSlotManager;
import ua.foxminded.university_cms.web.dto.TimeSlotDto;

import java.util.List;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class TimeSlotControllerTest {

    private MockMvc mockMvc;

    @Mock
    private TimeSlotManager timeSlotService;

    @BeforeEach
    void setUp() {
        TimeSlotController controller = new TimeSlotController(timeSlotService);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void shouldFindAllTimeSlotsWeb() throws Exception {
        List<TimeSlotDto> timeSlots = List.of(
                TimeSlotDto.builder()
                        .id(1L)
                        .startTime("09:30")
                        .endTime("11:30")
                        .activity("LECTURE")
                        .room("Room 101")
                        .scheduleId(1L)
                        .build()
        );

        given(timeSlotService.findAll()).willReturn(timeSlots);

        mockMvc.perform(get("/timeslots"))
                .andExpect(status().isOk())
                .andExpect(view().name("timeslot/TimeSlots"))
                .andExpect(model().attributeExists("timeslots"));
    }
}