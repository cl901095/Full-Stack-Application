package com.application.Fullstack_backend.repository;

import com.application.Fullstack_backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Userrepository extends JpaRepository<User, Long> {

}
