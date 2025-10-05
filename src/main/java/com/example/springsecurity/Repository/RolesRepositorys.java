package com.example.springsecurity.Repository;


import com.example.springsecurity.Entity.Roles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface RolesRepositorys extends JpaRepository<Roles,Long> {
    Optional<Roles> findByName(String values);
}
