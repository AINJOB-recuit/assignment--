package com.example.approval.domain;

import java.time.LocalDateTime;

public class ApprovalHistory {

    private Long id;
    private Long documentId;
    private Long employeeId;
    private String employeeName;
    private int stepOrder;
    private ActionType action;
    private LocalDateTime createdAt;

    public ApprovalHistory() {
    }

    public ApprovalHistory(Long documentId, Long employeeId, int stepOrder, ActionType action) {
        this.documentId = documentId;
        this.employeeId = employeeId;
        this.stepOrder = stepOrder;
        this.action = action;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getDocumentId() {
        return documentId;
    }

    public void setDocumentId(Long documentId) {
        this.documentId = documentId;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public int getStepOrder() {
        return stepOrder;
    }

    public void setStepOrder(int stepOrder) {
        this.stepOrder = stepOrder;
    }

    public ActionType getAction() {
        return action;
    }

    public void setAction(ActionType action) {
        this.action = action;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
