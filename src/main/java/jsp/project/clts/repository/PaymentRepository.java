package jsp.project.clts.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import jsp.project.clts.entity.Payment;

public interface PaymentRepository
extends JpaRepository<Payment, Integer>{

}