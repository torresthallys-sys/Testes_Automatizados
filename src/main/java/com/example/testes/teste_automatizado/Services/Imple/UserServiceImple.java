package com.example.testes.teste_automatizado.Services.Imple;

import com.example.testes.teste_automatizado.Repository.UserRepository;
import com.example.testes.teste_automatizado.Services.UserService;
import com.example.testes.teste_automatizado.domain.Dto.UserDtoResposta;
import com.example.testes.teste_automatizado.domain.User;
import com.example.testes.teste_automatizado.exeptions.ObjectNotFoundExpetion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImple implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDtoResposta findById(Integer id) {
        Optional<User> user = userRepository.findById(id);
        return  user.map(u -> new UserDtoResposta(u.getNome(), u.getEmail()))
                    .orElseThrow(() -> new ObjectNotFoundExpetion("Objeto não encontrado"));
    }
}
