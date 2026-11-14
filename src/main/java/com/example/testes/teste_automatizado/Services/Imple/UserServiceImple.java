package com.example.testes.teste_automatizado.Services.Imple;

import com.example.testes.teste_automatizado.Repository.UserRepository;
import com.example.testes.teste_automatizado.Services.UserService;
import com.example.testes.teste_automatizado.domain.Dto.UserDto;
import com.example.testes.teste_automatizado.domain.Dto.UserDtoResposta;
import com.example.testes.teste_automatizado.domain.User;
import com.example.testes.teste_automatizado.exeptions.Email_already_registered;
import com.example.testes.teste_automatizado.exeptions.ObjectNotFoundExpetion;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
public class UserServiceImple implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ModelMapper mapper;

    @Override
    public UserDtoResposta findById(Integer id) {
        Optional<User> user = userRepository.findById(id);
        return  user.map(u -> new UserDtoResposta(u.getNome(), u.getEmail()))
                    .orElseThrow(() -> new ObjectNotFoundExpetion("Objeto não encontrado"));
    }

    @Override
    public List<UserDtoResposta> findAll() {
        return userRepository.findAll().stream()
                .map(u -> new UserDtoResposta(u.getNome(), u.getEmail()))
                .collect(Collectors.toList());
    }

    @Override
    public UserDtoResposta create (UserDto userDto) {
       Optional<User> user = userRepository.findByEmail(userDto.email());

        if (user.isPresent()) {
            throw new Email_already_registered("Email já cadastrado");
        }

        User usuario = new User();
        usuario.setNome(userDto.nome());
        usuario.setEmail(userDto.email());
        usuario.setSenha(userDto.senha());

        userRepository.save(usuario);

        return new UserDtoResposta(userDto.nome(), userDto.email());
    }

    public UserDtoResposta update (UserDto userDto, Integer id) {

        User user = userRepository.findById(id).orElseThrow(() -> new ObjectNotFoundExpetion("Objeto não encontrado"));
        user.setNome(userDto.nome());
        user.setEmail(userDto.email());
        user.setSenha(userDto.senha());

        userRepository.save(user);

        return new UserDtoResposta(user.getNome(), user.getEmail());
    }
    public UserDtoResposta delete(Integer id) {

        User user = userRepository.findById(id).orElseThrow(() -> new ObjectNotFoundExpetion("Objeto não encontrado"));
        userRepository.delete(user);
        return new UserDtoResposta(user.getNome(), user.getEmail());
    }

}
