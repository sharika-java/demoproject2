//package com.crm.ecommerceCRM.user.entity;
//
//import jakarta.persistence.*;
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//import java.time.LocalDate;
//
//@Entity
//@Data
//@AllArgsConstructor
//@NoArgsConstructor
//public class UserEntity {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private long id;
//    private String userName;
//    private String password;
//    @Column( unique = true)
//    private String userEmail;
//    private LocalDate createdAt;
//    private String status;
//}
