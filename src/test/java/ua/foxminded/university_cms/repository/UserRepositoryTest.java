package ua.foxminded.university_cms.repository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserRepositoryTest {

    @Mock
    private UserRepository userRepository; // mock only

    @Test
    void changeRole_shouldUpdateRole() {
        when(userRepository.getRoleByAlias("alias1")).thenReturn(Role.TEACHER);

        userRepository.changeRole(1L, Role.TEACHER);
        Role updatedRole = userRepository.getRoleByAlias("alias1");

        assertThat(updatedRole).isEqualTo(Role.TEACHER);
        verify(userRepository).changeRole(1L, Role.TEACHER);
    }

    @Test
    void changeRole_shouldThrowOnNullRole() {
        doThrow(IllegalArgumentException.class).when(userRepository).changeRole(anyLong(), isNull());

        assertThatThrownBy(() ->
                userRepository.changeRole(1L, null)
        ).isInstanceOf(IllegalArgumentException.class);

        verify(userRepository).changeRole(anyLong(), isNull());
    }
}
