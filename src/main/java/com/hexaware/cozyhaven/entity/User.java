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
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long userId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    private String gender;

    @Column(nullable = false, unique = true)
    private String phoneNumber;

    private String address;

    @Column(nullable = false)
    private String role;
    
    @JsonIgnore
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Reservation> reservations;

    @JsonIgnore
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Review> reviews;

    public User() {
    }

    public User(long userId, String name, String email, String password, String gender,
            String phoneNumber, String address, String role,
            List<Reservation> reservations,
            List<Review> reviews) {

        this.userId = userId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.role = role;
        this.reservations = reservations;
        this.reviews = reviews;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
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

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    @Override
    public String toString() {
        return "User [userId=" + userId +
                ", name=" + name +
                ", email=" + email +
                ", gender=" + gender +
                ", phoneNumber=" + phoneNumber +
                ", address=" + address +
                ", role=" + role + "]";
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
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;
//import lombok.ToString;
//
//
//
//@Entity
//@Table(name="users")
//public class User {
//	
//	@Id
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
//	private long userId;
//	private String name;
//	private String email;
//	private String password;
//	private String gender;
//	private String phoneNumber;
//	private String address;
//	private String role;
//	
//	public String getName() {
//    return name;
//}
//	@OneToMany(mappedBy = "user")
//	private List<Reservation> reservations;
//	
//	@OneToMany(mappedBy = "user")
//	private List<Review> reviews;
//	public User() {
//		super();
//	}
//	public long getUserId() {
//		return userId;
//	}
//	public void setUserId(long userId) {
//		this.userId = userId;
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
//	public List<Reservation> getReservations() {
//		return reservations;
//	}
//	public void setReservations(List<Reservation> reservations) {
//		this.reservations = reservations;
//	}
//	public List<Review> getReviews() {
//		return reviews;
//	}
//	public void setReviews(List<Review> reviews) {
//		this.reviews = reviews;
//	}
//	public void setName(String name) {
//		this.name = name;
//	}
//	public User(long userId, String name, String email, String password, String gender, String phoneNumber,
//			String address, String role,List<Reservation> reservations, List<Review> reviews) {
//		super();
//		this.userId = userId;
//		this.name = name;
//		this.email = email;
//		this.password = password;
//		this.gender = gender;
//		this.phoneNumber = phoneNumber;
//		this.address = address;
//		this.role=role;
//		this.reservations = reservations;
//		this.reviews = reviews;
//	}
//	@Override
//	public String toString() {
//		return "User [userId=" + userId + ", name=" + name + ", email=" + email + ", password=" + password + ", gender="
//				+ gender + ", phoneNumber=" + phoneNumber + ", address=" + address + ", role=" + role
//				+ ", reservations=" + reservations + ", reviews=" + reviews + "]";
//	}
//	
//	
//}
