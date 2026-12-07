package com.example.testes.teste_automatizado.resources;

import com.example.testes.teste_automatizado.Services.Imple.UserServiceImple;
import com.example.testes.teste_automatizado.Services.UserService;
import com.example.testes.teste_automatizado.domain.Dto.UserDto;
import com.example.testes.teste_automatizado.domain.Dto.UserDtoResposta;
import com.example.testes.teste_automatizado.domain.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;


@SpringBootTest
class UserResoucesTest {

    @InjectMocks
    private UserResouces userResouces;

    @Mock
    private UserServiceImple userServiceImple;

    @Mock
    private UserService userService;

    private UserDto userDto;
    private UserDtoResposta userDtoResposta;
    private User user;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
        startuser();
    }

    @Test
    void findById() {
    }

    @Test
    void findAll() {
    }

    @Test
    void save() {
    }

    @Test
    void update() {
    }

    @Test
    void delete() {
    }

    private void startuser() {

        user = new User();

        user.setId(1);
        user.setEmail("torrestt@gmail.com");
        user.setNome("torres");
        user.setSenha(123);

        Optional<User> optionalUser = Optional.of(user);
    }


}