package com.abhinavkanth.Expence.Tracker.App.Service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;

import com.abhinavkanth.Expence.Tracker.App.Model.User;
import com.abhinavkanth.Expence.Tracker.App.Repository.UserRepository;

@ExtendWith(MockitoExtension.class)
class CustomUserDetailsServiceTests {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private CustomUserDetailsService userDetailsService;

    @Test
    void trimsAndLowercasesEmailBeforeLookingUpUser() {
        User user = new User();
        user.setEmail("abhinavkanth234@gmail.com");
        user.setPassword("stored-encoded-password");
        when(userRepository.findByEmail("abhinavkanth234@gmail.com")).thenReturn(user);

        UserDetails details = userDetailsService.loadUserByUsername("  AbhinavKanth234@GMAIL.com  ");

        assertEquals("abhinavkanth234@gmail.com", details.getUsername());
        assertEquals("stored-encoded-password", details.getPassword());
        verify(userRepository).findByEmail("abhinavkanth234@gmail.com");
    }
}
