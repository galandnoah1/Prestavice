package com.galandnoah.prestavice.auth.repository;

import com.galandnoah.prestavice.auth.entity.Role;
import com.galandnoah.prestavice.auth.entity.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Integer> {
    Optional<Role> findByName(UserRole name);
}
