package com.example.caseStudy.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
public class ReservationDto {
	
	@NotNull(message="Check-in date is required")
	private LocalDate checkInDate;
	
	@NotNull(message="Check-out date is required")
    private LocalDate checkOutDate;
	
	@Min(value=1,message="At least one adult is required")
    private Integer adults;
	
	@Min(value=0,message="Childern count cannot be negative")
    private Integer children;
	
	@Min(value=1,message="Atleast one room must be selected")
    private Integer numberOfRooms;
	
	@Positive(message = "Total fare must be greater than 0")
    private Double totalFare;

    private String status;

	public ReservationDto() {
		super();
	}

	public ReservationDto(@NotNull(message = "Check-in date is required") LocalDate checkInDate,
			@NotNull(message = "Check-out date is required") LocalDate checkOutDate,
			@Min(value = 1, message = "At least one adult is required") Integer adults,
			@Min(value = 0, message = "Childern count cannot be negative") Integer children,
			@Min(value = 1, message = "Atleast one room must be selected") Integer numberOfRooms,
			@Positive(message = "Total fare must be greater than 0") Double totalFare, String status) {
		super();
		this.checkInDate = checkInDate;
		this.checkOutDate = checkOutDate;
		this.adults = adults;
		this.children = children;
		this.numberOfRooms = numberOfRooms;
		this.totalFare = totalFare;
		this.status = status;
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

	public Integer getAdults() {
		return adults;
	}

	public void setAdults(Integer adults) {
		this.adults = adults;
	}

	public Integer getChildren() {
		return children;
	}

	public void setChildren(Integer children) {
		this.children = children;
	}

	public Integer getNumberOfRooms() {
		return numberOfRooms;
	}

	public void setNumberOfRooms(Integer numberOfRooms) {
		this.numberOfRooms = numberOfRooms;
	}

	public Double getTotalFare() {
		return totalFare;
	}

	public void setTotalFare(Double totalFare) {
		this.totalFare = totalFare;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
    
    
    
}
