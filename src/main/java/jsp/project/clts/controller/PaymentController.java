package jsp.project.clts.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jsp.project.clts.dto.ResponseStructure;
import jsp.project.clts.entity.Payment;
import jsp.project.clts.entity.PaymentStatus;
import jsp.project.clts.service.PaymentService;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    
    
    // Get All Payments
    @GetMapping
    public ResponseEntity<ResponseStructure<List<Payment>>>
    getAllPayments() {

        return new ResponseEntity<>(
                paymentService.getAllPayments(),
                HttpStatus.OK
        );
    }

    
    
    // Update Payment Status
    @PatchMapping("/{paymentId}/{paymentStatus}")
    public ResponseEntity<ResponseStructure<Payment>>
    updatePaymentStatus(

            @PathVariable Integer paymentId,

            @PathVariable PaymentStatus paymentStatus) {

        return new ResponseEntity<>(
                paymentService.updatePaymentStatus(
                        paymentId,
                        paymentStatus
                ),
                HttpStatus.OK
        );
    }

    
    
    // Get Payment By Id
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Payment>>
    getPaymentById(
            @PathVariable Integer id) {

        return new ResponseEntity<>(
                paymentService.getPaymentById(id),
                HttpStatus.OK
        );
    }

}