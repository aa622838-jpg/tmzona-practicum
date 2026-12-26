package com.tmzona;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

class UserServiceTest {
    @Test
    void missingUserThrows() {
        UserMapper mapper = mock(UserMapper.class);
        UserService service = new UserService(mapper);
        assertThrows(ResponseStatusException.class, () -> service.delete(99L));
        verify(mapper, never()).delete(99L);
    }
}
