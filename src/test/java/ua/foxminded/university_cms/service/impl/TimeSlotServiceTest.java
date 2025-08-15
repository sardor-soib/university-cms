package ua.foxminded.university_cms.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ua.foxminded.university_cms.repository.TimeSlotRepository;
import ua.foxminded.university_cms.repository.entity.TimeSlot;
import ua.foxminded.university_cms.service.exception.ResourceNotFoundException;
import ua.foxminded.university_cms.service.mapper.TimeSlotMapper;
import ua.foxminded.university_cms.web.dto.TimeSlotDto;

import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TimeSlotServiceTest {

    @Mock
    private TimeSlotRepository timeSlotRepository;

    @Mock
    private TimeSlotMapper timeSlotMapper;

    @InjectMocks
    private TimeSlotService timeSlotService;

    private TimeSlot testTimeSlot;
    private TimeSlotDto testTimeSlotDto;

    @BeforeEach
    void setUp() {
        testTimeSlot = new TimeSlot(1L, LocalTime.of(9, 0), LocalTime.of(10, 30), null, null, null);

        testTimeSlotDto = TimeSlotDto.builder().id(1L).startTime("09:00").endTime("10:30").build();
    }

    @Test
    void findById_shouldReturnTimeSlotDto() {
        when(timeSlotRepository.findById(1L)).thenReturn(Optional.of(testTimeSlot));
        when(timeSlotMapper.toDto(testTimeSlot)).thenReturn(testTimeSlotDto);

        TimeSlotDto result = timeSlotService.findById(1L);

        assertThat(result).isEqualTo(testTimeSlotDto);
    }

    @Test
    void findAll_shouldReturnListOfTimeSlotDtos() {
        when(timeSlotRepository.findAll()).thenReturn(List.of(testTimeSlot));
        when(timeSlotMapper.toDtoList(List.of(testTimeSlot))).thenReturn(List.of(testTimeSlotDto));

        List<TimeSlotDto> results = timeSlotService.findAll();

        assertThat(results).hasSize(1);
        assertThat(results.get(0)).isEqualTo(testTimeSlotDto);
    }

    @Test
    void create_shouldSaveAndReturnTimeSlotDto() {
        when(timeSlotRepository.save(any(TimeSlot.class))).thenReturn(testTimeSlot);
        when(timeSlotMapper.toEntity(testTimeSlotDto)).thenReturn(testTimeSlot);
        when(timeSlotMapper.toDto(testTimeSlot)).thenReturn(testTimeSlotDto);

        TimeSlotDto result = timeSlotService.create(testTimeSlotDto);

        assertThat(result).isEqualTo(testTimeSlotDto);
        verify(timeSlotRepository).save(testTimeSlot);
    }

    @Test
    void update_shouldUpdateExistingTimeSlot() {
        when(timeSlotRepository.existsById(1L)).thenReturn(true);
        when(timeSlotMapper.toEntity(testTimeSlotDto)).thenReturn(testTimeSlot);
        when(timeSlotRepository.save(testTimeSlot)).thenReturn(testTimeSlot);
        when(timeSlotMapper.toDto(testTimeSlot)).thenReturn(testTimeSlotDto);

        TimeSlotDto result = timeSlotService.update(1L, testTimeSlotDto);

        assertThat(result).isEqualTo(testTimeSlotDto);
        verify(timeSlotRepository).save(testTimeSlot);
        verify(timeSlotMapper).toDto(testTimeSlot);
    }

    @Test
    void update_shouldThrowWhenTimeSlotNotFound() {
        when(timeSlotRepository.existsById(999L)).thenReturn(false);

        assertThatThrownBy(() -> timeSlotService.update(999L, testTimeSlotDto))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Time slot with ID 999 not found");
    }

    @Test
    void remove_shouldDeleteTimeSlot() {
        timeSlotService.remove(1L);

        verify(timeSlotRepository).deleteById(1L);
    }

    @Test
    void remove_shouldThrowWhenTimeSlotNotFound() {
        doThrow(new ResourceNotFoundException("Time slot with ID 999 not found"))
                .when(timeSlotRepository).deleteById(999L);

        assertThatThrownBy(() -> timeSlotService.remove(999L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Time slot with ID 999 not found");

        verify(timeSlotRepository).deleteById(999L);
    }
}
