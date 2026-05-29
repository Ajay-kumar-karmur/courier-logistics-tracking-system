package jsp.project.clts.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import jsp.project.clts.dto.ResponseStructure;
import jsp.project.clts.entity.Customer;
import jsp.project.clts.entity.DeliveryAgent;
import jsp.project.clts.entity.PackageDetails;
import jsp.project.clts.entity.Payment;
import jsp.project.clts.entity.PaymentStatus;
import jsp.project.clts.entity.Shipment;
import jsp.project.clts.entity.ShipmentStatus;
import jsp.project.clts.entity.TrackingHistory;
import jsp.project.clts.entity.Warehouse;
import jsp.project.clts.exception.DuplicateValueException;
import jsp.project.clts.exception.NoRecordFoundException;
import jsp.project.clts.repository.CustomerRepository;
import jsp.project.clts.repository.DeliveryAgentRepository;
import jsp.project.clts.repository.ShipmentRepository;
import jsp.project.clts.repository.WarehouseRepository;

@Service
public class ShipmentService {

    @Autowired
    private ShipmentRepository shipmentRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private WarehouseRepository warehouseRepository;

    @Autowired
    private DeliveryAgentRepository deliveryAgentRepository;

    
    
    // Create Shipment
    public ResponseStructure<Shipment>
    saveShipment(Shipment shipment) {

        if(shipmentRepository.findByTrackingNumber(
                shipment.getTrackingNumber()).isPresent()) {

            throw new DuplicateValueException(
                    "Tracking Number Already Exists"
            );
        }

        
        
        Optional<Customer> customer =
                customerRepository.findById(
                        shipment.getCustomer().getId()
                );

        if(customer.isEmpty()) {
            throw new NoRecordFoundException(
                    "Customer Id Not Found"
            );
        }

        
        
        Optional<Warehouse> warehouse =
                warehouseRepository.findById(
                        shipment.getWarehouse().getId()
                );

        if(warehouse.isEmpty()) {
            throw new NoRecordFoundException(
                    "Warehouse Id Not Found"
            );
        }

        
        
        Optional<DeliveryAgent> deliveryAgent =
                deliveryAgentRepository.findById(
                        shipment.getDeliveryAgent().getId()
                );

        if(deliveryAgent.isEmpty()) {
            throw new NoRecordFoundException(
                    "Delivery Agent Id Not Found"
            );
        }

        
        
        if(!deliveryAgent.get().getAvailability()) {
            throw new DuplicateValueException(
                    "Delivery Agent Not Available"
            );
        }

        
        
        double shippingCost = shipment.getWeight() * 50;

        if(shipment.getPackageDetails().isFragile()) {
            shippingCost += 500;
        }

        shippingCost += 100;

        shipment.setShippingCost(shippingCost);

        
        
        shipment.setCustomer(customer.get());
        shipment.setWarehouse(warehouse.get());
        shipment.setDeliveryAgent(deliveryAgent.get());

        
        
        Payment payment = shipment.getPayment();

        payment.setAmount(shippingCost);
        payment.setPaymentStatus(PaymentStatus.PENDING);
        payment.setPaymentDateTime(LocalDateTime.now());
        payment.setShipment(shipment);

        
        
        PackageDetails packageDetails =
                shipment.getPackageDetails();

        packageDetails.setShipment(shipment);

        
        
        List<TrackingHistory> trackingHistories =
                shipment.getTrackingHistories();

        for(TrackingHistory trackingHistory
                : trackingHistories) {

            trackingHistory.setShipment(shipment);
            trackingHistory.setStatus(shipment.getStatus());
        }

        
        
        Shipment savedShipment =
                shipmentRepository.save(shipment);

        
        
        ResponseStructure<Shipment> responseStructure =
                new ResponseStructure<>();

        responseStructure.setStatusCode(
                HttpStatus.CREATED.value());

        responseStructure.setMessage(
                "Shipment Saved Successfully");

        responseStructure.setData(savedShipment);

        return responseStructure;
    }

    
    
    // Get All Shipments
    public ResponseStructure<List<Shipment>>
    getAllShipments() {

        List<Shipment> shipments =
                shipmentRepository.findAll();

        if(shipments.isEmpty()) {
            throw new NoRecordFoundException(
                    "No Shipment Records Found"
            );
        }

        ResponseStructure<List<Shipment>>
        responseStructure = new ResponseStructure<>();

        responseStructure.setStatusCode(
                HttpStatus.OK.value());

        responseStructure.setMessage(
                "Shipment Records Found");

        responseStructure.setData(shipments);

        return responseStructure;
    }

    
    
