package com.example.approval.dto;

import com.example.approval.domain.ApprovalDocument;
import com.example.approval.domain.ApprovalLine;

public class DocumentResponse {

    private Long id;
    private String title;
    private String status;
    private int currentStep;
    private String currentStepStatus;
    private String currentApprover;
    private Long version;

    public DocumentResponse(ApprovalDocument document, ApprovalLine line) {
        this.id = document.getId();
        this.title = document.getTitle();
        this.status = document.getStatus().name();
        this.currentStep = document.getCurrentStep();
        this.currentStepStatus = line.getStatus().name();
        this.currentApprover = line.getApproverName();
        this.version = document.getVersion();
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getStatus() {
        return status;
    }

    public int getCurrentStep() {
        return currentStep;
    }

    public String getCurrentStepStatus() {
        return currentStepStatus;
    }

    public String getCurrentApprover() {
        return currentApprover;
    }

    public Long getVersion() {
        return version;
    }
}
