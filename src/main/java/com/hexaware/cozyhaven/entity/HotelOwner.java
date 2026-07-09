package com.hexaware.cozyhaven.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity

//@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})

@Table(name = "hotel_owners")
public class HotelOwner {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ownerId;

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

    @JsonIgnore
    @OneToMany(mappedBy = "hotelOwner", cascade = CascadeType.ALL)
    private List<Hotel> hotels;


    public HotelOwner() {
    }


    public Long getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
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


    public List<Hotel> getHotels() {
        return hotels;
    }

    public void setHotels(List<Hotel> hotels) {
        this.hotels = hotels;
    }


    @Override
    public String toString() {
        return "HotelOwner [ownerId=" + ownerId
                + ", name=" + name
                + ", email=" + email
                + ", phoneNumber=" + phoneNumber
                + ", address=" + address
                + ", role=" + role + "]";
    }
}










//package com.hexaware.cozyhaven.entity;
//
//import java.util.List;
//
//import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import jakarta.persistence.OneToMany;
//import jakarta.persistence.Table;
//import lombok.AllArgsConstructor;
//
//@Entity
//@Table(name="hotel_owners")
//public class HotelOwner {
//
//
//	@Id
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
//	private long ownerId;
//	private String name;
//	private String email;
//	private String password;
//	private String gender;
//	private String phoneNumber;
//	private String address;
//	private String role;
//	
//	@OneToMany(mappedBy = "hotelOwner")
//	private List<Hotel> hotels;
//
//
//	public HotelOwner() {
//		super();
//	}
//
//
//	public HotelOwner(long ownerId, String name, String email, String password, String gender, String phoneNumber,
//			String address, String role,List<Hotel> hotels) {
//		super();
//		this.ownerId = ownerId;
//		this.name = name;
//		this.email = email;
//		this.password = password;
//		this.gender = gender;
//		this.phoneNumber = phoneNumber;
//		this.address = address;
//		this.role=role;
//		this.hotels = hotels;
//		
//	}
//
//
//	public long getOwnerId() {
//		return ownerId;
//	}
//
//
//	public void setOwnerId(long ownerId) {
//		this.ownerId = ownerId;
//	}
//
//
//	public String getName() {
//		return name;
//	}
//
//
//	public void setName(String name) {
//		this.name = name;
//	}
//
//
//	public String getEmail() {
//		return email;
//	}
//
//
//	public void setEmail(String email) {
//		this.email = email;
//	}
//
//
//	public String getPassword() {
//		return password;
//	}
//
//
//	public void setPassword(String password) {
//		this.password = password;
//	}
//
//
//	public String getGender() {
//		return gender;
//	}
//
//
//	public void setGender(String gender) {
//		this.gender = gender;
//	}
//
//
//	public String getPhoneNumber() {
//		return phoneNumber;
//	}
//
//
//	public void setPhoneNumber(String phoneNumber) {
//		this.phoneNumber = phoneNumber;
//	}
//
//
//	public String getAddress() {
//		return address;
//	}
//
//
//	public void setAddress(String address) {
//		this.address = address;
//	}
//
//
//	public List<Hotel> getHotels() {
//		return hotels;
//	}
//
//
//	public void setHotels(List<Hotel> hotels) {
//		this.hotels = hotels;
//	}
//	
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
//		return "HotelOwner [ownerId=" + ownerId + ", name=" + name + ", email=" + email + ", password=" + password
//				+ ", gender=" + gender + ", phoneNumber=" + phoneNumber + ", address=" + address + ", role=" + role
//				+ ", hotels=" + hotels + "]";
//	}
//	
//	
//}
