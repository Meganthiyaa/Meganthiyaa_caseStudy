package com.example.caseStudy.dto;

import jakarta.validation.constraints.NotBlank;

public class HotelDto {
	@NotBlank(message = "Hotel name is required")
    private String hotelName;

    @NotBlank(message = "Location is required")
    private String location;

    @NotBlank(message = "Description is required")
    private String description;

    @NotBlank(message = "Amenities are required")
    private String amenities;

    private String imageUrl;
    

	public HotelDto() {
		super();
	}

	public HotelDto(@NotBlank(message = "Hotel name is required") String hotelName,
			@NotBlank(message = "Location is required") String location,
			@NotBlank(message = "Description is required") String description,
			@NotBlank(message = "Amenities are required") String amenities, String imageUrl) {
		super();
		this.hotelName = hotelName;
		this.location = location;
		this.description = description;
		this.amenities = amenities;
		this.imageUrl = imageUrl;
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
	
    
    
}
