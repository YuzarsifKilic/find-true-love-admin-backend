package com.yuzarsif.adminbackend.repository;

import com.yuzarsif.adminbackend.dto.AdminReportDto;
import com.yuzarsif.adminbackend.dto.AdminStatsDto;
import com.yuzarsif.adminbackend.dto.AdminUserDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface AdminRepository {

    List<AdminUserDto> findAllUsers(@Param("limit") int limit, @Param("offset") int offset);

    long countAllUsers();

    void banUser(@Param("userId") String userId, @Param("banned") boolean banned);

    List<AdminReportDto> findAllReports(@Param("limit") int limit, @Param("offset") int offset);

    long countAllReports();

    void solveReport(@Param("reportId") String reportId);

    AdminStatsDto getStats();

    List<AdminUserDto> findPremiumUsers(@Param("limit") int limit, @Param("offset") int offset);

    long countPremiumUsers();
}
