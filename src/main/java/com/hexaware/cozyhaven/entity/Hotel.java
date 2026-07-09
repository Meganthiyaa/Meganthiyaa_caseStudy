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
@Table(name = "hotels")
public class Hotel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long hotelId;

    @Column(nullable = false)
    private String hotelName;

    @Column(nullable = false)
    private String location;

    @Column(nullable = false)
    private String city;

    @Column(nullable = false)
    private String state;

    @Column(nullable = false)
    private String country;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    private String amenities;

    @Column
    private String imageUrl;

    @Column(nullable = false)
    private double averageRating;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "owner_id", nullable = false)
    private HotelOwner hotelOwner;

    @JsonIgnore
    @OneToMany(mappedBy = "hotel", cascade = CascadeType.ALL)
    private List<Room> rooms;

    @JsonIgnore
    @OneToMany(mappedBy = "hotel", cascade = CascadeType.ALL)
    private List<Review> reviews;

    public Hotel() {
    }

    public Hotel(Long hotelId, String hotelName, String location,
                 String city, String state, String country,
                 String address, String description,
                 String amenities, String imageUrl,
                 double averageRating, HotelOwner hotelOwner,
                 List<Room> rooms, List<Review> reviews) {

        this.hotelId = hotelId;
        this.hotelName = hotelName;
        this.location = location;
        this.city = city;
        this.state = state;
        this.country = country;
        this.address = address;
        this.description = description;
        this.amenities = amenities;
        this.imageUrl = imageUrl;
        this.averageRating = averageRating;
        this.hotelOwner = hotelOwner;
        this.rooms = rooms;
        this.reviews = reviews;
    }

    public Long getHotelId() {
        return hotelId;
    }

    public void setHotelId(Long hotelId) {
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

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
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

    public double getAverageRating() {
        return averageRating;
    }

    public void setAverageRating(double averageRating) {
        this.averageRating = averageRating;
    }

    public HotelOwner getHotelOwner() {
        return hotelOwner;
    }

    public void setHotelOwner(HotelOwner hotelOwner) {
        this.hotelOwner = hotelOwner;
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public void setRooms(List<Room> rooms) {
        this.rooms = rooms;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    @Override
    public String toString() {
        return "Hotel [hotelId=" + hotelId
                + ", hotelName=" + hotelName
                + ", city=" + city
                + ", state=" + state
                + ", country=" + country
                + ", imageUrl=" + imageUrl
                + ", averageRating=" + averageRating + "]";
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
//@Entity
//@Table(name="hotels")
//public class Hotel {
//	
//	@Id
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
//	private long hotelId;
//	
//	private String hotelName;
//    private String location;
//    private String description;
//    private String amenities;
//    private String imageUrl;
//    
//    public Hotel(long hotelId, String hotelName, String location, String description, String amenities, String imageUrl,
//			HotelOwner hotelOwner, List<Room> room, List<Review> reviews) {
//		super();
//		this.hotelId = hotelId;
//		this.hotelName = hotelName;
//		this.location = location;
//		this.description = description;
//		this.amenities = amenities;
//		this.imageUrl = imageUrl;
//		this.hotelOwner = hotelOwner;
//		this.room = room;
//		this.reviews = reviews;
//	}
//
//	public Hotel() {
//		super();
//	}
//
//	public long getHotelId() {
//		return hotelId;
//	}
//
//	public void setHotelId(long hotelId) {
//		this.hotelId = hotelId;
//	}
//
//	public String getHotelName() {
//		return hotelName;
//	}
//
//	public void setHotelName(String hotelName) {
//		this.hotelName = hotelName;
//	}
//
//	public String getLocation() {
//		return location;
//	}
//
//	public void setLocation(String location) {
//		this.location = location;
//	}
//
//	public String getDescription() {
//		return description;
//	}
//
//	public void setDescription(String description) {
//		this.description = description;
//	}
//
//	public String getAmenities() {
//		return amenities;
//	}
//
//	public void setAmenities(String amenities) {
//		this.amenities = amenities;
//	}
//
//	public String getImageUrl() {
//		return imageUrl;
//	}
//
//	public void setImageUrl(String imageUrl) {
//		this.imageUrl = imageUrl;
//	}
//
//	public HotelOwner getHotelOwner() {
//		return hotelOwner;
//	}
//
//	public void setHotelOwner(HotelOwner hotelOwner) {
//		this.hotelOwner = hotelOwner;
//	}
//
//	public List<Room> getRoom() {
//		return room;
//	}
//
//	public void setRoom(List<Room> room) {
//		this.room = room;
//	}
//
//	public List<Review> getReviews() {
//		return reviews;
//	}
//
//	public void setReviews(List<Review> reviews) {
//		this.reviews = reviews;
//	}
//
//	@Override
//	public String toString() {
//		return "Hotel [hotelId=" + hotelId + ", hotelName=" + hotelName + ", location=" + location + ", description="
//				+ description + ", amenities=" + amenities + ", imageUrl=" + imageUrl + ", hotelOwner=" + hotelOwner
//				+ ", room=" + room + ", reviews=" + reviews + "]";
//	}
//
//	@ManyToOne
//    @JoinColumn(name="owner_id")
//    private HotelOwner hotelOwner;
//    
//    @OneToMany(mappedBy="hotel")
//    private List<Room> room;
//    
//    @OneToMany(mappedBy = "hotel")
//    private List<Review> reviews;
//	
//
//}
