package com.abhinavkanth.Expence.Tracker.App.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.abhinavkanth.Expence.Tracker.App.Model.User;
import com.abhinavkanth.Expence.Tracker.App.Repository.UserRepository;
import java.util.Locale;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository repo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void saveNewUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword())); // hash password
        repo.save(user);
    }

    @Override
    public User findByEmail(String email) {
        return repo.findByEmail(email == null ? null : email.trim().toLowerCase(Locale.ROOT));
    }

    @Override
    public boolean existsByEmail(String email) {
        return email != null && repo.existsByEmailIgnoreCase(email.trim());
    }
}
