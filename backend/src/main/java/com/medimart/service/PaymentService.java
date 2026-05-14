package com.medimart.service;

import com.medimart.dto.PaymentDTO;
import com.medimart.entity.Customer;
import com.medimart.entity.Payment;
import com.medimart.repository.CustomerRepository;
import com.medimart.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final CustomerRepository customerRepository;

    public List<PaymentDTO> getMyPayments(String loginId) {
        Customer customer = customerRepository.findCustomerByLoginId(loginId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        return paymentRepository.findPaymentsByCustomerId(customer.getId())
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public List<PaymentDTO> getAllPayments() {
        return paymentRepository.findAllPaymentsSorted().stream()
                .map(this::toDTO).collect(Collectors.toList());
    }

    public PaymentDTO updatePaymentStatus(Integer pId, String status) {
        Payment payment = paymentRepository.findById(pId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
        payment.setPStatus(status);
        return toDTO(paymentRepository.save(payment));
    }

    private PaymentDTO toDTO(Payment p) {
        return PaymentDTO.builder()
                .pId(p.getId())
                .pMethod(p.getPMethod())
                .pDate(p.getPDate())
                .pAmount(p.getPAmount())
                .pStatus(p.getPStatus())
                .oId(p.getOrder() != null ? p.getOrder().getId() : null)
                .build();
    }
}
