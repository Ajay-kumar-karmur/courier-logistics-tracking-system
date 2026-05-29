package jsp.project.clts.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jsp.project.clts.dto.ResponseStructure;
import jsp.project.clts.entity.PackageDetails;
import jsp.project.clts.service.PackageDetailsService;

@RestController
@RequestMapping("/package-details")
public class PackageDetailsController {

    @Autowired
    private PackageDetailsService packageDetailsService;

    
    
    // Get All Package Details
    @GetMapping
    public ResponseEntity<ResponseStructure<List<PackageDetails>>>
    getAllPackageDetails() {

        return new ResponseEntity<>(
                packageDetailsService
                .getAllPackageDetails(),
                HttpStatus.OK
        );
    }

    
    
    // Get Package Details By Shipment
    @GetMapping("/shipment/{shipmentId}")
    public ResponseEntity<ResponseStructure<PackageDetails>>
    getPackageDetailsByShipment(
            @PathVariable Integer shipmentId) {

        return new ResponseEntity<>(
                packageDetailsService
                .getPackageDetailsByShipment(
                        shipmentId
                ),
                HttpStatus.OK
        );
    }

    
    
    // Update Package Details
    @PutMapping
    public ResponseEntity<ResponseStructure<PackageDetails>>
    updatePackageDetails(
            @RequestBody PackageDetails packageDetails) {

        return new ResponseEntity<>(
                packageDetailsService
                .updatePackageDetails(
                        packageDetails
                ),
                HttpStatus.OK
        );
    }

    
    
    // Get Package Details By Id
    // KEEP THIS LAST
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<PackageDetails>>
    getPackageDetailsById(
            @PathVariable Integer id) {

        return new ResponseEntity<>(
                packageDetailsService
                .getPackageDetailsById(id),
                HttpStatus.OK
        );
    }

}