package com.example.testes.teste_automatizado.exeptions;

public class Email_already_registered extends RuntimeException{

    public Email_already_registered(String message) {
        super(message);
    }
}
