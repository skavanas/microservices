package com.Practice.Fraud;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FraudCheckService {

    private final FraudCheckHistoryRepository repository;
    @Autowired
    public FraudCheckService(FraudCheckHistoryRepository repository) {
        this.repository = repository;
    }

}
