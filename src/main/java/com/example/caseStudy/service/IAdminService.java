package com.example.caseStudy.service;

import java.util.List;

import com.example.caseStudy.dto.AdminDto;
import com.example.caseStudy.entity.Admin;

public interface IAdminService {
	
	public Admin registerAdmin(AdminDto adminDto);

    public Admin getAdminById(Long adminId);

    public List<Admin> getAllAdmins();

    public Admin updateAdmin(Long adminId, AdminDto adminDto);

    public void deleteAdmin(Long adminId);
}
