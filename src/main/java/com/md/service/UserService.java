package com.md.service;

import com.md.dto.UserDto;

import java.util.List;

public interface UserService {
    public UserDto createUser(UserDto userDto);
    public UserDto getUserById(String id);
    public UserDto updateUser(String id, UserDto userDto);
    public String deleteUser(String id);
    public List<UserDto> getAllUsers();
}
