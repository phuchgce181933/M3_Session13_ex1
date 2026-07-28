package com.example.ss13_demo.repository;

import com.example.ss13_demo.models.constants.RoleName;
import com.example.ss13_demo.models.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IRoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(RoleName name);
}
