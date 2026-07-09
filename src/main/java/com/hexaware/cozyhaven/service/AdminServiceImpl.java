package com.hexaware.cozyhaven.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.hexaware.cozyhaven.dto.AdminDto;
import com.hexaware.cozyhaven.entity.Admin;
import com.hexaware.cozyhaven.exception.AdminNotFoundException;
import com.hexaware.cozyhaven.repository.AdminRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class AdminServiceImpl implements IAdminService {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public Admin registerAdmin(AdminDto adminDto) {

        if (adminRepository.existsByEmail(adminDto.getEmail())) {
            throw new RuntimeException("Email already exists.");
        }

        Admin admin = new Admin();

        admin.setName(adminDto.getName());
        admin.setEmail(adminDto.getEmail());
        admin.setPassword(passwordEncoder.encode(adminDto.getPassword()));
        admin.setGender(adminDto.getGender());
        admin.setPhoneNumber(adminDto.getPhoneNumber());
        admin.setAddress(adminDto.getAddress());
        admin.setRole(adminDto.getRole());

        return adminRepository.save(admin);
    }

    @Override
    public Admin getAdminById(Long adminId) {

        return adminRepository.findById(adminId)
                .orElseThrow(() ->
                        new AdminNotFoundException(
                                "Admin not found with id : " + adminId));
    }

    @Override
    public List<Admin> getAllAdmins() {

        return adminRepository.findAll();
    }

    @Override
    public Admin updateAdmin(Long adminId, AdminDto adminDto) {

        Admin admin = adminRepository.findById(adminId)
                .orElseThrow(() ->
                        new AdminNotFoundException(
                                "Admin not found with id : " + adminId));

        if (!admin.getEmail().equals(adminDto.getEmail())
                && adminRepository.existsByEmail(adminDto.getEmail())) {

            throw new RuntimeException("Email already exists.");
        }

        admin.setName(adminDto.getName());
        admin.setEmail(adminDto.getEmail());

        if (adminDto.getPassword() != null &&
                !adminDto.getPassword().isBlank()) {
            admin.setPassword(passwordEncoder.encode(adminDto.getPassword()));
        }

        admin.setGender(adminDto.getGender());
        admin.setPhoneNumber(adminDto.getPhoneNumber());
        admin.setAddress(adminDto.getAddress());
        admin.setRole(adminDto.getRole());

        return adminRepository.save(admin);
    }

    @Override
    public void deleteAdmin(Long adminId) {

        Admin admin = adminRepository.findById(adminId)
                .orElseThrow(() ->
                        new AdminNotFoundException(
                                "Admin not found with id : " + adminId));

        adminRepository.delete(admin);
    }
}







