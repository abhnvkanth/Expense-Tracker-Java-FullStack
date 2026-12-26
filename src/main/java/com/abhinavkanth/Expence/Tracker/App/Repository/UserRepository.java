package com.abhinavkanth.Expence.Tracker.App.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abhinavkanth.Expence.Tracker.App.Model.User;

public interface UserRepository extends JpaRepository<User,Long>{
   
    User findByEmail(String email);
    boolean existsByEmailIgnoreCase(String email);
    User findByName(String name);
}
