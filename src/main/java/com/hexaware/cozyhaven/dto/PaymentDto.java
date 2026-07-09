package com.hexaware.cozyhaven.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class PaymentDto {

    @NotNull(message = "Reservation Id is required")
    private Long reservationId;

    @Positive(message = "Amount must be greater than 0")
    private Double amount;

    @NotBlank(message = "Payment method is required")
    private String paymentMethod;

    private String transactionId;

    private String paymentStatus;

    public PaymentDto() {
    }

    public Long getReservationId() {
        return reservationId;
    }

    public void setReservationId(Long reservationId) {
        this.reservationId = reservationId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
}


























//package com.hexaware.cozyhaven.dto;
//
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.Positive;
//
//public class PaymentDto {
//	@Positive(message = "Amount must be greater than 0")
//    private Double amount;
//
//    @NotBlank(message = "Payment method is required")
//    private String paymentMethod;
//
//    @NotBlank(message = "Transaction ID is required")
//    private String transactionId;
//
//    private String paymentStatus;
//
//	public PaymentDto() {
//		super();
//	}
//
//	public PaymentDto(@Positive(message = "Amount must be greater than 0") Double amount,
//			@NotBlank(message = "Payment method is required") String paymentMethod,
//			@NotBlank(message = "Transaction ID is required") String transactionId, String paymentStatus) {
//		super();
//		this.amount = amount;
//		this.paymentMethod = paymentMethod;
//		this.transactionId = transactionId;
//		this.paymentStatus = paymentStatus;
//	}
//
//	public Double getAmount() {
//		return amount;
//	}
//
//	public void setAmount(Double amount) {
//		this.amount = amount;
//	}
//
//	public String getPaymentMethod() {
//		return paymentMethod;
//	}
//
//	public void setPaymentMethod(String paymentMethod) {
//		this.paymentMethod = paymentMethod;
//	}
//
//	public String getTransactionId() {
//		return transactionId;
//	}
//
//	public void setTransactionId(String transactionId) {
//		this.transactionId = transactionId;
//	}
//
//	public String getPaymentStatus() {
//		return paymentStatus;
//	}
//
//	public void setPaymentStatus(String paymentStatus) {
//		this.paymentStatus = paymentStatus;
//	}
//    
//    
//}
