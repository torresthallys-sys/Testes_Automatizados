package com.example.testes.teste_automatizado.Services;

import com.example.testes.teste_automatizado.domain.Dto.UserDto;
import com.example.testes.teste_automatizado.domain.Dto.UserDtoResposta;

import java.util.List;

public interface UserService {

    UserDtoResposta findById(Integer id);
    List<UserDtoResposta> findAll();
    UserDtoResposta create(UserDto userDto);
    UserDtoResposta update(UserDto userDto, Integer id);
    UserDtoResposta delete(Integer id);


}
