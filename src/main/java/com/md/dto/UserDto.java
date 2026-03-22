package com.md.dto;

import com.md.entity.Address;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class UserDto {

    private String id;
    private String userId;
    private String firstName;
    private String lastName;
    private String email;
    private List<Address> addresses;
    private Long phoneNumber;
    private String password;
}
