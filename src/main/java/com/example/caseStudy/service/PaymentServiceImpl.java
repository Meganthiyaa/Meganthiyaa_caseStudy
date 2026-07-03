package com.example.caseStudy.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.caseStudy.dto.PaymentDto;
import com.example.caseStudy.entity.Payment;
import com.example.caseStudy.exception.PaymentNotFoundException;
import com.example.caseStudy.repository.PaymentRepository;

import jakarta.transaction.Transactional;


@Service
@Transactional
public class PaymentServiceImpl implements IPaymentService{

	
	 @Autowired
	 private PaymentRepository paymentRepository;
	 
	@Override
	public Payment makePayment(PaymentDto paymentDto) {
		 Payment payment = new Payment();

	        payment.setAmount(paymentDto.getAmount());
	        payment.setPaymentMethod(paymentDto.getPaymentMethod());
	        payment.setTransactionId(paymentDto.getTransactionId());
	        payment.setPaymentStatus(paymentDto.getPaymentStatus());

	        return paymentRepository.save(payment);
	    }

	    @Override
	    public Payment getPaymentById(Long paymentId) {
	        return paymentRepository.findById(paymentId).orElseThrow(() ->
	        new PaymentNotFoundException(
	                "Payment not found with id: " + paymentId));
	    }

	    @Override
	    public List<Payment> getAllPayments() {
	        return paymentRepository.findAll();
	    }

	    @Override
	    public Payment updatePayment(Long paymentId, PaymentDto paymentDto) {

	        Payment payment = paymentRepository.findById(paymentId).orElseThrow(() ->
	        new PaymentNotFoundException(
	                "Payment not found with id: " + paymentId));

	        if (payment != null) {

	            payment.setAmount(paymentDto.getAmount());
	            payment.setPaymentMethod(paymentDto.getPaymentMethod());
	            payment.setTransactionId(paymentDto.getTransactionId());
	            payment.setPaymentStatus(paymentDto.getPaymentStatus());

	            return paymentRepository.save(payment);
	        }

	        return null;
	    }

	    @Override
	    public void deletePayment(Long paymentId) {
	        paymentRepository.deleteById(paymentId);
	    }
	}
