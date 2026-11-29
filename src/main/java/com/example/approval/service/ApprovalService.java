package com.example.approval.service;

import com.example.approval.domain.ActionType;
import com.example.approval.domain.ApprovalDocument;
import com.example.approval.domain.ApprovalHistory;
import com.example.approval.domain.ApprovalLine;
import com.example.approval.domain.DocumentStatus;
import com.example.approval.domain.Employee;
import com.example.approval.domain.LineStatus;
import com.example.approval.dto.DocumentResponse;
import com.example.approval.dto.HistoryResponse;
import com.example.approval.dto.StatusRequest;
import com.example.approval.mapper.ApprovalMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class ApprovalService {

    private final ApprovalMapper approvalMapper;

    public ApprovalService(ApprovalMapper approvalMapper) {
        this.approvalMapper = approvalMapper;
    }

    @Transactional
    public DocumentResponse changeStatus(Long id, StatusRequest request) {
        ApprovalDocument document = approvalMapper.findDocumentById(id);
        if (document == null) {
            throw new IllegalArgumentException("문서가 없습니다.");
        }

        if (!document.getVersion().equals(request.getVersion())) {
            throw new IllegalStateException("이미 처리된 문서입니다.");
        }

        Employee employee = approvalMapper.findEmployeeById(request.getEmployeeId());
        if (employee == null) {
            throw new IllegalArgumentException("사원이 없습니다.");
        }

        ApprovalLine line = approvalMapper.findLine(id, document.getCurrentStep());
        int step = document.getCurrentStep();
        ActionType action = request.getAction();
        boolean lineChanged = false;

        if (action == ActionType.WITHDRAW) {
            if (!document.getDrafterId().equals(employee.getId())) {
                throw new IllegalStateException("기안자만 회수할 수 있습니다.");
            }
            if (document.getStatus() != DocumentStatus.IN_PROGRESS && document.getStatus() != DocumentStatus.ON_HOLD) {
                throw new IllegalStateException("회수할 수 없는 상태입니다.");
            }
            document.setStatus(DocumentStatus.WITHDRAWN);
        } else {
            if (!line.getApproverId().equals(employee.getId())) {
                throw new IllegalStateException("결재 권한이 없습니다.");
            }

            if (action == ActionType.RESUME) {
                if (document.getStatus() != DocumentStatus.ON_HOLD) {
                    throw new IllegalStateException("보류 상태가 아닙니다.");
                }
                line.setStatus(LineStatus.WAITING);
                line.setProcessedAt(null);
                document.setStatus(DocumentStatus.IN_PROGRESS);
            } else {
                if (document.getStatus() != DocumentStatus.IN_PROGRESS) {
                    throw new IllegalStateException("진행중인 문서가 아닙니다.");
                }
                line.setProcessedAt(LocalDateTime.now());

                if (action == ActionType.APPROVE) {
                    line.setStatus(LineStatus.APPROVED);
                    int total = approvalMapper.countLines(id);
                    if (document.getCurrentStep() == total) {
                        document.setStatus(DocumentStatus.APPROVED);
                    } else {
                        document.setCurrentStep(document.getCurrentStep() + 1);
                    }
                } else if (action == ActionType.REJECT) {
                    line.setStatus(LineStatus.REJECTED);
                    document.setStatus(DocumentStatus.REJECTED);
                } else if (action == ActionType.HOLD) {
                    line.setStatus(LineStatus.HOLD);
                    document.setStatus(DocumentStatus.ON_HOLD);
                }
            }
            lineChanged = true;
        }

        int updated = approvalMapper.updateDocument(document);
        if (updated == 0) {
            throw new IllegalStateException("다른 요청이 먼저 처리되었습니다.");
        }

        if (lineChanged) {
            approvalMapper.updateLine(line);
        }
        approvalMapper.insertHistory(new ApprovalHistory(id, employee.getId(), step, action));

        return getDocument(id);
    }

    @Transactional(readOnly = true)
    public DocumentResponse getDocument(Long id) {
        ApprovalDocument document = approvalMapper.findDocumentById(id);
        if (document == null) {
            throw new IllegalArgumentException("문서가 없습니다.");
        }
        ApprovalLine line = approvalMapper.findLine(id, document.getCurrentStep());
        return new DocumentResponse(document, line);
    }

    @Transactional(readOnly = true)
    public List<HistoryResponse> getHistories(Long id) {
        List<HistoryResponse> result = new ArrayList<>();
        for (ApprovalHistory history : approvalMapper.findHistories(id)) {
            result.add(new HistoryResponse(history));
        }
        return result;
    }
}
