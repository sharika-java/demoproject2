//package com.crm.ecommerceCRM.user.service;
//
//import com.crm.ecommerceCRM.user.DTO.UserRequestDTO;
//import com.crm.ecommerceCRM.user.entity.UserEntity;
//import com.crm.ecommerceCRM.user.repository.UserRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.Date;
//
//@Service
//public class UserService {
//    @Autowired
//    private UserRepository userRepo;
//    public UserEntity createUser(UserRequestDTO userDto){
//      UserEntity user = new UserEntity();
//      user.setUserEmail(userDto.userEmail);
//      user.setUserName(userDto.userName);
//      user.setPassword(userDto.password);
//      user.setStatus("Active");
//      return userRepo.save(user);
//
//    }
//
//}
