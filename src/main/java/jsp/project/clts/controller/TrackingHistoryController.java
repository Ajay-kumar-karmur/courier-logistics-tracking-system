package jsp.project.clts.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jsp.project.clts.dto.ResponseStructure;
import jsp.project.clts.entity.ShipmentStatus;
import jsp.project.clts.entity.TrackingHistory;
import jsp.project.clts.service.TrackingHistoryService;

@RestController
@RequestMapping("/tracking-history")
public class TrackingHistoryController {

    @Autowired
    private TrackingHistoryService
    trackingHistoryService;

    
    
    // Get All Tracking History
    @GetMapping
    public ResponseEntity<ResponseStructure<List<TrackingHistory>>>
    getAllTrackingHistory() {

        return new ResponseEntity<>(
                trackingHistoryService
                .getAllTrackingHistory(),
                HttpStatus.OK
        );
    }

    
    
    // Get Tracking History By Tracking Number
    @GetMapping("/tracking-number/{trackingNumber}")
    public ResponseEntity<ResponseStructure<List<TrackingHistory>>>
    getTrackingHistoryByTrackingNumber(
            @PathVariable String trackingNumber) {

        return new ResponseEntity<>(
                trackingHistoryService
                .getTrackingHistoryByTrackingNumber(
                        trackingNumber
                ),
                HttpStatus.OK
        );
    }

    
    
    // Get Tracking History By Shipment
    @GetMapping("/shipment/{shipmentId}")
    public ResponseEntity<ResponseStructure<List<TrackingHistory>>>
    getTrackingHistoryByShipment(
            @PathVariable Integer shipmentId) {

        return new ResponseEntity<>(
                trackingHistoryService
                .getTrackingHistoryByShipment(
                        shipmentId
                ),
                HttpStatus.OK
        );
    }

    
    
    // Get Tracking History By Status
    @GetMapping("/status/{status}")
    public ResponseEntity<ResponseStructure<List<TrackingHistory>>>
    getTrackingHistoryByStatus(
            @PathVariable ShipmentStatus status) {

        return new ResponseEntity<>(
                trackingHistoryService
                .getTrackingHistoryByStatus(
                        status
                ),
                HttpStatus.OK
        );
    }

    
    
    // Update Tracking History
    @PutMapping
    public ResponseEntity<ResponseStructure<TrackingHistory>>
    updateTrackingHistory(
            @RequestBody TrackingHistory trackingHistory) {

        return new ResponseEntity<>(
                trackingHistoryService
                .updateTrackingHistory(
                        trackingHistory
                ),
                HttpStatus.OK
        );
    }

    
    
    // Get Tracking History By Id
    // KEEP THIS LAST
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<TrackingHistory>>
    getTrackingHistoryById(
            @PathVariable Integer id) {

        return new ResponseEntity<>(
                trackingHistoryService
                .getTrackingHistoryById(id),
                HttpStatus.OK
        );
    }

}