package com.Management.springbootmaterial.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Management.springbootmaterial.entities.ERole;
import com.Management.springbootmaterial.entities.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByName(ERole name);
}
