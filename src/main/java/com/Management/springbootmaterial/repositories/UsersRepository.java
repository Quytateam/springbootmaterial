package com.Management.springbootmaterial.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Management.springbootmaterial.entities.Users;

public interface UsersRepository extends JpaRepository<Users, Long> {

    Optional<Users> findByUsername(String username);

    Optional<Users> findByEmail(String email);

    Boolean existsByUsername(String username);

    Boolean existsByEmail(String email);
}
