package com.abhinavkanth.Expence.Tracker.App.Service;

import org.springframework.stereotype.Service;

import com.abhinavkanth.Expence.Tracker.App.Model.User;

@Service
public interface UserService {
    void saveNewUser(User user);
    User findByEmail(String email);
<<<<<<< HEAD
    boolean existsByEmail(String email);
=======
>>>>>>> 7ae1a439c0e5641f26d0b40af41a7865951235ee
    
}

