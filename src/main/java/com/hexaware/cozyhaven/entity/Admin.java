package com.hexaware.cozyhaven.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "admins")
public class Admin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long adminId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String gender;

    @Column(nullable = false, unique = true)
    private String phoneNumber;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false)
    private String role;


    public Admin() {
    }


    public Admin(Long adminId, String name, String email, String password,
                 String gender, String phoneNumber,
                 String address, String role) {

        this.adminId = adminId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.role = role;
    }


    public Long getAdminId() {
        return adminId;
    }

    public void setAdminId(Long adminId) {
        this.adminId = adminId;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }


    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }


    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }


    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }


    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }


    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }


    @Override
    public String toString() {
        return "Admin [adminId=" + adminId +
                ", name=" + name +
                ", email=" + email +
                ", role=" + role + "]";
    }
}






















//package com.hexaware.cozyhaven.entity;
//
//import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import jakarta.persistence.Table;
//@Entity
//@Table(name="admins")
//public class Admin {
//	
//	@Id
//	@GeneratedValue(strategy=GenerationType.IDENTITY)
//	private long adminId;
//	
//	private String name;
//	private String email;
//    private String password;
//    private String gender;
//    
//    private String phoneNumber;
//    private String address;
//
//    private String role;
//    
//    
//    public Admin() {
//		super();
//	}
//	public long getAdminId() {
//		return adminId;
//	}
//	public Admin(long adminId, String name, String email, String password, String gender, String phoneNumber,
//			String address,String role) {
//		super();
//		this.adminId = adminId;
//		this.name = name;
//		this.email = email;
//		this.password = password;
//		this.gender = gender;
//		this.phoneNumber = phoneNumber;
//		this.address = address;
//		this.role=role;
//	}
//	public void setAdminId(long adminId) {
//		this.adminId = adminId;
//	}
//	public String getName() {
//		return name;
//	}
//	public void setName(String name) {
//		this.name = name;
//	}
//	public String getEmail() {
//		return email;
//	}
//	public void setEmail(String email) {
//		this.email = email;
//	}
//	public String getPassword() {
//		return password;
//	}
//	public void setPassword(String password) {
//		this.password = password;
//	}
//	public String getGender() {
//		return gender;
//	}
//	public void setGender(String gender) {
//		this.gender = gender;
//	}
//	public String getPhoneNumber() {
//		return phoneNumber;
//	}
//	public void setPhoneNumber(String phoneNumber) {
//		this.phoneNumber = phoneNumber;
//	}
//	public String getAddress() {
//		return address;
//	}
//	public void setAddress(String address) {
//		this.address = address;
//	}
//	public String getRole() {
//		return role;
//	}
//	public void setRole(String role) {
//		this.role = role;
//	}
//	
//
//	@Override
//	public String toString() {
//		return "Admin [adminId=" + adminId + ", name=" + name + ", email=" + email + ", password=" + password
//				+ ", gender=" + gender + ", phoneNumber=" + phoneNumber + ", address=" + address + ", role=" + role
//				+ "]";
//	}
//	
//}
