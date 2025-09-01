package com.akal.userService.services;

import com.akal.userService.entities.UserInfo;
import com.akal.userService.entities.UserInfoDto;
import com.akal.userService.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public UserInfoDto createOrUpdateUser(UserInfoDto userInfoDto){
        Function<UserInfo, UserInfo> updatingUser = user -> {
            user.setUserId(userInfoDto.getUserId());
            user.setEmail(userInfoDto.getEmail());
            user.setFirstName(userInfoDto.getFirstName());
            user.setLastName(userInfoDto.getLastName());
            user.setPhoneNumber(userInfoDto.getPhoneNumber());
            user.setProfilePic(userInfoDto.getProfilePic());
            return userRepository.save(userInfoDto.convertToUserInfo());
        };

        Supplier<UserInfo> createUser = () -> {
            return userRepository.save(userInfoDto.convertToUserInfo());
        };

        UserInfo userInfo = userRepository.findByUserId(userInfoDto.getUserId())
                .map(updatingUser)
                .orElseGet(createUser);
        return new UserInfoDto(userInfo.getUserId(), userInfo.getFirstName(), userInfo.getLastName(), userInfo.getPhoneNumber(), userInfo.getEmail(), userInfo.getProfilePic());
    }

    public UserInfoDto getUser(String userId) throws Exception{
        Optional<UserInfo> userInfoOptional = userRepository.findByUserId(userId);
        if(userInfoOptional.isEmpty()){
            throw new Exception("User Not Found");
        }
        UserInfo userInfo = userInfoOptional.get();
        return new UserInfoDto(userInfo.getUserId(), userInfo.getFirstName(), userInfo.getLastName(), userInfo.getPhoneNumber(), userInfo.getEmail(), userInfo.getProfilePic());

    }

    public List<UserInfoDto> getAllUser(){
        return userRepository.findAll().stream().map(this::convertToUserInfoDto).toList();
    }

    private UserInfoDto convertToUserInfoDto(UserInfo userInfo){
        return UserInfoDto.builder()
                .userId(userInfo.getUserId())
                .email(userInfo.getEmail())
                .firstName(userInfo.getFirstName())
                .lastName(userInfo.getLastName())
                .phoneNumber(userInfo.getPhoneNumber())
                .profilePic(userInfo.getProfilePic())
                .build();
    }
}
