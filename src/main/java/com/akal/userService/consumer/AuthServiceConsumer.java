package com.akal.userService.consumer;

import com.akal.userService.entities.UserInfo;
import com.akal.userService.entities.UserInfoDto;
import com.akal.userService.repository.UserRepository;
import com.akal.userService.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceConsumer {

    @Autowired
    UserService userService;

    @KafkaListener(topics="${spring.kafka.topic.name}", groupId = "${spring.kafka.consumer.group-id}")
    public void listen(UserInfoDto eventData){
        try{
            userService.createOrUpdateUser(eventData);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
