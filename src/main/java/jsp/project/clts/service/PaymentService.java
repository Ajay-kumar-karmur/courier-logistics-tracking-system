package jsp.project.clts.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import jsp.project.clts.dto.ResponseStructure;
import jsp.project.clts.entity.Payment;
import jsp.project.clts.entity.PaymentStatus;
import jsp.project.clts.exception.NoRecordFoundException;
import jsp.project.clts.repository.PaymentRepository;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    
    
    // Get All Payments
    public ResponseStructure<List<Payment>>
    getAllPayments() {

        List<Payment> payments =
                paymentRepository.findAll();

        if(payments.isEmpty()) {
            throw new NoRecordFoundException(
                    "No Payment Records Found"
            );
        }

        ResponseStructure<List<Payment>>
        responseStructure = new ResponseStructure<>();

        responseStructure.setStatusCode(
                HttpStatus.OK.value());

        responseStructure.setMessage(
                "Payment Records Found");

        responseStructure.setData(payments);

        return responseStructure;
    }

    
    
    // Get Payment By Id
    public ResponseStructure<Payment>
    getPaymentById(Integer id) {

        Optional<Payment> optional =
                paymentRepository.findById(id);

        if(optional.isEmpty()) {
            throw new NoRecordFoundException(
                    "Payment Id Not Found"
            );
        }

        ResponseStructure<Payment>
        responseStructure = new ResponseStructure<>();

        responseStructure.setStatusCode(
                HttpStatus.OK.value());

        responseStructure.setMessage(
                "Payment Found");

        responseStructure.setData(optional.get());

        return responseStructure;
    }

    
    
    // Update Payment Status
    public ResponseStructure<Payment>
    updatePaymentStatus(
            Integer paymentId,
            PaymentStatus paymentStatus) {

        Optional<Payment> optional =
                paymentRepository.findById(paymentId);

        if(optional.isEmpty()) {
            throw new NoRecordFoundException(
                    "Payment Id Not Found"
            );
        }

        Payment payment = optional.get();

        payment.setPaymentStatus(paymentStatus);

        Payment updatedPayment =
                paymentRepository.save(payment);

        ResponseStructure<Payment>
        responseStructure = new ResponseStructure<>();

        responseStructure.setStatusCode(
                HttpStatus.OK.value());

        responseStructure.setMessage(
                "Payment Status Updated Successfully");

        responseStructure.setData(updatedPayment);

        return responseStructure;
    }

}