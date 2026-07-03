package com.example.caseStudy.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="rooms")
public class Room {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long roomId;
	private Double roomSize;

    private String bedType;

    private Integer maxOccupancy;

    private Double baseFare;

    private Boolean acAvailable;

    private Boolean available;
    
    @ManyToOne
    @JoinColumn(name="hotel_id")
    private Hotel hotel;
    
    @OneToMany(mappedBy = "room")
    private List<Reservation> reservations;

	public Room() {
		super();
	}

	public Room(long roomId, Double roomSize, String bedType, Integer maxOccupancy, Double baseFare,
			Boolean acAvailable, Boolean available, Hotel hotel, List<Reservation> reservations) {
		super();
		this.roomId = roomId;
		this.roomSize = roomSize;
		this.bedType = bedType;
		this.maxOccupancy = maxOccupancy;
		this.baseFare = baseFare;
		this.acAvailable = acAvailable;
		this.available = available;
		this.hotel = hotel;
		this.reservations = reservations;
	}

	public long getRoomId() {
		return roomId;
	}

	public void setRoomId(long roomId) {
		this.roomId = roomId;
	}

	public Double getRoomSize() {
		return roomSize;
	}

	public void setRoomSize(Double roomSize) {
		this.roomSize = roomSize;
	}

	public String getBedType() {
		return bedType;
	}

	public void setBedType(String bedType) {
		this.bedType = bedType;
	}

	public Integer getMaxOccupancy() {
		return maxOccupancy;
	}

	public void setMaxOccupancy(Integer maxOccupancy) {
		this.maxOccupancy = maxOccupancy;
	}

	public Double getBaseFare() {
		return baseFare;
	}

	public void setBaseFare(Double baseFare) {
		this.baseFare = baseFare;
	}

	public Boolean getAcAvailable() {
		return acAvailable;
	}

	public void setAcAvailable(Boolean acAvailable) {
		this.acAvailable = acAvailable;
	}

	public Boolean getAvailable() {
		return available;
	}

	public void setAvailable(Boolean available) {
		this.available = available;
	}

	public Hotel getHotel() {
		return hotel;
	}

	public void setHotel(Hotel hotel) {
		this.hotel = hotel;
	}

	public List<Reservation> getReservations() {
		return reservations;
	}

	public void setReservations(List<Reservation> reservations) {
		this.reservations = reservations;
	}

	@Override
	public String toString() {
		return "Room [roomId=" + roomId + ", roomSize=" + roomSize + ", bedType=" + bedType + ", maxOccupancy="
				+ maxOccupancy + ", baseFare=" + baseFare + ", acAvailable=" + acAvailable + ", available=" + available
				+ ", hotel=" + hotel + ", reservations=" + reservations + "]";
	}
    
    
}
