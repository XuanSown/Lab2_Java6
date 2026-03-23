package com.example.lab3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.lab3.entity.User;
@Repository
public interface UserDAO extends JpaRepository<User, String>{

}
