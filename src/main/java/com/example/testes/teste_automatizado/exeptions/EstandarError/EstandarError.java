package com.example.testes.teste_automatizado.exeptions.EstandarError;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
@AllArgsConstructor
@Getter
@Setter

public class EstandarError {

    private LocalDate timetamp;
    private Integer status;
    private String error;
    private String path;



}
