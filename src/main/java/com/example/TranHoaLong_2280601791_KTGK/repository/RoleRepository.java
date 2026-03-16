package com.example.TranHoaLong_2280601791_KTGK.repository;

import com.example.TranHoaLong_2280601791_KTGK.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Integer> {

    Role findByName(String name);

}