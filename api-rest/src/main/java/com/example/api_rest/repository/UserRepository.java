package com.example.api_rest.repository;

import com.example.api_rest.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {

    List<User> findByNomeContainingIgnoreCase(String nome);
}
