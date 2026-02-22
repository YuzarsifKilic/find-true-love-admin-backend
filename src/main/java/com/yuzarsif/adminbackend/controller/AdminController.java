package com.yuzarsif.adminbackend.controller;

import com.yuzarsif.adminbackend.dto.AdminReportDto;
import com.yuzarsif.adminbackend.dto.AdminStatsDto;
import com.yuzarsif.adminbackend.dto.AdminUserDto;
import com.yuzarsif.adminbackend.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/stats")
    public ResponseEntity<AdminStatsDto> getStats() {
        return ResponseEntity.ok(adminService.getStats());
    }

    @GetMapping("/users")
    public ResponseEntity<Map<String, Object>> getUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        List<AdminUserDto> users = adminService.getAllUsers(page, size);
        Map<String, Object> res = new HashMap<>();
        res.put("users", users);
        res.put("total", adminService.getUserCount());
        res.put("page", page);
        res.put("size", size);
        return ResponseEntity.ok(res);
    }

    @PutMapping("/users/{userId}/ban")
    public ResponseEntity<String> banUser(@PathVariable String userId) {
        adminService.banUser(userId);
        return ResponseEntity.ok("User banned");
    }

    @PutMapping("/users/{userId}/unban")
    public ResponseEntity<String> unbanUser(@PathVariable String userId) {
        adminService.unbanUser(userId);
        return ResponseEntity.ok("User unbanned");
    }

    @GetMapping("/reports")
    public ResponseEntity<Map<String, Object>> getReports(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        List<AdminReportDto> reports = adminService.getAllReports(page, size);
        Map<String, Object> res = new HashMap<>();
        res.put("reports", reports);
        res.put("total", adminService.getReportCount());
        res.put("page", page);
        res.put("size", size);
        return ResponseEntity.ok(res);
    }

    @PutMapping("/reports/{reportId}/solve")
    public ResponseEntity<String> solveReport(@PathVariable String reportId) {
        adminService.solveReport(reportId);
        return ResponseEntity.ok("Report marked as solved");
    }

    @GetMapping("/memberships")
    public ResponseEntity<Map<String, Object>> getMemberships(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        List<AdminUserDto> users = adminService.getPremiumUsers(page, size);
        Map<String, Object> res = new HashMap<>();
        res.put("users", users);
        res.put("total", adminService.getPremiumUserCount());
        res.put("page", page);
        res.put("size", size);
        return ResponseEntity.ok(res);
    }
}
