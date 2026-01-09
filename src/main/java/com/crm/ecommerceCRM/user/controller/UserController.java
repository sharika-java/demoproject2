//package com.crm.ecommerceCRM.user.controller;
//
//import com.crm.ecommerceCRM.user.DTO.UserRequestDTO;
//import com.crm.ecommerceCRM.user.entity.UserEntity;
//import com.crm.ecommerceCRM.user.service.UserService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//public class UserController {
//    @Autowired
//    private UserService userService;
//    @PostMapping("/userCreation")
//    public ResponseEntity<UserEntity>createUser (@RequestBody UserRequestDTO userRequestDTO){
//        UserEntity user = userService.createUser(userRequestDTO);
//        return ResponseEntity.status(HttpStatus.CREATED).body(user);
//
//    }
//
//}
