package com.example.testes.teste_automatizado.GlobalExpetionRandler;

import com.example.testes.teste_automatizado.exeptions.Email_already_registered;
import com.example.testes.teste_automatizado.exeptions.EstandarError.EstandarError;
import com.example.testes.teste_automatizado.exeptions.ObjectNotFoundExpetion;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockHttpServletRequest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class GlobalExpetionHandlerTest {

    @InjectMocks
    private GlobalExpetionHandler globalExpetionHandler;


    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    void objectNotFound() {

        ResponseEntity<EstandarError> response = globalExpetionHandler.ObjectNotFound(new ObjectNotFoundExpetion
                ("Objeto não encontrado"), new MockHttpServletRequest());
        assertNotNull(response);
        assertNotNull(response.getBody());

        assertEquals(404, response.getBody().getStatus());
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());

        assertEquals(EstandarError.class, response.getBody().getClass());
        assertEquals("Objeto não encontrado", response.getBody().getError());
    }

    @Test
    void emailAlreadyRegistered() {

        ResponseEntity<EstandarError> response = globalExpetionHandler.emailAlreadyRegistered(new Email_already_registered
                ("Email já registrado"), new MockHttpServletRequest());
        assertNotNull(response);
        assertNotNull(response.getBody());

        assertEquals(409, response.getBody().getStatus());
        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());

        assertEquals(EstandarError.class, response.getBody().getClass());
        assertEquals("Email já registrado", response.getBody().getError());


    }
}