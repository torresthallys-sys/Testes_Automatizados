package com.example.testes.teste_automatizado.GlobalExpetionRandler;

import com.example.testes.teste_automatizado.exeptions.Email_already_registered;
import com.example.testes.teste_automatizado.exeptions.EstandarError.EstandarError;
import com.example.testes.teste_automatizado.exeptions.ObjectNotFoundExpetion;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDate;

@ControllerAdvice
public class GlobalExpetionHandler {

    @ExceptionHandler(ObjectNotFoundExpetion.class)
    public ResponseEntity<EstandarError>ObjectNotFound (ObjectNotFoundExpetion ex, HttpServletRequest request) {

    EstandarError error = new EstandarError(LocalDate.now(), HttpStatus.NOT_FOUND.value(), ex.getMessage(), request.getRequestURI());

    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);

    }
    @ExceptionHandler(Email_already_registered.class)
    public ResponseEntity<EstandarError> emailAlreadyRegistered (Email_already_registered ex, HttpServletRequest request) {

    EstandarError error = new EstandarError(LocalDate.now(), HttpStatus.CONFLICT.value(), ex.getMessage(), request.getRequestURI());

    return ResponseEntity.status(HttpStatus.CONFLICT).body(error);

    }





}
