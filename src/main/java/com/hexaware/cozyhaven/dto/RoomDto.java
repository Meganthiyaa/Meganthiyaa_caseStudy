package com.hexaware.cozyhaven.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class RoomDto {

    @NotNull(message = "Hotel Id is required")
    private Long hotelId;

    @NotBlank(message = "Room type is required")
    private String roomType;

    @Positive(message = "Price must be greater than 0")
    private Double pricePerNight;

    @Positive(message = "Capacity must be greater than 0")
    private Integer capacity;

    @Positive(message = "Total rooms must be greater than 0")
    private Integer totalRooms;

    @Positive(message = "Available rooms must be greater than 0")
    private Integer availableRooms;

    @NotBlank(message = "Amenities are required")
    private String amenities;


    public RoomDto() {
    }


    public Long getHotelId() {
        return hotelId;
    }

    public void setHotelId(Long hotelId) {
        this.hotelId = hotelId;
    }


    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }


    public Double getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(Double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }


    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }


    public Integer getTotalRooms() {
        return totalRooms;
    }

    public void setTotalRooms(Integer totalRooms) {
        this.totalRooms = totalRooms;
    }


    public Integer getAvailableRooms() {
        return availableRooms;
    }

    public void setAvailableRooms(Integer availableRooms) {
        this.availableRooms = availableRooms;
    }


    public String getAmenities() {
        return amenities;
    }

    public void setAmenities(String amenities) {
        this.amenities = amenities;
    }
}


























//package com.hexaware.cozyhaven.dto;
//
//import jakarta.validation.constraints.Min;
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.NotNull;
//import jakarta.validation.constraints.Positive;
//public class RoomDto {
//	 @Positive(message = "Room size must be greater than 0")
//	    private Double roomSize;
//
//	    @NotBlank(message = "Bed type is required")
//	    private String bedType;
//
//	    @Min(value = 1, message = "Maximum occupancy must be at least 1")
//	    private Integer maxOccupancy;
//
//	    @Positive(message = "Base fare must be greater than 0")
//	    private Double baseFare;
//
//	    @NotNull(message = "AC availability must be specified")
//	    private Boolean acAvailable;
//
//	    @NotNull(message = "Availability status must be specified")
//	    private Boolean available;
//
//		public RoomDto(@Positive(message = "Room size must be greater than 0") Double roomSize,
//				@NotBlank(message = "Bed type is required") String bedType,
//				@Min(value = 1, message = "Maximum occupancy must be at least 1") Integer maxOccupancy,
//				@Positive(message = "Base fare must be greater than 0") Double baseFare,
//				@NotNull(message = "AC availability must be specified") Boolean acAvailable,
//				@NotNull(message = "Availability status must be specified") Boolean available) {
//			super();
//			this.roomSize = roomSize;
//			this.bedType = bedType;
//			this.maxOccupancy = maxOccupancy;
//			this.baseFare = baseFare;
//			this.acAvailable = acAvailable;
//			this.available = available;
//		}
//
//		public RoomDto() {
//			super();
//		}
//
//		public Double getRoomSize() {
//			return roomSize;
//		}
//
//		public void setRoomSize(Double roomSize) {
//			this.roomSize = roomSize;
//		}
//
//		public String getBedType() {
//			return bedType;
//		}
//
//		public void setBedType(String bedType) {
//			this.bedType = bedType;
//		}
//
//		public Integer getMaxOccupancy() {
//			return maxOccupancy;
//		}
//
//		public void setMaxOccupancy(Integer maxOccupancy) {
//			this.maxOccupancy = maxOccupancy;
//		}
//
//		public Double getBaseFare() {
//			return baseFare;
//		}
//
//		public void setBaseFare(Double baseFare) {
//			this.baseFare = baseFare;
//		}
//
//		public Boolean getAcAvailable() {
//			return acAvailable;
//		}
//
//		public void setAcAvailable(Boolean acAvailable) {
//			this.acAvailable = acAvailable;
//		}
//
//		public Boolean getAvailable() {
//			return available;
//		}
//
//		public void setAvailable(Boolean available) {
//			this.available = available;
//		}
//
//		
//	    
//	    
//}
