package com.example.interview_preparation;

import org.springframework.stereotype.Repository;

@Repository
public class AuditRepository {

    public void saveAuditLog(String message) {

        System.out.println(
                "Audit Log Saved : "
                        + message);
    }
}