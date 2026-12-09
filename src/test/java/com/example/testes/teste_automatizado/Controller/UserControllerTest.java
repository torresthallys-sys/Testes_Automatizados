package com.example.testes.teste_automatizado.Controller;

import com.example.testes.teste_automatizado.Services.Imple.UserServiceImple;
import com.example.testes.teste_automatizado.domain.Dto.UserDto;
import com.example.testes.teste_automatizado.domain.Dto.UserDtoResposta;
import com.example.testes.teste_automatizado.domain.User;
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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;


@SpringBootTest
class UserControllerTest {

    @InjectMocks
    private UserController userController;

    @Mock
    private UserServiceImple userServiceImple;


    private UserDtoResposta userDtoResposta;
    private User user;
    private UserDto userDto;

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

        when(userServiceImple.create(any(UserDto.class))).thenReturn(userDtoResposta);

        ResponseEntity<UserDtoResposta> response = userController.save(userDto);

        assertNotNull(response);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(userDtoResposta, response.getBody());
    }

    @Test
    void update() {

        when(userServiceImple.update(userDto, 1)).thenReturn(userDtoResposta);

        ResponseEntity<String> response = userController.update(1, userDto);

        assertNotNull(response);
        assertNotNull(response.getBody());
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Usuario atualizado com sucesso", response.getBody());


    }

    @Test
    void delete() {

        when(userServiceImple.delete(1)).thenReturn(userDtoResposta);

        ResponseEntity<String> response = userController.delete(1);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Usuario deletado com sucesso", response.getBody());
        verify(userServiceImple, times(1)).delete(1);


    }

    private void startuser() {

        user = new User();

        user.setId(1);
        user.setEmail("torrestt@gmail.com");
        user.setNome("torres");
        user.setSenha(123);

        Optional<User> optionalUser = Optional.of(user);

        userDtoResposta = new UserDtoResposta(user.getNome(), user.getEmail());
        userDto = new UserDto("torres", 123, "torresthallys@gmail.com");

    }


}