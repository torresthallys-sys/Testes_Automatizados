package com.example.testes.teste_automatizado.Services.Imple;

import com.example.testes.teste_automatizado.Repository.UserRepository;
import com.example.testes.teste_automatizado.domain.Dto.UserDtoResposta;
import com.example.testes.teste_automatizado.domain.User;
import com.example.testes.teste_automatizado.exeptions.ObjectNotFoundExpetion;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

import static org.mockito.Mockito.when;

@SpringBootTest
class UserServiceImpleTest {

    @InjectMocks
    private UserServiceImple userServiceImple;

    @Mock
    private UserRepository userRepository;

    private User user;
    private Optional<User> optionalUser ;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        startuser();

    }

    @Test
    void findById() {

        when(userRepository.findById(Mockito.anyInt())).thenReturn(Optional.of(user));

        UserDtoResposta resposta = userServiceImple.findById(1);

        Assertions.assertNotNull(resposta);
        Assertions.assertEquals("torres", resposta.getNome());
        Assertions.assertEquals("torrestt@gmail.com", resposta.getEmail());
    }

    @Test
    void Usernotfound() {

        when(userRepository.findById(Mockito.anyInt())).thenThrow(new ObjectNotFoundExpetion("Objeto não encontrado"));

        try {
            userServiceImple.findById(1);

        } catch (Exception ex) {

            Assertions.assertEquals(ObjectNotFoundExpetion.class, ex.getClass());
            Assertions.assertEquals("Objeto não encontrado", ex.getMessage());
        }



    }



    @Test
    void findAll() {
    }

    @Test
    void create() {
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

         optionalUser = Optional.of(user);


    }


}