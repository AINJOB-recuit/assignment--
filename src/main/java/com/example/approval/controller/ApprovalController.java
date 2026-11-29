package com.example.approval.controller;

import com.example.approval.dto.DocumentResponse;
import com.example.approval.dto.HistoryResponse;
import com.example.approval.dto.StatusRequest;
import com.example.approval.service.ApprovalService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/approvals")
public class ApprovalController {

    private final ApprovalService approvalService;

    public ApprovalController(ApprovalService approvalService) {
        this.approvalService = approvalService;
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<DocumentResponse> changeStatus(@PathVariable Long id, @RequestBody StatusRequest request) {
        return ResponseEntity.ok(approvalService.changeStatus(id, request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DocumentResponse> getDocument(@PathVariable Long id) {
        return ResponseEntity.ok(approvalService.getDocument(id));
    }

    @GetMapping("/{id}/histories")
    public ResponseEntity<List<HistoryResponse>> getHistories(@PathVariable Long id) {
        return ResponseEntity.ok(approvalService.getHistories(id));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleNotFound(IllegalArgumentException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<String> handleState(IllegalStateException e) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
    }
}
