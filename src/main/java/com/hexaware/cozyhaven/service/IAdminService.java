package com.hexaware.cozyhaven.service;

import java.util.List;

import com.hexaware.cozyhaven.dto.AdminDto;
import com.hexaware.cozyhaven.entity.Admin;

public interface IAdminService {
	
	public Admin registerAdmin(AdminDto adminDto);

    public Admin getAdminById(Long adminId);

    public List<Admin> getAllAdmins();

    public Admin updateAdmin(Long adminId, AdminDto adminDto);

    public void deleteAdmin(Long adminId);
}
