package com.example.approval.mapper;

import com.example.approval.domain.ApprovalDocument;
import com.example.approval.domain.ApprovalHistory;
import com.example.approval.domain.ApprovalLine;
import com.example.approval.domain.Employee;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ApprovalMapper {

    ApprovalDocument findDocumentById(Long id);

    Employee findEmployeeById(Long id);

    ApprovalLine findLine(@Param("documentId") Long documentId, @Param("stepOrder") int stepOrder);

    int countLines(Long documentId);

    int updateDocument(ApprovalDocument document);

    int updateLine(ApprovalLine line);

    int insertHistory(ApprovalHistory history);

    List<ApprovalHistory> findHistories(Long documentId);
}
