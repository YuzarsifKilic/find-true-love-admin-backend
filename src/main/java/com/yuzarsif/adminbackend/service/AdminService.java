package com.yuzarsif.adminbackend.service;

import com.yuzarsif.adminbackend.dto.AdminReportDto;
import com.yuzarsif.adminbackend.dto.AdminStatsDto;
import com.yuzarsif.adminbackend.dto.AdminUserDto;
import com.yuzarsif.adminbackend.repository.AdminRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class AdminService {

    private final AdminRepository adminRepository;

    public List<AdminUserDto> getAllUsers(int page, int size) {
        return adminRepository.findAllUsers(size, page * size);
    }

    public long getUserCount() {
        return adminRepository.countAllUsers();
    }

    public void banUser(String userId) {
        log.info("Banning user: {}", userId);
        adminRepository.banUser(userId, true);
    }

    public void unbanUser(String userId) {
        log.info("Unbanning user: {}", userId);
        adminRepository.banUser(userId, false);
    }

    public List<AdminReportDto> getAllReports(int page, int size) {
        return adminRepository.findAllReports(size, page * size);
    }

    public long getReportCount() {
        return adminRepository.countAllReports();
    }

    public void solveReport(String reportId) {
        adminRepository.solveReport(reportId);
    }

    public AdminStatsDto getStats() {
        return adminRepository.getStats();
    }

    public List<AdminUserDto> getPremiumUsers(int page, int size) {
        return adminRepository.findPremiumUsers(size, page * size);
    }

    public long getPremiumUserCount() {
        return adminRepository.countPremiumUsers();
    }
}
