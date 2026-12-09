package com.example.testes.teste_automatizado.Repository;

import com.example.testes.teste_automatizado.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Integer> {

    Optional<User> findByEmail(String email);




}
