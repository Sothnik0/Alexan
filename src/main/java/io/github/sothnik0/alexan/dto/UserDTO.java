package io.github.sothnik0.alexan.dto;

import io.github.sothnik0.alexan.enums.UserGender;
import io.github.sothnik0.alexan.enums.UserRole;
import io.github.sothnik0.alexan.model.UserModel;

import java.util.UUID;

public record UserDTO(UUID userId, String userName, String userEmail, UserGender userGender, UserRole userRole){
    public UserDTO(UserModel userDto){
        this(userDto.get_userId(), userDto.get_userName(), userDto.get_userEmail(), userDto.get_userGender(), userDto.get_userRole());
    }
}