    // Get Shipment By Id
    public ResponseStructure<Shipment>
    getShipmentById(Integer id) {

        Optional<Shipment> optional =
                shipmentRepository.findById(id);

        if(optional.isEmpty()) {
            throw new NoRecordFoundException(
                    "Shipment Id Not Found"
            );
        }

        ResponseStructure<Shipment>
        responseStructure = new ResponseStructure<>();

        responseStructure.setStatusCode(
                HttpStatus.OK.value());

        responseStructure.setMessage(
                "Shipment Found");

        responseStructure.setData(optional.get());

        return responseStructure;
    }

    
    
    // Get Shipment By Tracking Number
    public ResponseStructure<Shipment>
    getShipmentByTrackingNumber(
            String trackingNumber) {

        Optional<Shipment> optional =
                shipmentRepository
                .findByTrackingNumber(trackingNumber);

        if(optional.isEmpty()) {
            throw new NoRecordFoundException(
                    "Tracking Number Not Found"
            );
        }

        ResponseStructure<Shipment>
        responseStructure = new ResponseStructure<>();

        responseStructure.setStatusCode(
                HttpStatus.OK.value());

        responseStructure.setMessage(
                "Shipment Found");

        responseStructure.setData(optional.get());

        return responseStructure;
    }

    
    
    // Update Shipment Status
    public ResponseStructure<Shipment>
    updateShipmentStatus(
            Integer shipmentId,
            ShipmentStatus status) {

        Optional<Shipment> optional =
                shipmentRepository.findById(
                        shipmentId
                );

        if(optional.isEmpty()) {
            throw new NoRecordFoundException(
                    "Shipment Id Not Found"
            );
        }

        Shipment shipment = optional.get();

        shipment.setStatus(status);

        Shipment updatedShipment =
                shipmentRepository.save(shipment);

        ResponseStructure<Shipment>
        responseStructure = new ResponseStructure<>();

        responseStructure.setStatusCode(
                HttpStatus.OK.value());

        responseStructure.setMessage(
                "Shipment Status Updated");

        responseStructure.setData(updatedShipment);

        return responseStructure;
    }

    
    
    // Assign Delivery Agent
    public ResponseStructure<Shipment>
    assignDeliveryAgent(
            Integer shipmentId,
            Integer agentId) {

        Optional<Shipment> shipment =
                shipmentRepository.findById(
                        shipmentId
                );

        if(shipment.isEmpty()) {
            throw new NoRecordFoundException(
                    "Shipment Id Not Found"
            );
        }

        Optional<DeliveryAgent> deliveryAgent =
                deliveryAgentRepository.findById(
                        agentId
                );

        if(deliveryAgent.isEmpty()) {
            throw new NoRecordFoundException(
                    "Delivery Agent Id Not Found"
            );
        }

        if(!deliveryAgent.get().getAvailability()) {
            throw new DuplicateValueException(
                    "Delivery Agent Not Available"
            );
        }

        shipment.get().setDeliveryAgent(
                deliveryAgent.get()
        );

        Shipment updatedShipment =
                shipmentRepository.save(
                        shipment.get()
                );

        ResponseStructure<Shipment>
        responseStructure = new ResponseStructure<>();

        responseStructure.setStatusCode(
                HttpStatus.OK.value());

        responseStructure.setMessage(
                "Delivery Agent Assigned");

        responseStructure.setData(updatedShipment);

        return responseStructure;
    }

    
    
    // Assign Warehouse
    public ResponseStructure<Shipment>
    assignWarehouse(
            Integer shipmentId,
            Integer warehouseId) {

        Optional<Shipment> shipment =
                shipmentRepository.findById(
                        shipmentId
                );

        if(shipment.isEmpty()) {
            throw new NoRecordFoundException(
                    "Shipment Id Not Found"
            );
        }

        Optional<Warehouse> warehouse =
                warehouseRepository.findById(
                        warehouseId
                );

        if(warehouse.isEmpty()) {
            throw new NoRecordFoundException(
                    "Warehouse Id Not Found"
            );
        }

        shipment.get().setWarehouse(
                warehouse.get()
        );

        Shipment updatedShipment =
                shipmentRepository.save(
                        shipment.get()
                );

        ResponseStructure<Shipment>
        responseStructure = new ResponseStructure<>();

        responseStructure.setStatusCode(
                HttpStatus.OK.value());

        responseStructure.setMessage(
                "Warehouse Assigned");

        responseStructure.setData(updatedShipment);

        return responseStructure;
    }

    
    
