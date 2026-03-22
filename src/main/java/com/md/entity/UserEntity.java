package com.md.entity;

import lombok.Builder;
import lombok.Data;
import lombok.Generated;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Document(collection = "users")
@Builder
@Data
public class UserEntity {
    @Id
    private String id;
    private String userId;
    private String firstName;
    private String lastName;
    private String email;
    private List<Address> addresses;
    private Long phoneNumber;
    private String password;
}
