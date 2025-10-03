package io.github.sothnik0.alexan.repository;

import io.github.sothnik0.alexan.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository extends JpaRepository<UserModel, UUID> {
}
