package com.example.testes.teste_automatizado.config;

import com.example.testes.teste_automatizado.Repository.UserRepository;
import com.example.testes.teste_automatizado.domain.User;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.List;

@Configuration
@Profile("local")
public class LocalConfig {

    @Autowired
    private UserRepository userRepository;


    @Bean
    public ModelMapper mapper() {
        return new ModelMapper();
    }

    @Bean
    public CommandLineRunner startTB() {

        return args -> {

            User user1 = new User(null, "torres",
                    "torres1001@gmail.com", 2026);

            User user2 = new User(null, "thayllane",
                    "tata@gmail.com", 2020);

            userRepository.saveAll(List.of(user1, user2));


        };







    }
}
