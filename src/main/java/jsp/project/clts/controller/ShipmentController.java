package jsp.project.clts.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jsp.project.clts.dto.ResponseStructure;
import jsp.project.clts.entity.Shipment;
import jsp.project.clts.entity.ShipmentStatus;
import jsp.project.clts.service.ShipmentService;

@RestController
@RequestMapping("/shipments")
public class ShipmentController {

    @Autowired
    private ShipmentService shipmentService;

    
    
    // Create Shipment
    @PostMapping
    public ResponseEntity<ResponseStructure<Shipment>>
    saveShipment(@RequestBody Shipment shipment) {

        return new ResponseEntity<>(
                shipmentService.saveShipment(shipment),
                HttpStatus.CREATED
        );
    }

    
    
    // Get All Shipments
    @GetMapping
    public ResponseEntity<ResponseStructure<List<Shipment>>>
    getAllShipments() {

        return new ResponseEntity<>(
                shipmentService.getAllShipments(),
                HttpStatus.OK
        );
    }

    
    
    // Get Shipment By Tracking Number
    @GetMapping("/tracking/{trackingNumber}")
    public ResponseEntity<ResponseStructure<Shipment>>
    getShipmentByTrackingNumber(
            @PathVariable String trackingNumber) {

        return new ResponseEntity<>(
                shipmentService.getShipmentByTrackingNumber(
                        trackingNumber
                ),
                HttpStatus.OK
        );
    }

    
    
    // Get Shipment By Customer
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<ResponseStructure<List<Shipment>>>
    getShipmentByCustomer(
            @PathVariable Integer customerId) {

        return new ResponseEntity<>(
                shipmentService.getShipmentByCustomer(
                        customerId
                ),
                HttpStatus.OK
        );
    }

    
    
    // Get Shipment By Warehouse
    @GetMapping("/warehouse/{warehouseId}")
    public ResponseEntity<ResponseStructure<List<Shipment>>>
    getShipmentByWarehouse(
            @PathVariable Integer warehouseId) {

        return new ResponseEntity<>(
                shipmentService.getShipmentByWarehouse(
                        warehouseId
                ),
                HttpStatus.OK
        );
    }

    
    
    // Get Shipment By Delivery Agent
    @GetMapping("/delivery-agent/{agentId}")
    public ResponseEntity<ResponseStructure<List<Shipment>>>
    getShipmentByDeliveryAgent(
            @PathVariable Integer agentId) {

        return new ResponseEntity<>(
                shipmentService.getShipmentByDeliveryAgent(
                        agentId
                ),
                HttpStatus.OK
        );
    }

    
    
    // Get By Source And Destination
    @GetMapping("/source/{source}/destination/{destination}")
    public ResponseEntity<ResponseStructure<List<Shipment>>>
    getBySourceAndDestination(

            @PathVariable String source,

            @PathVariable String destination) {

        return new ResponseEntity<>(
                shipmentService.getBySourceAndDestination(
                        source,
                        destination
                ),
                HttpStatus.OK
        );
    }

    
    
    // Get By Delivery Date
    @GetMapping("/delivery-date/{deliveryDate}")
    public ResponseEntity<ResponseStructure<List<Shipment>>>
    getByDeliveryDate(
            @PathVariable LocalDate deliveryDate) {

        return new ResponseEntity<>(
                shipmentService.getByDeliveryDate(
                        deliveryDate
                ),
                HttpStatus.OK
        );
    }

    
    
    // Pagination + Sorting
    @GetMapping("/pagination")
    public ResponseEntity<ResponseStructure<Page<Shipment>>>
    getShipmentByPaginationAndSorting(

            @RequestParam int pageNumber,

            @RequestParam int pageSize,

            @RequestParam String fieldName) {

        return new ResponseEntity<>(
                shipmentService
                .getShipmentByPaginationAndSorting(
                        pageNumber,
                        pageSize,
                        fieldName
                ),
                HttpStatus.OK
        );
    }

    
    
    // Update Shipment Status
    @PatchMapping("/{shipmentId}/{status}")
    public ResponseEntity<ResponseStructure<Shipment>>
    updateShipmentStatus(

            @PathVariable Integer shipmentId,

            @PathVariable ShipmentStatus status) {

        return new ResponseEntity<>(
                shipmentService.updateShipmentStatus(
                        shipmentId,
                        status
                ),
                HttpStatus.OK
        );
    }

    
    
    // Assign Delivery Agent
    @PatchMapping("/{shipmentId}/delivery-agent/{agentId}")
    public ResponseEntity<ResponseStructure<Shipment>>
    assignDeliveryAgent(

            @PathVariable Integer shipmentId,

            @PathVariable Integer agentId) {

        return new ResponseEntity<>(
                shipmentService.assignDeliveryAgent(
                        shipmentId,
                        agentId
                ),
                HttpStatus.OK
        );
    }

    
    
    // Assign Warehouse
    @PatchMapping("/{shipmentId}/warehouse/{warehouseId}")
    public ResponseEntity<ResponseStructure<Shipment>>
    assignWarehouse(

            @PathVariable Integer shipmentId,

            @PathVariable Integer warehouseId) {

        return new ResponseEntity<>(
                shipmentService.assignWarehouse(
                        shipmentId,
                        warehouseId
                ),
                HttpStatus.OK
        );
    }

    
    
    // Delete Shipment
    @DeleteMapping("/{shipmentId}")
    public ResponseEntity<ResponseStructure<String>>
    deleteShipment(
            @PathVariable Integer shipmentId) {

        return new ResponseEntity<>(
                shipmentService.deleteShipment(
                        shipmentId
                ),
                HttpStatus.OK
        );
    }

    
    
    // Get Shipment By Id
    // KEEP THIS LAST
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Shipment>>
    getShipmentById(
            @PathVariable Integer id) {

        return new ResponseEntity<>(
                shipmentService.getShipmentById(id),
                HttpStatus.OK
        );
    }

}