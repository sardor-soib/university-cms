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
        when(groupRepository.findByUserCount(2)).thenReturn(Optional.of(List.of(group)));

        groupRepository.findByUserCount(2);

        verify(groupRepository).findByUserCount(2);
    }

    @Test
    void addStudentToGroup_shouldCallRepositoryWithCorrectParameters() {
        doNothing().when(groupRepository).addUserToGroup(1L, 2L);

        groupRepository.addUserToGroup(1L, 2L);

        verify(groupRepository).addUserToGroup(1L, 2L);
    }

    @Test
    void removeStudentFromGroup_shouldCallRepositoryWithCorrectParameters() {
        doNothing().when(groupRepository).removeUsersFromGroup(1L, 2L);

        groupRepository.removeUsersFromGroup(1L, 2L);

        verify(groupRepository).removeUsersFromGroup(1L, 2L);
    }
}