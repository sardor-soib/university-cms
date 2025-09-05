package ua.foxminded.university_cms.web;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import ua.foxminded.university_cms.service.ScheduleManager;
import ua.foxminded.university_cms.service.TimeSlotManager;
import ua.foxminded.university_cms.util.SecurityUtils;
import ua.foxminded.university_cms.web.dto.ScheduleDto;
import ua.foxminded.university_cms.web.dto.TimeSlotDto;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class ScheduleControllerTest {

    private MockMvc mockMvc;

    @Mock
    private ScheduleManager scheduleService;

    @Mock
    private TimeSlotManager timeSlotService;

    @Mock
    private Authentication authentication;

    @BeforeEach
    void setUp() {
        ScheduleController controller = new ScheduleController(scheduleService, timeSlotService);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void shouldListSchedulesWithDefaultParameters() throws Exception {
        List<ScheduleDto> schedules = List.of(
                ScheduleDto.builder().id(1L).ownerId(1L).localDate("2024-01-01").timeSlots(List.of()).build()
        );

        try (MockedStatic<SecurityUtils> mockedSecurity = mockStatic(SecurityUtils.class)) {
            mockedSecurity.when(() -> SecurityUtils.isStudentOrTeacher(any())).thenReturn(false);
            given(scheduleService.findByFilter(null, "day", LocalDate.now().toString())).willReturn(schedules);

            mockMvc.perform(get("/schedules"))
                    .andExpect(status().isOk())
                    .andExpect(view().name("schedule/list"))
                    .andExpect(model().attributeExists("schedules", "viewType", "selectedDate"));
        }
    }

    @Test
    void shouldListSchedulesForStudentOrTeacher() throws Exception {
        List<ScheduleDto> schedules = List.of(
                ScheduleDto.builder().id(1L).ownerId(123L).localDate("2024-01-01").timeSlots(List.of()).build()
        );

        try (MockedStatic<SecurityUtils> mockedSecurity = mockStatic(SecurityUtils.class)) {
            mockedSecurity.when(() -> SecurityUtils.isStudentOrTeacher(authentication)).thenReturn(true);
            mockedSecurity.when(() -> SecurityUtils.getCurrentUserId(authentication)).thenReturn(123L);
            given(scheduleService.findByFilter(eq(123L), eq("day"), any())).willReturn(schedules);

            mockMvc.perform(get("/schedules").principal(authentication))
                    .andExpect(status().isOk())
                    .andExpect(view().name("schedule/list"));
        }
    }

    @Test
    void shouldListSchedulesWithCustomDateAndViewType() throws Exception {
        List<ScheduleDto> schedules = List.of(
                ScheduleDto.builder().id(1L).ownerId(1L).localDate("2024-02-15").timeSlots(List.of()).build()
        );

        try (MockedStatic<SecurityUtils> mockedSecurity = mockStatic(SecurityUtils.class)) {
            mockedSecurity.when(() -> SecurityUtils.isStudentOrTeacher(any())).thenReturn(false);
            given(scheduleService.findByFilter(null, "month", "2024-02-15")).willReturn(schedules);

            mockMvc.perform(get("/schedules")
                            .param("date", "2024-02-15")
                            .param("viewType", "month"))
                    .andExpect(status().isOk())
                    .andExpect(view().name("schedule/list"))
                    .andExpect(model().attribute("viewType", "month"));
        }
    }

    @Test
    void shouldShowCreateForm() throws Exception {
        mockMvc.perform(get("/schedules/new"))
                .andExpect(status().isOk())
                .andExpect(view().name("schedule/form"))
                .andExpect(model().attributeExists("schedule"));
    }

    @Test
    void shouldCreateSchedule() throws Exception {
        ScheduleDto savedSchedule = ScheduleDto.builder().id(1L).ownerId(1L).localDate("2024-01-01").timeSlots(List.of()).build();
        given(scheduleService.create(ArgumentMatchers.any(ScheduleDto.class), eq(List.of()))).willReturn(savedSchedule);

        mockMvc.perform(post("/schedules")
                        .param("ownerId", "1")
                        .param("localDate", "2024-01-01"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/schedules/1/timeslots"));

        verify(scheduleService).create(ArgumentMatchers.any(ScheduleDto.class), eq(List.of()));
    }

    @Test
    void shouldShowEditForm() throws Exception {
        ScheduleDto schedule = ScheduleDto.builder().id(1L).ownerId(1L).localDate("2024-01-01").timeSlots(List.of()).build();
        List<TimeSlotDto> timeSlots = List.of(
                TimeSlotDto.builder().id(1L).startTime("09:00").endTime("10:00").activity("Lecture").room("101").scheduleId(1L).build()
        );

        given(scheduleService.findById(1L)).willReturn(schedule);
        given(timeSlotService.findByScheduleId(1L)).willReturn(timeSlots);

        mockMvc.perform(get("/schedules/1/edit"))
                .andExpect(status().isOk())
                .andExpect(view().name("schedule/form"))
                .andExpect(model().attributeExists("schedule", "timeslots"));
    }

    @Test
    void shouldUpdateSchedule() throws Exception {
        mockMvc.perform(post("/schedules/1")
                        .param("id", "1")
                        .param("ownerId", "1")
                        .param("localDate", "2024-01-01"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/schedules"));

        verify(scheduleService).update(eq(1L), ArgumentMatchers.any(ScheduleDto.class));
    }

    @Test
    void shouldDeleteScheduleGet() throws Exception {
        mockMvc.perform(get("/schedules/1/delete"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/schedules"));

        verifyNoInteractions(scheduleService);
    }

    @Test
    void shouldDeleteSchedulePost() throws Exception {
        mockMvc.perform(post("/schedules/1/delete"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/schedules"));

        verify(scheduleService).remove(1L);
    }

    @Test
    void shouldListSchedulesWithUserId() throws Exception {
        List<ScheduleDto> schedules = List.of(
                ScheduleDto.builder().id(1L).ownerId(5L).localDate("2024-01-01").timeSlots(List.of()).build()
        );

        try (MockedStatic<SecurityUtils> mockedSecurity = mockStatic(SecurityUtils.class)) {
            mockedSecurity.when(() -> SecurityUtils.isStudentOrTeacher(any())).thenReturn(false);
            given(scheduleService.findByFilter(eq(5L), eq("day"), any())).willReturn(schedules);

            mockMvc.perform(get("/schedules").param("userId", "5"))
                    .andExpect(status().isOk())
                    .andExpect(view().name("schedule/list"));
        }
    }
}