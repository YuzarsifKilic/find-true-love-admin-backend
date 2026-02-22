package com.yuzarsif.adminbackend.repository;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.Optional;

@Mapper
public interface AuthRepository {

    @Select("SELECT id, email, password, role FROM users WHERE email = #{email} AND role = 'ROLE_ADMIN'")
    Optional<AdminAuthUser> findAdminByEmail(@Param("email") String email);

    record AdminAuthUser(String id, String email, String password, String role) {
    }
}
