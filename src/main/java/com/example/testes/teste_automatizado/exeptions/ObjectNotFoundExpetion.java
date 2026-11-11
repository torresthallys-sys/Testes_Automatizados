package com.example.testes.teste_automatizado.exeptions;

public class ObjectNotFoundExpetion extends RuntimeException {

    public ObjectNotFoundExpetion(String message) {
        super(message);
    }
}
