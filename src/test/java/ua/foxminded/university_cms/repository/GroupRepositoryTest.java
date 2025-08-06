package ua.foxminded.university_cms.repository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ua.foxminded.university_cms.repository.entity.Group;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GroupRepositoryTest {

    @Mock
    private GroupRepository groupRepository;

    @Test
    void findByStudentCount_shouldCallRepositoryWithCorrectParameter() {
        Group group = new Group(1L, "Group1");
        when(groupRepository.findByStudentCount(2)).thenReturn(Optional.of(List.of(group)));

        groupRepository.findByStudentCount(2);

        verify(groupRepository).findByStudentCount(2);
    }

    @Test
    void addStudentToGroup_shouldCallRepositoryWithCorrectParameters() {
        doNothing().when(groupRepository).addStudentToGroup(1L, 2L);

        groupRepository.addStudentToGroup(1L, 2L);

        verify(groupRepository).addStudentToGroup(1L, 2L);
    }

    @Test
    void removeStudentFromGroup_shouldCallRepositoryWithCorrectParameters() {
        doNothing().when(groupRepository).removeStudentFromGroup(1L, 2L);

        groupRepository.removeStudentFromGroup(1L, 2L);

        verify(groupRepository).removeStudentFromGroup(1L, 2L);
    }
}