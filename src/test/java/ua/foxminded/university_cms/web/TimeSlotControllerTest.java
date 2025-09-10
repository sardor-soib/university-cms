package ua.foxminded.university_cms.web;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import ua.foxminded.university_cms.service.ScheduleManager;
import ua.foxminded.university_cms.service.TimeSlotManager;
import ua.foxminded.university_cms.web.dto.ScheduleDto;
import ua.foxminded.university_cms.web.dto.TimeSlotDto;

import java.time.LocalTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class TimeSlotControllerTest {

    private MockMvc mockMvc;

    @Mock
    private TimeSlotManager timeSlotService;

    @Mock
    private ScheduleManager scheduleService;

    private TimeSlotDto timeSlotDto;

    @BeforeEach
    void setUp() {
        TimeSlotController controller = new TimeSlotController(timeSlotService, scheduleService);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();

        timeSlotDto = TimeSlotDto.builder()
                .id(1L)
                .startTime(LocalTime.of(9, 0).toString())
                .endTime(LocalTime.of(10, 30).toString())
                .activity("LECTURE")
                .room("Room 101")
                .scheduleId(1L)
                .build();
    }

    @Test
    void shouldListAllTimeSlots() throws Exception {
        given(timeSlotService.findAll()).willReturn(List.of(timeSlotDto));

        mockMvc.perform(get("/timeslots"))
                .andExpect(status().isOk())
                .andExpect(view().name("timeslot/list"))
                .andExpect(model().attributeExists("timeslot"));
    }

    @Test
    void shouldFindTimeSlotsByScheduleId() throws Exception {
        Long scheduleId = 1L;
        ScheduleDto scheduleDto = ScheduleDto.builder().id(scheduleId).ownerId(1L).localDate("2024-01-01").timeSlots(List.of()).build();
        given(timeSlotService.findByScheduleId(scheduleId)).willReturn(List.of(timeSlotDto));
        given(scheduleService.findById(scheduleId)).willReturn(scheduleDto);

        mockMvc.perform(get("/schedules/{scheduleId}/timeslots", scheduleId))
                .andExpect(status().isOk())
                .andExpect(view().name("timeslot/list"))
                .andExpect(model().attributeExists("timeslots"))
                .andExpect(model().attribute("scheduleId", scheduleId))
                .andExpect(model().attributeExists("schedule"));
    }

    @Test
    void shouldShowCreateForm() throws Exception {
        Long scheduleId = 1L;

        mockMvc.perform(get("/schedules/{scheduleId}/timeslots/new", scheduleId))
                .andExpect(status().isOk())
                .andExpect(view().name("timeslot/form"))
                .andExpect(model().attributeExists("timeslot"))
                .andExpect(model().attribute("scheduleId", scheduleId));
    }

    @Test
    void shouldCreateTimeSlot() throws Exception {
        Long scheduleId = 1L;

        mockMvc.perform(post("/schedules/{scheduleId}/timeslots", scheduleId)
                        .param("startTime", "09:00")
                        .param("endTime", "10:30")
                        .param("activity", "LECTURE")
                        .param("room", "Room 101"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/schedules/1/timeslots"));

        verify(timeSlotService).create(ArgumentMatchers.any(TimeSlotDto.class));
    }

    @Test
    void shouldShowEditForm() throws Exception {
        Long scheduleId = 1L;
        Long timeSlotId = 1L;
        given(timeSlotService.findById(timeSlotId)).willReturn(timeSlotDto);

        mockMvc.perform(get("/schedules/{scheduleId}/timeslots/{id}/edit", scheduleId, timeSlotId))
                .andExpect(status().isOk())
                .andExpect(view().name("timeslot/form"))
                .andExpect(model().attributeExists("timeslot"))
                .andExpect(model().attribute("scheduleId", scheduleId));
    }

    @Test
    void shouldUpdateTimeSlot() throws Exception {
        Long scheduleId = 1L;
        Long timeSlotId = 1L;

        mockMvc.perform(post("/schedules/{scheduleId}/timeslots/{id}", scheduleId, timeSlotId)
                        .param("startTime", "09:00")
                        .param("endTime", "10:30")
                        .param("activity", "LECTURE")
                        .param("room", "Room 101"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/schedules/1/timeslots"));

        verify(timeSlotService).update(eq(timeSlotId), ArgumentMatchers.any(TimeSlotDto.class));
    }

    @Test
    void shouldDeleteTimeSlot() throws Exception {
        Long scheduleId = 1L;
        Long timeSlotId = 1L;

        mockMvc.perform(post("/schedules/{scheduleId}/timeslots/{id}/delete", scheduleId, timeSlotId))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/schedules/1/timeslots"));

        verify(timeSlotService).remove(timeSlotId);
    }
}