package com.abhinavkanth.Expence.Tracker.App.Service;

import java.util.ArrayList;
<<<<<<< HEAD
import java.util.Locale;
=======
>>>>>>> 7ae1a439c0e5641f26d0b40af41a7865951235ee

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.abhinavkanth.Expence.Tracker.App.Model.User;
import com.abhinavkanth.Expence.Tracker.App.Repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
<<<<<<< HEAD
        String normalizedEmail = email == null ? null : email.trim().toLowerCase(Locale.ROOT);
        User user = userRepository.findByEmail(normalizedEmail);
        if (user == null) {
            throw new UsernameNotFoundException("No account found for the supplied email");
        }
=======
        User user = userRepository.findByEmail(email);
            
>>>>>>> 7ae1a439c0e5641f26d0b40af41a7865951235ee

        return new org.springframework.security.core.userdetails.User(
            user.getEmail(),
            user.getPassword(),
            new ArrayList<>() // no roles
        );
    }
}
