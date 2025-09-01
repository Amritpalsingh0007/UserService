package com.akal.userService.controller;

import com.akal.userService.entities.UserInfoDto;
import com.akal.userService.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user/v1")
public class UserController {
    @Autowired
    private UserService userService;
    @PostMapping("/createUpdate")
    public ResponseEntity<UserInfoDto> createOrUpdate(@RequestBody UserInfoDto userInfoDto){
        try{
            UserInfoDto user = userService.createOrUpdateUser(userInfoDto);
            return new ResponseEntity<UserInfoDto>(user, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<UserInfoDto>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("getUser/{userId}")
    public ResponseEntity<UserInfoDto> getUser(@PathVariable String userId){
        try{
            UserInfoDto user = userService.getUser(userId);
            return new ResponseEntity<>(user, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("getUser")
    public ResponseEntity<List<UserInfoDto>> getUser(){
        try{
            List<UserInfoDto> userInfoDtoList = userService.getAllUser();
            return new ResponseEntity<>(userInfoDtoList, HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
