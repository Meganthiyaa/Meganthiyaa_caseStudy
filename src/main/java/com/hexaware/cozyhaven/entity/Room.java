package com.hexaware.cozyhaven.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "rooms")
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long roomId;
    
   
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hotel_id", nullable = false)
    @JsonIgnore
    private Hotel hotel;

    @Column(nullable = false)
    private String roomType;

    @Column(nullable = false)
    private double pricePerNight;

    @Column(nullable = false)
    private int capacity;

    @Column(nullable = false)
    private int totalRooms;

    @Column(nullable = false)
    private int availableRooms;

    @Column(nullable = false)
    private String amenities;

    @Column(nullable = false)
    private boolean available;
    
    @JsonIgnore
    @OneToMany(mappedBy = "room", cascade = CascadeType.ALL)
    private List<Reservation> reservations;

    public Room() {
    }

    public Room(Long roomId, Hotel hotel, String roomType,
            double pricePerNight, int capacity,
            int totalRooms, int availableRooms,
            String amenities, boolean available,
            List<Reservation> reservations) {

        this.roomId = roomId;
        this.hotel = hotel;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
        this.capacity = capacity;
        this.totalRooms = totalRooms;
        this.availableRooms = availableRooms;
        this.amenities = amenities;
        this.available = available;
        this.reservations = reservations;
    }

    public Long getRoomId() {
        return roomId;
    }

    public void setRoomId(Long roomId) {
        this.roomId = roomId;
    }

    public Hotel getHotel() {
        return hotel;
    }

    public void setHotel(Hotel hotel) {
        this.hotel = hotel;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getTotalRooms() {
        return totalRooms;
    }

    public void setTotalRooms(int totalRooms) {
        this.totalRooms = totalRooms;
    }

    public int getAvailableRooms() {
        return availableRooms;
    }

    public void setAvailableRooms(int availableRooms) {
        this.availableRooms = availableRooms;
        this.available = availableRooms > 0;
    }

    public String getAmenities() {
        return amenities;
    }

    public void setAmenities(String amenities) {
        this.amenities = amenities;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }

    @Override
    public String toString() {
        return "Room [roomId=" + roomId
                + ", roomType=" + roomType
                + ", pricePerNight=" + pricePerNight
                + ", capacity=" + capacity
                + ", totalRooms=" + totalRooms
                + ", availableRooms=" + availableRooms
                + ", available=" + available + "]";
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
//import jakarta.persistence.JoinColumn;
//import jakarta.persistence.ManyToOne;
//import jakarta.persistence.OneToMany;
//import jakarta.persistence.Table;
//
//@Entity
//@Table(name="rooms")
//public class Room {
//
//	@Id
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
//	private long roomId;
//	private Double roomSize;
//
//    private String bedType;
//
//    private Integer maxOccupancy;
//
//    private Double baseFare;
//
//    private Boolean acAvailable;
//
//    private Boolean available;
//    
//    @ManyToOne
//    @JoinColumn(name="hotel_id")
//    private Hotel hotel;
//    
//    @OneToMany(mappedBy = "room")
//    private List<Reservation> reservations;
//
//	public Room() {
//		super();
//	}
//
//	public Room(long roomId, Double roomSize, String bedType, Integer maxOccupancy, Double baseFare,
//			Boolean acAvailable, Boolean available, Hotel hotel, List<Reservation> reservations) {
//		super();
//		this.roomId = roomId;
//		this.roomSize = roomSize;
//		this.bedType = bedType;
//		this.maxOccupancy = maxOccupancy;
//		this.baseFare = baseFare;
//		this.acAvailable = acAvailable;
//		this.available = available;
//		this.hotel = hotel;
//		this.reservations = reservations;
//	}
//
//	public long getRoomId() {
//		return roomId;
//	}
//
//	public void setRoomId(long roomId) {
//		this.roomId = roomId;
//	}
//
//	public Double getRoomSize() {
//		return roomSize;
//	}
//
//	public void setRoomSize(Double roomSize) {
//		this.roomSize = roomSize;
//	}
//
//	public String getBedType() {
//		return bedType;
//	}
//
//	public void setBedType(String bedType) {
//		this.bedType = bedType;
//	}
//
//	public Integer getMaxOccupancy() {
//		return maxOccupancy;
//	}
//
//	public void setMaxOccupancy(Integer maxOccupancy) {
//		this.maxOccupancy = maxOccupancy;
//	}
//
//	public Double getBaseFare() {
//		return baseFare;
//	}
//
//	public void setBaseFare(Double baseFare) {
//		this.baseFare = baseFare;
//	}
//
//	public Boolean getAcAvailable() {
//		return acAvailable;
//	}
//
//	public void setAcAvailable(Boolean acAvailable) {
//		this.acAvailable = acAvailable;
//	}
//
//	public Boolean getAvailable() {
//		return available;
//	}
//
//	public void setAvailable(Boolean available) {
//		this.available = available;
//	}
//
//	public Hotel getHotel() {
//		return hotel;
//	}
//
//	public void setHotel(Hotel hotel) {
//		this.hotel = hotel;
//	}
//
//	public List<Reservation> getReservations() {
//		return reservations;
//	}
//
//	public void setReservations(List<Reservation> reservations) {
//		this.reservations = reservations;
//	}
//
//	@Override
//	public String toString() {
//		return "Room [roomId=" + roomId + ", roomSize=" + roomSize + ", bedType=" + bedType + ", maxOccupancy="
//				+ maxOccupancy + ", baseFare=" + baseFare + ", acAvailable=" + acAvailable + ", available=" + available
//				+ ", hotel=" + hotel + ", reservations=" + reservations + "]";
//	}
//    
//    
//}
