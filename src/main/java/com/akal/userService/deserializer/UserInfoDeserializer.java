package com.akal.userService.deserializer;

import com.akal.userService.entities.UserInfoDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.common.header.Headers;
import org.apache.kafka.common.serialization.Deserializer;

import java.nio.ByteBuffer;
import java.util.Map;

public class UserInfoDeserializer implements Deserializer<UserInfoDto> {
    @Override
    public void configure(Map<String, ?> configs, boolean isKey) {
        Deserializer.super.configure(configs, isKey);
    }

    @Override
    public UserInfoDto deserialize(String key, byte[] bytes) {
        ObjectMapper objectMapper = new ObjectMapper();
        UserInfoDto userInfoDto = null;
        try{
            String rawJson = new String(bytes, java.nio.charset.StandardCharsets.UTF_8);
            System.out.println("Raw message received: " + rawJson);
            userInfoDto = objectMapper.readValue(bytes, UserInfoDto.class);
        }catch (Exception ex){
            System.out.println("Cannot deserialize!");
        }
        return userInfoDto;
    }

    @Override
    public void close() {
        Deserializer.super.close();
    }
}
