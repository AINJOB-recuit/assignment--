package com.example.approval.dto;

import com.example.approval.domain.ActionType;

public class StatusRequest {

    private ActionType action;
    private Long employeeId;
    private Long version;

    public StatusRequest() {
    }

    public StatusRequest(ActionType action, Long employeeId, Long version) {
        this.action = action;
        this.employeeId = employeeId;
        this.version = version;
    }

    public ActionType getAction() {
        return action;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public Long getVersion() {
        return version;
    }
}
