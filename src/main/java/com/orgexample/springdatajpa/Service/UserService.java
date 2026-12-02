package com.orgexample.springdatajpa.Service;

import com.orgexample.springdatajpa.Dto.CreateUserDto;
import com.orgexample.springdatajpa.Dto.UpdateUserDto;
import com.orgexample.springdatajpa.Dto.UserDto;
import com.orgexample.springdatajpa.Enitites.User;
import com.orgexample.springdatajpa.Respository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;


    public UserDto createUser(CreateUserDto createUserDto) {
        User user = new User();
        user.setName(createUserDto.getName());
        user.setEmail(createUserDto.getEmail());

        User savedUser = userRepository.save(user);

        return new UserDto(savedUser.getId(), savedUser.getName(), savedUser.getEmail());
    }


    public List<UserDto> getAllUsers() {
        List<User> users = userRepository.findAll();

        return users.stream()
                .map(user -> new UserDto(user.getId(), user.getName(), user.getEmail()))
                .collect(Collectors.toList());
    }


    public UserDto getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        return new UserDto(user.getId(), user.getName(), user.getEmail());
    }

    public UserDto updateUser(Long id, UpdateUserDto updateUserDto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        user.setName(updateUserDto.getName());
        user.setEmail(updateUserDto.getEmail());

        User updatedUser = userRepository.save(user);

        return new UserDto(updatedUser.getId(), updatedUser.getName(), updatedUser.getEmail());
    }


    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User not found with id: " + id);
        }
        userRepository.deleteById(id);
    }
}