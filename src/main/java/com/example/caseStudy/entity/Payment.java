package com.example.caseStudy.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
@Entity
@Table(name="payments")
public class Payment {
	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	 private Long paymentId;

	 private Double amount;

	 private String paymentMethod;

	 private String transactionId;

     private String paymentStatus;

     private LocalDateTime paymentDate;
     
     @OneToOne
     @JoinColumn(name = "reservation_id")
     private Reservation reservation;

	 public Payment() {
		super();
	 }

	 public Payment(Long paymentId, Double amount, String paymentMethod, String transactionId, String paymentStatus,
			LocalDateTime paymentDate, Reservation reservation) {
		super();
		this.paymentId = paymentId;
		this.amount = amount;
		this.paymentMethod = paymentMethod;
		this.transactionId = transactionId;
		this.paymentStatus = paymentStatus;
		this.paymentDate = paymentDate;
		this.reservation = reservation;
	 }

	 public Long getPaymentId() {
		 return paymentId;
	 }

	 public void setPaymentId(Long paymentId) {
		 this.paymentId = paymentId;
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

	 public LocalDateTime getPaymentDate() {
		 return paymentDate;
	 }

	 public void setPaymentDate(LocalDateTime paymentDate) {
		 this.paymentDate = paymentDate;
	 }

	 public Reservation getReservation() {
		 return reservation;
	 }

	 public void setReservation(Reservation reservation) {
		 this.reservation = reservation;
	 }

	 @Override
	 public String toString() {
		return "Payment [paymentId=" + paymentId + ", amount=" + amount + ", paymentMethod=" + paymentMethod
				+ ", transactionId=" + transactionId + ", paymentStatus=" + paymentStatus + ", paymentDate="
				+ paymentDate + ", reservation=" + reservation + "]";
	 }
     
     
}
