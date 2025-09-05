package ua.foxminded.university_cms.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ua.foxminded.university_cms.repository.ScheduleRepository;
import ua.foxminded.university_cms.repository.entity.Schedule;
import ua.foxminded.university_cms.service.TimeSlotManager;
import ua.foxminded.university_cms.service.exception.ResourceNotFoundException;
import ua.foxminded.university_cms.service.mapper.ScheduleMapper;
import ua.foxminded.university_cms.web.dto.ScheduleDto;
import ua.foxminded.university_cms.web.dto.TimeSlotDto;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ScheduleServiceTest {

    @Mock
    private ScheduleRepository scheduleRepository;

    @Mock
    private ScheduleMapper scheduleMapper;

    @Mock
    private TimeSlotManager timeSlotService;

    @InjectMocks
    private ScheduleService scheduleService;

    private Schedule testSchedule;
    private ScheduleDto testScheduleDto;
    private List<TimeSlotDto> testTimeSlots;

    @BeforeEach
    void setUp() {
        testSchedule = new Schedule(1L, null, null, null);
        testScheduleDto = ScheduleDto.builder().id(1L).ownerId(100L).build();
        testTimeSlots = List.of(
                TimeSlotDto.builder().id(1L).startTime("09:00").endTime("10:00").activity("LECTURE").room("101").build(),
                TimeSlotDto.builder().id(2L).startTime("10:15").endTime("11:15").activity("SEMINAR").room("102").build()
        );
    }

    @Test
    void findAll_shouldReturnListOfScheduleDtos() {
        when(scheduleRepository.findAll()).thenReturn(List.of(testSchedule));
        when(scheduleMapper.toDtoList(List.of(testSchedule))).thenReturn(List.of(testScheduleDto));

        List<ScheduleDto> results = scheduleService.findAll();

        assertThat(results).hasSize(1);
        assertThat(results.get(0)).isEqualTo(testScheduleDto);
    }

    @Test
    void create_shouldSaveAndReturnScheduleDto() {
        when(scheduleMapper.toEntity(testScheduleDto)).thenReturn(testSchedule);
        when(scheduleRepository.save(testSchedule)).thenReturn(testSchedule);
        when(scheduleMapper.toDto(testSchedule)).thenReturn(testScheduleDto);

        ScheduleDto result = scheduleService.create(testScheduleDto, testTimeSlots);

        assertThat(result).isEqualTo(testScheduleDto);
        verify(scheduleRepository).save(testSchedule);
    }


    @Test
    void update_shouldUpdateExistingSchedule() {
        when(scheduleRepository.existsById(1L)).thenReturn(true);
        when(scheduleMapper.toEntity(testScheduleDto)).thenReturn(testSchedule);
        when(scheduleRepository.save(testSchedule)).thenReturn(testSchedule);
        when(scheduleMapper.toDto(testSchedule)).thenReturn(testScheduleDto);

        ScheduleDto result = scheduleService.update(1L, testScheduleDto);

        assertThat(result).isEqualTo(testScheduleDto);
        verify(scheduleRepository).save(testSchedule);
    }

    @Test
    void update_shouldThrowWhenScheduleNotFound() {
        when(scheduleRepository.existsById(999L)).thenReturn(false);

        assertThatThrownBy(() -> scheduleService.update(999L, testScheduleDto))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Schedule not found for owner 999");
    }

    @Test
    void remove_shouldDeleteSchedule() {
        when(scheduleRepository.existsById(1L)).thenReturn(true);

        scheduleService.remove(1L);

        verify(scheduleRepository).deleteById(1L);
    }

    @Test
    void isExists_shouldReturnTrueWhenScheduleExists() {
        when(scheduleRepository.existsById(1L)).thenReturn(true);
        boolean exists = scheduleService.isExists(1L);
        assertThat(exists).isTrue();
    }

    @Test
    void isExists_shouldReturnFalseWhenScheduleDoesNotExist() {
        when(scheduleRepository.existsById(999L)).thenReturn(false);
        boolean exists = scheduleService.isExists(999L);
        assertThat(exists).isFalse();
    }
}
