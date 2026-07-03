package com.example.caseStudy.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
public class RoomDto {
	 @Positive(message = "Room size must be greater than 0")
	    private Double roomSize;

	    @NotBlank(message = "Bed type is required")
	    private String bedType;

	    @Min(value = 1, message = "Maximum occupancy must be at least 1")
	    private Integer maxOccupancy;

	    @Positive(message = "Base fare must be greater than 0")
	    private Double baseFare;

	    @NotNull(message = "AC availability must be specified")
	    private Boolean acAvailable;

	    @NotNull(message = "Availability status must be specified")
	    private Boolean available;

		public RoomDto(@Positive(message = "Room size must be greater than 0") Double roomSize,
				@NotBlank(message = "Bed type is required") String bedType,
				@Min(value = 1, message = "Maximum occupancy must be at least 1") Integer maxOccupancy,
				@Positive(message = "Base fare must be greater than 0") Double baseFare,
				@NotNull(message = "AC availability must be specified") Boolean acAvailable,
				@NotNull(message = "Availability status must be specified") Boolean available) {
			super();
			this.roomSize = roomSize;
			this.bedType = bedType;
			this.maxOccupancy = maxOccupancy;
			this.baseFare = baseFare;
			this.acAvailable = acAvailable;
			this.available = available;
		}

		public RoomDto() {
			super();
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

		
	    
	    
}
