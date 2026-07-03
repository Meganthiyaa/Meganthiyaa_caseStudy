package com.example.caseStudy.service;

import java.util.List;

import com.example.caseStudy.dto.PaymentDto;
import com.example.caseStudy.entity.Payment;

public interface IPaymentService {
	
	public Payment makePayment(PaymentDto paymentDto);

    public Payment getPaymentById(Long paymentId);

    public List<Payment> getAllPayments();

    public Payment updatePayment(Long paymentId, PaymentDto paymentDto);

    public void deletePayment(Long paymentId);
}
