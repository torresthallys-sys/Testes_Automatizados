package com.example.testes.teste_automatizado.resources;


import com.example.testes.teste_automatizado.Services.Imple.UserServiceImple;
import com.example.testes.teste_automatizado.domain.Dto.UserDtoResposta;
import com.example.testes.teste_automatizado.domain.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/users")
public class UserResouces {

    @Autowired
    private UserServiceImple userService;

    @GetMapping(value = "/{id}")
    public ResponseEntity<UserDtoResposta> findById(@PathVariable Integer id ) {

        return ResponseEntity.ok().body(userService.findById(id));
    }

}
