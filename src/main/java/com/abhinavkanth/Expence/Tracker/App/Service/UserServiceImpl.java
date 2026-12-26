package com.abhinavkanth.Expence.Tracker.App.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.abhinavkanth.Expence.Tracker.App.Model.User;
import com.abhinavkanth.Expence.Tracker.App.Repository.UserRepository;
<<<<<<< HEAD
import java.util.Locale;
=======
>>>>>>> 7ae1a439c0e5641f26d0b40af41a7865951235ee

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
<<<<<<< HEAD
        return repo.findByEmail(email == null ? null : email.trim().toLowerCase(Locale.ROOT));
    }

    @Override
    public boolean existsByEmail(String email) {
        return email != null && repo.existsByEmailIgnoreCase(email.trim());
    }
=======
        return repo.findByEmail(email);
                
}
>>>>>>> 7ae1a439c0e5641f26d0b40af41a7865951235ee
}
