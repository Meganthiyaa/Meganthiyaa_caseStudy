package com.hexaware.cozyhaven.service;

import java.util.List;

import com.hexaware.cozyhaven.dto.PaymentDto;
import com.hexaware.cozyhaven.entity.Payment;

public interface IPaymentService {
	
	public Payment makePayment(PaymentDto paymentDto);

    public Payment getPaymentById(Long paymentId);

    public List<Payment> getAllPayments();

    public Payment updatePayment(Long paymentId, PaymentDto paymentDto);

    public void deletePayment(Long paymentId);
}
