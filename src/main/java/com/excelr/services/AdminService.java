package com.excelr.services;

import com.excelr.entity.Admin;

public interface AdminService {
    Admin login(String username, String password);
}
