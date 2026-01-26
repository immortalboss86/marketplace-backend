package com.example.marketplace.service;

import com.example.marketplace.entity.User;
import com.example.marketplace.exception.UserNotFoundException;
import com.example.marketplace.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {
    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void getById_existingId_returnsUser() {

        User user = new User("john@example.com", "John");

        when(userRepository.findById(1L))
                .thenReturn(Optional.of(user));

        User result = userService.getById(1L);

        assertNotNull(result);
        assertEquals("john@example.com", result.getEmail());
    }

    @Test
    void getById_notExistingId_throwsException() {

        when(userRepository.findById(1L))
                .thenReturn(Optional.empty());


        assertThrows(
               UserNotFoundException.class,
                () -> userService.getById(1L)
        );
    }
}
