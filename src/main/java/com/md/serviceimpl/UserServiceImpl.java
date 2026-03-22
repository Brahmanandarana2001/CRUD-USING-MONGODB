package com.md.serviceimpl;

import com.md.dto.UserDto;
import com.md.entity.Address;
import com.md.entity.UserEntity;
import com.md.repository.AddressRepository;
import com.md.repository.UserRepository;
import com.md.service.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ModelMapper mapper;
    @Autowired
    private AddressRepository addressRepository;

    public UserDto createUser(UserDto userDto) {
        // Generate a unique ID for the user
        userDto.setUserId(UUID.randomUUID().toString());
       List<Address> savedAddress = userDto.getAddresses()
                .stream()
                .map(address -> {
                    address.setId(UUID.randomUUID().toString());
                    return address;
                })
                .toList();




        // Convert UserDto to UserEntity
        UserEntity userEntity = UserEntity.builder()
                .userId(userDto.getUserId()) // Generate a unique ID
                .firstName(userDto.getFirstName())
                .lastName(userDto.getLastName())
                .email(userDto.getEmail())
                .addresses(savedAddress)
                .phoneNumber(userDto.getPhoneNumber())
                .password(userDto.getPassword())
                .build();

        // Save the user entity to the database
        UserEntity savedUser = userRepository.save(userEntity);

        System.out.println("Saved User: 1111111111111111 " + savedUser);

        // Convert the saved UserEntity back to UserDto and return
        return mapper.map(savedUser, UserDto.class);
    }

    @Override
    public UserDto getUserById(String id) {
        UserEntity user=userRepository.findById(id)
                .orElseThrow(()->new RuntimeException("User not found with userId: "+id));

        return mapper.map(user,UserDto.class);
    }

    @Override
    public UserDto updateUser(String id, UserDto userDto) {
        UserEntity user=userRepository.findById(id)
                .orElseThrow(()->new RuntimeException("User is Not found with userId: "+id));
        user.setAddresses(userDto.getAddresses());
        user.setEmail(userDto.getEmail());
        user.setFirstName(userDto.getFirstName());
        user.setLastName(userDto.getLastName());
        user.setPhoneNumber(userDto.getPhoneNumber());
        user.setPassword(userDto.getPassword());
        UserEntity updatedUser = userRepository.save(user);

        return mapper.map(updatedUser,UserDto.class);
    }

    @Override
    public String deleteUser(String id) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(()->new RuntimeException("User is Not found with userId: "+id));
        userRepository.delete(user);
        return "User Deleted Successfully with userId: "+id;
    }

    @Override
    public List<UserDto> getAllUsers() {
        List<UserEntity> userList = userRepository.findAll();

        return userList.stream()
                .map(user->mapper.map(user,UserDto.class))
                .toList();
    }


}
