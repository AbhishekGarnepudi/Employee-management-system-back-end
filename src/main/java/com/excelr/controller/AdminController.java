package com.excelr.controller;

import com.excelr.entity.Admin;
import com.excelr.services.AdminService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")

@CrossOrigin(origins = "http://localhost:5173")

public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @PostMapping("/login")
    public Admin login(@RequestBody Admin admin) {
        return adminService.login(admin.getUsername(), admin.getPassword());
    }
}
