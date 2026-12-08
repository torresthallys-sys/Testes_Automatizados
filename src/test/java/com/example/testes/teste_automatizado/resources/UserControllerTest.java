package com.example.testes.teste_automatizado.resources;

import com.example.testes.teste_automatizado.Services.Imple.UserServiceImple;
import com.example.testes.teste_automatizado.domain.Dto.UserDtoResposta;
import com.example.testes.teste_automatizado.domain.User;
import jakarta.validation.constraints.Email;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

import static javax.swing.text.html.parser.DTDConstants.ID;
import static javax.swing.text.html.parser.DTDConstants.NAME;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.when;
import static tools.jackson.databind.jsonFormatVisitors.JsonValueFormat.EMAIL;


@SpringBootTest
class UserControllerTest {

    @InjectMocks
    private UserController userController;

    @Mock
    private UserServiceImple userServiceImple;


    private UserDtoResposta userDtoResposta;
    private User user;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
        startuser();
    }

    @Test
    void findById() {

        when(userServiceImple.findById(anyInt())).thenReturn(userDtoResposta);

        ResponseEntity<UserDtoResposta> response = userController.findById(1);

        assertNotNull(response);
        assertNotNull(response.getBody());
        assertEquals(ResponseEntity.class, response.getClass());
        assertEquals(userDtoResposta, response.getBody());
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    void findAll() {

        when(userServiceImple.findAll()).thenReturn(List.of(userDtoResposta));

        ResponseEntity<List<UserDtoResposta>> response = userController.findAll();

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(List.of(userDtoResposta), response.getBody());
        assertEquals(1, response.getBody().size());
        assertEquals(userDtoResposta.getNome(), response.getBody().get(0).getNome());
        assertEquals(userDtoResposta.getEmail(), response.getBody().get(0).getEmail());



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


        userDtoResposta = new UserDtoResposta(user.getNome(), user.getEmail());
    }


}