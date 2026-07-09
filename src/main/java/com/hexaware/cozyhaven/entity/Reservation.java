package com.hexaware.cozyhaven.entity;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "reservations")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reservationId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @JsonIgnore
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id", nullable = false)
    @JsonIgnore
    private Room room;

    @Column(nullable = false)
    private LocalDate checkInDate;

    @Column(nullable = false)
    private LocalDate checkOutDate;

    @Column(nullable = false)
    private int numberOfGuests;

    @Column(nullable = false)
    private double totalAmount;

    @Column(nullable = false)
    private String reservationStatus;

    @OneToOne(mappedBy = "reservation")
    private Payment payment;

    public Reservation() {
    }

    public Reservation(Long reservationId, User user, Room room,
            LocalDate checkInDate, LocalDate checkOutDate,
            int numberOfGuests, double totalAmount,
            String reservationStatus, Payment payment) {

        this.reservationId = reservationId;
        this.user = user;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.numberOfGuests = numberOfGuests;
        this.totalAmount = totalAmount;
        this.reservationStatus = reservationStatus;
        this.payment = payment;
    }

    public Long getReservationId() {
        return reservationId;
    }

    public void setReservationId(Long reservationId) {
        this.reservationId = reservationId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(LocalDate checkInDate) {
        this.checkInDate = checkInDate;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(LocalDate checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public int getNumberOfGuests() {
        return numberOfGuests;
    }

    public void setNumberOfGuests(int numberOfGuests) {
        this.numberOfGuests = numberOfGuests;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getReservationStatus() {
        return reservationStatus;
    }

    public void setReservationStatus(String reservationStatus) {
        this.reservationStatus = reservationStatus;
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    @Override
    public String toString() {
        return "Reservation [reservationId=" + reservationId
                + ", checkInDate=" + checkInDate
                + ", checkOutDate=" + checkOutDate
                + ", numberOfGuests=" + numberOfGuests
                + ", totalAmount=" + totalAmount
                + ", reservationStatus=" + reservationStatus + "]";
    }
}























//package com.hexaware.cozyhaven.entity;
//
//import java.time.LocalDate;
//
//import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import jakarta.persistence.JoinColumn;
//import jakarta.persistence.ManyToOne;
//import jakarta.persistence.OneToOne;
//import jakarta.persistence.Table;
//
//@Entity
//@Table(name="reservations")
//public class Reservation {
//	 @Id
//	 @GeneratedValue(strategy = GenerationType.IDENTITY)
//	    private Long reservationId;
//
//	    private LocalDate checkInDate;
//
//	    private LocalDate checkOutDate;
//
//	    private Integer adults;
//
//	    private Integer children;
//
//	    private Integer numberOfRooms;
//
//	    private Double totalFare;
//
//	    private String status;
//	    
//	    @ManyToOne
//	    @JoinColumn(name = "user_id")
//	    private User user;
//	    
//	    @ManyToOne
//	    @JoinColumn(name = "room_id")
//	    private Room room;
//	    
//	    @OneToOne(mappedBy = "reservation")
//	    private Payment payment;
//	    
//	    
//	   
//	   	 public Long getReservationId() {
//	   		return reservationId;
//	   	}
//
//	   	public void setReservationId(Long reservationId) {
//	   		this.reservationId = reservationId;
//	   	}
//
//	   	public LocalDate getCheckInDate() {
//	   		return checkInDate;
//	   	}
//
//	   	public void setCheckInDate(LocalDate checkInDate) {
//	   		this.checkInDate = checkInDate;
//	   	}
//
//	   	public LocalDate getCheckOutDate() {
//	   		return checkOutDate;
//	   	}
//
//	   	public void setCheckOutDate(LocalDate checkOutDate) {
//	   		this.checkOutDate = checkOutDate;
//	   	}
//
//	   	public Integer getAdults() {
//	   		return adults;
//	   	}
//
//	   	public void setAdults(Integer adults) {
//	   		this.adults = adults;
//	   	}
//
//	   	public Integer getChildren() {
//	   		return children;
//	   	}
//
//	   	public void setChildren(Integer children) {
//	   		this.children = children;
//	   	}
//
//	   	public Integer getNumberOfRooms() {
//	   		return numberOfRooms;
//	   	}
//
//	   	public void setNumberOfRooms(Integer numberOfRooms) {
//	   		this.numberOfRooms = numberOfRooms;
//	   	}
//
//	   	public Double getTotalFare() {
//	   		return totalFare;
//	   	}
//
//	   	public void setTotalFare(Double totalFare) {
//	   		this.totalFare = totalFare;
//	   	}
//
//	   	public String getStatus() {
//	   		return status;
//	   	}
//
//	   	public void setStatus(String status) {
//	   		this.status = status;
//	   	}
//
//	   	public User getUser() {
//	   		return user;
//	   	}
//
//	   	public void setUser(User user) {
//	   		this.user = user;
//	   	}
//
//	   	public Room getRoom() {
//	   		return room;
//	   	}
//
//	   	public void setRoom(Room room) {
//	   		this.room = room;
//	   	}
//
//	   	public Payment getPayment() {
//	   		return payment;
//	   	}
//
//	   	public void setPayment(Payment payment) {
//	   		this.payment = payment;
//	   	}
//
//	   	 public Reservation(Long reservationId, LocalDate checkInDate, LocalDate checkOutDate, Integer adults,
//	   			Integer children, Integer numberOfRooms, Double totalFare, String status, User user, Room room,
//	   			Payment payment) {
//	   		super();
//	   		this.reservationId = reservationId;
//	   		this.checkInDate = checkInDate;
//	   		this.checkOutDate = checkOutDate;
//	   		this.adults = adults;
//	   		this.children = children;
//	   		this.numberOfRooms = numberOfRooms;
//	   		this.totalFare = totalFare;
//	   		this.status = status;
//	   		this.user = user;
//	   		this.room = room;
//	   		this.payment = payment;
//	   	}
//
//	   	 public Reservation() {
//	   		super();
//	   	}
//
//		 @Override
//		 public String toString() {
//			return "Reservation [reservationId=" + reservationId + ", checkInDate=" + checkInDate + ", checkOutDate="
//					+ checkOutDate + ", adults=" + adults + ", children=" + children + ", numberOfRooms="
//					+ numberOfRooms + ", totalFare=" + totalFare + ", status=" + status + ", user=" + user + ", room="
//					+ room + ", payment=" + payment + "]";
//		 }
//}
