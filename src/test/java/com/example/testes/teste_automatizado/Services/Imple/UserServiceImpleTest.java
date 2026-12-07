package com.example.testes.teste_automatizado.Services.Imple;

import com.example.testes.teste_automatizado.Repository.UserRepository;
import com.example.testes.teste_automatizado.domain.Dto.UserDto;
import com.example.testes.teste_automatizado.domain.Dto.UserDtoResposta;
import com.example.testes.teste_automatizado.domain.User;
import com.example.testes.teste_automatizado.exeptions.Email_already_registered;
import com.example.testes.teste_automatizado.exeptions.ObjectNotFoundExpetion;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;

@SpringBootTest
class UserServiceImpleTest {

    @InjectMocks
    private UserServiceImple userServiceImple;

    @Mock
    private UserRepository userRepository;

    private User user;
    private UserDto userDto;
    private Optional<User> userOptional;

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

        when(userRepository.findAll()).thenReturn(List.of(user));

        List<UserDtoResposta> respostas = userServiceImple.findAll();

        Assertions.assertNotNull(respostas);
        Assertions.assertEquals(1, respostas.size());
        Assertions.assertEquals("torres", respostas.get(0).getNome());
        Assertions.assertEquals("torrestt@gmail.com", respostas.get(0).getEmail());
    }

    @Test
    void create() {
        startuserdto();

        when(userRepository.save(Mockito.any(User.class))).thenReturn(user);

        UserDtoResposta resposta = userServiceImple.create(userDto);

        Assertions.assertNotNull(resposta);
        Assertions.assertEquals(UserDtoResposta.class, resposta.getClass());
        Assertions.assertEquals("torres", resposta.getNome());
        Assertions.assertEquals("torrestt@gmail.com", resposta.getEmail());
    }

    @Test
    void Useralreadyregistered() {
        startuserdto();

        when(userRepository.findByEmail(Mockito.anyString())).thenReturn(Optional.of(user));

        Exception ex = Assertions.assertThrows(Email_already_registered.class, () -> userServiceImple.create(userDto));

        Assertions.assertEquals("Email ja cadastrado", ex.getMessage());
    }

    @Test
    void Update() {

        startuserdto();

        when(userRepository.findById(1)).thenReturn(Optional.of(user));
        when(userRepository.save(Mockito.any(User.class))).thenReturn(user);

        UserDtoResposta resposta = userServiceImple.update(userDto, 1);

        Assertions.assertNotNull(resposta);
        Assertions.assertEquals(UserDtoResposta.class, resposta.getClass());
        Assertions.assertEquals("torres", resposta.getNome());
        Assertions.assertEquals("torrestt@gmail.com", resposta.getEmail());
    }

    @Test
    void testeupdatusernaoencontrado() {

        when(userRepository.findById(1)).thenReturn(Optional.empty());

        Exception ex = Assertions.assertThrows(ObjectNotFoundExpetion.class, () -> userServiceImple.update(userDto, 1));

        Assertions.assertEquals("Objeto não encontrado", ex.getMessage());
    }

    @Test
    void delete() {

        startuser();

        when(userRepository.findById(1)).thenReturn(Optional.of(user));
        userServiceImple.delete(1);
        verify(userRepository,times(1)).delete(user);


    }

    @Test
    void deletenotfound() {

        when(userRepository.findById(1)).thenThrow(new ObjectNotFoundExpetion("Objeto não encontrado"));

        try {
            userServiceImple.delete(1);

        } catch (Exception ex) {

            Assertions.assertEquals(ObjectNotFoundExpetion.class, ex.getClass());
            Assertions.assertEquals("Objeto não encontrado", ex.getMessage());


        }
    }


    private void startuser() {

        user = new User();

        user.setId(1);
        user.setEmail("torrestt@gmail.com");
        user.setNome("torres");
        user.setSenha(123);

        Optional<User> optionalUser = Optional.of(user);

    }

    private void startuserdto() {
        userDto = new UserDto("torres", 123, "torrestt@gmail.com");


    }


}