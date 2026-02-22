package com.yuzarsif.adminbackend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdminReportDto {
    private String id;
    private String reportedByUserId;
    private String reportedByUserName;
    private String reportedUserId;
    private String reportedUserName;
    private String reportType;
    private Boolean isSolved;
    private LocalDateTime createdDate;
}
