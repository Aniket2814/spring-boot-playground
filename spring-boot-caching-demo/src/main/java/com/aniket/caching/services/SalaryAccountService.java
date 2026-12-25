package com.aniket.caching.services;

import com.aniket.caching.entities.Employee;
import com.aniket.caching.entities.SalaryAccount;

public interface SalaryAccountService {
    void createAccount(Employee employee);

    SalaryAccount incrementBalance(Long accountId);
}
