package com.excelr.services;

import com.excelr.entity.Admin;
import com.excelr.repository.AdminRepository;
import org.springframework.stereotype.Service;

@Service
public class AdminServiceImpl implements AdminService {

    private final AdminRepository adminRepository;

    public AdminServiceImpl(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    @Override
    public Admin login(String username, String password) {
        Admin admin = adminRepository.findByUsername(username)
                .orElse(null);

        if (admin != null && admin.getPassword().equals(password)) {
            return admin;
        }
        return null;
    }
}
