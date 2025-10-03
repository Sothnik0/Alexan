package io.github.sothnik0.alexan.model;

import io.github.sothnik0.alexan.enums.UserGender;
import io.github.sothnik0.alexan.enums.UserRole;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserModel {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID _userId;
    private String _userName;
    private String _userEmail;
    private String _userPassword;
    private UserGender _userGender;
    private UserRole _userRole;
}
