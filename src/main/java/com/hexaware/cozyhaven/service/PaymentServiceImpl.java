package com.hexaware.cozyhaven.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.cozyhaven.dto.PaymentDto;
import com.hexaware.cozyhaven.entity.Payment;
import com.hexaware.cozyhaven.entity.Reservation;
import com.hexaware.cozyhaven.exception.PaymentNotFoundException;
import com.hexaware.cozyhaven.exception.ReservationNotFoundException;
import com.hexaware.cozyhaven.repository.PaymentRepository;
import com.hexaware.cozyhaven.repository.ReservationRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class PaymentServiceImpl implements IPaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private ReservationRepository reservationRepository;

    @Override
    public Payment makePayment(PaymentDto paymentDto) {

        Reservation reservation = reservationRepository.findById(paymentDto.getReservationId())
                .orElseThrow(() ->
                        new ReservationNotFoundException("Reservation not found."));

        if (paymentRepository.existsByReservation(reservation)) {
            throw new RuntimeException("Payment already exists for this reservation.");
        }

        Payment payment = new Payment();

        payment.setReservation(reservation);
        payment.setAmount(paymentDto.getAmount());
        payment.setPaymentMethod(paymentDto.getPaymentMethod());

        payment.setTransactionId(
                paymentDto.getTransactionId() == null ||
                paymentDto.getTransactionId().isBlank()
                        ? UUID.randomUUID().toString()
                        : paymentDto.getTransactionId());

        payment.setPaymentDate(LocalDateTime.now());

        payment.setPaymentStatus(
                paymentDto.getPaymentStatus() == null ||
                paymentDto.getPaymentStatus().isBlank()
                        ? "SUCCESS"
                        : paymentDto.getPaymentStatus());

        return paymentRepository.save(payment);
    }

    @Override
    public Payment getPaymentById(Long paymentId) {

        return paymentRepository.findById(paymentId)
                .orElseThrow(() ->
                        new PaymentNotFoundException(
                                "Payment not found with id : " + paymentId));
    }

    @Override
    public List<Payment> getAllPayments() {

        return paymentRepository.findAll();
    }

    @Override
    public Payment updatePayment(Long paymentId, PaymentDto paymentDto) {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() ->
                        new PaymentNotFoundException(
                                "Payment not found with id : " + paymentId));

        payment.setAmount(paymentDto.getAmount());
        payment.setPaymentMethod(paymentDto.getPaymentMethod());

        if (paymentDto.getTransactionId() != null &&
                !paymentDto.getTransactionId().isBlank()) {
            payment.setTransactionId(paymentDto.getTransactionId());
        }

        if (paymentDto.getPaymentStatus() != null &&
                !paymentDto.getPaymentStatus().isBlank()) {
            payment.setPaymentStatus(paymentDto.getPaymentStatus());
        }

        return paymentRepository.save(payment);
    }

    @Override
    public void deletePayment(Long paymentId) {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() ->
                        new PaymentNotFoundException(
                                "Payment not found with id : " + paymentId));

        paymentRepository.delete(payment);
    }
}













