package com.example.approval;

import com.example.approval.dto.StatusRequest;
import com.example.approval.domain.ActionType;
import com.example.approval.service.ApprovalService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class ApprovalServiceTest {

    @Autowired
    ApprovalService approvalService;

    @Test
    void 승인과_회수가_동시에_요청되면_하나만_성공() throws InterruptedException {
        StatusRequest approve = new StatusRequest(ActionType.APPROVE, 2L, 0L);
        StatusRequest withdraw = new StatusRequest(ActionType.WITHDRAW, 1L, 0L);

        ExecutorService executor = Executors.newFixedThreadPool(2);
        CountDownLatch start = new CountDownLatch(1);
        CountDownLatch end = new CountDownLatch(2);
        AtomicInteger success = new AtomicInteger();
        AtomicInteger fail = new AtomicInteger();

        for (StatusRequest request : new StatusRequest[]{approve, withdraw}) {
            executor.submit(() -> {
                try {
                    start.await();
                    approvalService.changeStatus(1L, request);
                    success.incrementAndGet();
                } catch (Exception e) {
                    fail.incrementAndGet();
                } finally {
                    end.countDown();
                }
            });
        }

        start.countDown();
        end.await();

        assertEquals(1, success.get());
        assertEquals(1, fail.get());
    }
}
