package com.example.testes.teste_automatizado.resources;


import
        com.example.testes.teste_automatizado.Services.Imple.UserServiceImple;
import com.example.testes.teste_automatizado.domain.Dto.UserDto;
import com.example.testes.teste_automatizado.domain.Dto.UserDtoResposta;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/users")
public class UserResouces {

    @Autowired
    private UserServiceImple userService;

    @GetMapping(value = "/{id}")
    public ResponseEntity<UserDtoResposta> findById(@PathVariable Integer id ) {

        return ResponseEntity.ok().body(userService.findById(id));
    }
    @GetMapping
    public ResponseEntity<List<UserDtoResposta>> findAll()  {
        return ResponseEntity.ok().body(userService.findAll());
    }

    @PostMapping
    public ResponseEntity<UserDtoResposta> save(@RequestBody UserDto userDto) {
        return ResponseEntity.status(201).body(userService.create(userDto));
    }
    @PutMapping(value = "/{id}")
    public ResponseEntity<String> update(@PathVariable Integer id, @RequestBody UserDto userDto) {

        userService.update(userDto, id);

        return ResponseEntity.status(200).body("Usuario atualizado com sucesso");
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<String> delete(@PathVariable Integer id) {
        userService.delete(id);
        return ResponseEntity.status(200).body("Usuario deletado com sucesso");
    }





}
