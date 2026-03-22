package com.md.controller;

import com.md.dto.UserDto;
import com.md.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/create")
    public ResponseEntity<UserDto> userProfile(@RequestBody UserDto userDto){
        UserDto createdUser=userService.createUser(userDto);
        return ResponseEntity.ok(createdUser);
    }

    @GetMapping
    public ResponseEntity<UserDto> getUserById( @RequestParam String id){
        UserDto userDto = userService.getUserById(id);
        return new ResponseEntity<>(userDto, HttpStatus.OK);
        //return ResponseEntity.ok(userDto);
    }
    @DeleteMapping
    public ResponseEntity<String> deleteUserByuserId(@RequestParam String id){
        String deleteMessage = userService.deleteUser(id);
        return new ResponseEntity(deleteMessage, HttpStatus.OK);
    }
    @PutMapping
    public ResponseEntity<UserDto> updateUserById(@RequestParam String id, @RequestBody UserDto userDto){
        UserDto updatedUser = userService.updateUser(id, userDto);
        return new ResponseEntity<>(updatedUser, HttpStatus.OK);
    }
    @GetMapping("/hello")
    //@PreAuthorize("hasAnyRole('USER','ADMIN')")
    public ResponseEntity<String> helloMsg(){
        return new ResponseEntity<>("Hello world",HttpStatus.OK);
    }
}
