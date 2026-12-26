package com.abhinavkanth.Expence.Tracker.App.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abhinavkanth.Expence.Tracker.App.Model.User;

public interface UserRepository extends JpaRepository<User,Long>{
   
    User findByEmail(String email);
<<<<<<< HEAD
    boolean existsByEmailIgnoreCase(String email);
=======
>>>>>>> 7ae1a439c0e5641f26d0b40af41a7865951235ee
    User findByName(String name);
}
