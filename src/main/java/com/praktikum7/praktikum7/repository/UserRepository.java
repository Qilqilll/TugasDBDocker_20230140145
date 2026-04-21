package com.praktikum7.praktikum7.repository;

import com.praktikum7.praktikum7.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, String> {
}
