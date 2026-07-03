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
@Table(name="hotels")
public class Hotel {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long hotelId;
	private String hotelName;
    private String location;
    private String description;
    private String amenities;
    private String imageUrl;
    
    public Hotel(long hotelId, String hotelName, String location, String description, String amenities, String imageUrl,
			HotelOwner hotelOwner, List<Room> room, List<Review> reviews) {
		super();
		this.hotelId = hotelId;
		this.hotelName = hotelName;
		this.location = location;
		this.description = description;
		this.amenities = amenities;
		this.imageUrl = imageUrl;
		this.hotelOwner = hotelOwner;
		this.room = room;
		this.reviews = reviews;
	}

	public Hotel() {
		super();
	}

	public long getHotelId() {
		return hotelId;
	}

	public void setHotelId(long hotelId) {
		this.hotelId = hotelId;
	}

	public String getHotelName() {
		return hotelName;
	}

	public void setHotelName(String hotelName) {
		this.hotelName = hotelName;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getAmenities() {
		return amenities;
	}

	public void setAmenities(String amenities) {
		this.amenities = amenities;
	}

	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	public HotelOwner getHotelOwner() {
		return hotelOwner;
	}

	public void setHotelOwner(HotelOwner hotelOwner) {
		this.hotelOwner = hotelOwner;
	}

	public List<Room> getRoom() {
		return room;
	}

	public void setRoom(List<Room> room) {
		this.room = room;
	}

	public List<Review> getReviews() {
		return reviews;
	}

	public void setReviews(List<Review> reviews) {
		this.reviews = reviews;
	}

	@Override
	public String toString() {
		return "Hotel [hotelId=" + hotelId + ", hotelName=" + hotelName + ", location=" + location + ", description="
				+ description + ", amenities=" + amenities + ", imageUrl=" + imageUrl + ", hotelOwner=" + hotelOwner
				+ ", room=" + room + ", reviews=" + reviews + "]";
	}

	@ManyToOne
    @JoinColumn(name="owner_id")
    private HotelOwner hotelOwner;
    
    @OneToMany(mappedBy="hotel")
    private List<Room> room;
    
    @OneToMany(mappedBy = "hotel")
    private List<Review> reviews;
	

}
