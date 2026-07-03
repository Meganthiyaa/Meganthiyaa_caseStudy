package com.example.caseStudy.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.caseStudy.dto.AdminDto;
import com.example.caseStudy.entity.Admin;
import com.example.caseStudy.exception.AdminNotFoundException;
import com.example.caseStudy.repository.AdminRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class AdminServiceImpl implements IAdminService{

	@Autowired
	private AdminRepository adminRepository;
	@Override
	public Admin registerAdmin(AdminDto adminDto) {
		   
		    Admin admin = new Admin();
	        admin.setName(adminDto.getName());
	        admin.setEmail(adminDto.getEmail());
	        admin.setPassword(adminDto.getPassword());
	        admin.setGender(adminDto.getGender());
	        admin.setPhoneNumber(adminDto.getPhoneNumber());
	        admin.setAddress(adminDto.getAddress());

	        return adminRepository.save(admin);
	}

	public Admin getAdminById(Long adminId) {
		return adminRepository.findById(adminId)
		        .orElseThrow(() ->
		                new AdminNotFoundException("Admin not found with id: " + adminId));
    }

    @Override
    public List<Admin> getAllAdmins() {
        return adminRepository.findAll();
    }

    @Override
    public Admin updateAdmin(Long adminId, AdminDto adminDto) {

        Admin admin = adminRepository.findById(adminId).orElseThrow(() ->
        new AdminNotFoundException("Admin not found with id: " + adminId));

        if (admin != null) {

            admin.setName(adminDto.getName());
            admin.setEmail(adminDto.getEmail());
            admin.setPassword(adminDto.getPassword());
            admin.setGender(adminDto.getGender());
            admin.setPhoneNumber(adminDto.getPhoneNumber());
            admin.setAddress(adminDto.getAddress());

            return adminRepository.save(admin);
        }

        return null;
    }

    @Override
    public void deleteAdmin(Long adminId) {
        adminRepository.deleteById(adminId);
    }
}