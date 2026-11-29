package com.example.approval.dto;

import com.example.approval.domain.ApprovalHistory;

import java.time.LocalDateTime;

public class HistoryResponse {

    private String employeeName;
    private int stepOrder;
    private String action;
    private LocalDateTime createdAt;

    public HistoryResponse(ApprovalHistory history) {
        this.employeeName = history.getEmployeeName();
        this.stepOrder = history.getStepOrder();
        this.action = history.getAction().name();
        this.createdAt = history.getCreatedAt();
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public int getStepOrder() {
        return stepOrder;
    }

    public String getAction() {
        return action;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