    // Delete Shipment
    public ResponseStructure<String>
    deleteShipment(Integer shipmentId) {

        Optional<Shipment> shipment =
                shipmentRepository.findById(
                        shipmentId
                );

        if(shipment.isEmpty()) {
            throw new NoRecordFoundException(
                    "Shipment Id Not Found"
            );
        }

        shipmentRepository.deleteById(shipmentId);

        ResponseStructure<String>
        responseStructure = new ResponseStructure<>();

        responseStructure.setStatusCode(
                HttpStatus.OK.value());

        responseStructure.setMessage(
                "Shipment Deleted Successfully");

        responseStructure.setData("Success");

        return responseStructure;
    }

    
    
    // Get Shipment By Customer
    public ResponseStructure<List<Shipment>>
    getShipmentByCustomer(Integer customerId) {

        List<Shipment> shipments =
                shipmentRepository.findByCustomerId(
                        customerId
                );

        if(shipments.isEmpty()) {
            throw new NoRecordFoundException(
                    "No Shipments Found For Customer"
            );
        }

        ResponseStructure<List<Shipment>>
        responseStructure = new ResponseStructure<>();

        responseStructure.setStatusCode(
                HttpStatus.OK.value());

        responseStructure.setMessage(
                "Shipments Found");

        responseStructure.setData(shipments);

        return responseStructure;
    }

    
    
    // Get Shipment By Warehouse
    public ResponseStructure<List<Shipment>>
    getShipmentByWarehouse(Integer warehouseId) {

        List<Shipment> shipments =
                shipmentRepository.findByWarehouseId(
                        warehouseId
                );

        if(shipments.isEmpty()) {
            throw new NoRecordFoundException(
                    "No Shipments Found In Warehouse"
            );
        }

        ResponseStructure<List<Shipment>>
        responseStructure = new ResponseStructure<>();

        responseStructure.setStatusCode(
                HttpStatus.OK.value());

        responseStructure.setMessage(
                "Shipments Found");

        responseStructure.setData(shipments);

        return responseStructure;
    }

    
    
    // Get Shipment By Delivery Agent
    public ResponseStructure<List<Shipment>>
    getShipmentByDeliveryAgent(Integer agentId) {

        List<Shipment> shipments =
                shipmentRepository
                .findByDeliveryAgentId(agentId);

        if(shipments.isEmpty()) {
            throw new NoRecordFoundException(
                    "No Shipments Found For Delivery Agent"
            );
        }

        ResponseStructure<List<Shipment>>
        responseStructure = new ResponseStructure<>();

        responseStructure.setStatusCode(
                HttpStatus.OK.value());

        responseStructure.setMessage(
                "Shipments Found");

        responseStructure.setData(shipments);

        return responseStructure;
    }

    
    
    // Get By Source And Destination
    public ResponseStructure<List<Shipment>>
    getBySourceAndDestination(
            String source,
            String destination) {

        List<Shipment> shipments =
                shipmentRepository
                .findBySourceAndDestination(
                        source,
                        destination
                );

        if(shipments.isEmpty()) {
            throw new NoRecordFoundException(
                    "No Shipments Found"
            );
        }

        ResponseStructure<List<Shipment>>
        responseStructure = new ResponseStructure<>();

        responseStructure.setStatusCode(
                HttpStatus.OK.value());

        responseStructure.setMessage(
                "Shipments Found");

        responseStructure.setData(shipments);

        return responseStructure;
    }

    
    
    // Get By Delivery Date
    public ResponseStructure<List<Shipment>>
    getByDeliveryDate(LocalDate deliveryDate) {

        List<Shipment> shipments =
                shipmentRepository
                .findByDeliveryDate(deliveryDate);

        if(shipments.isEmpty()) {
            throw new NoRecordFoundException(
                    "No Shipments Found"
            );
        }

        ResponseStructure<List<Shipment>>
        responseStructure = new ResponseStructure<>();

        responseStructure.setStatusCode(
                HttpStatus.OK.value());

        responseStructure.setMessage(
                "Shipments Found");

        responseStructure.setData(shipments);

        return responseStructure;
    }

    
    
    // Pagination + Sorting
    public ResponseStructure<Page<Shipment>>
    getShipmentByPaginationAndSorting(

            int pageNumber,
            int pageSize,
            String fieldName) {

        Page<Shipment> pages =
                shipmentRepository.findAll(
                        PageRequest.of(
                                pageNumber,
                                pageSize,
                                Sort.by(fieldName)
                                .ascending()
                        )
                );

        if(pages.isEmpty()) {
            throw new NoRecordFoundException(
                    "No Shipments Found"
            );
        }

        ResponseStructure<Page<Shipment>>
        responseStructure = new ResponseStructure<>();

        responseStructure.setStatusCode(
                HttpStatus.OK.value());

        responseStructure.setMessage(
                "Shipments Found");

        responseStructure.setData(pages);

        return responseStructure;
    }

}