package jsp.project.clts.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import jsp.project.clts.dto.ResponseStructure;
import jsp.project.clts.entity.PackageDetails;
import jsp.project.clts.exception.NoRecordFoundException;
import jsp.project.clts.repository.PackageDetailsRepository;

@Service
public class PackageDetailsService {

    @Autowired
    private PackageDetailsRepository packageDetailsRepository;

    
    
    // Get All Package Details
    public ResponseStructure<List<PackageDetails>>
    getAllPackageDetails() {

        List<PackageDetails> packageDetails =
                packageDetailsRepository.findAll();

        if(packageDetails.isEmpty()) {
            throw new NoRecordFoundException(
                    "No Package Details Found"
            );
        }

        ResponseStructure<List<PackageDetails>>
        responseStructure = new ResponseStructure<>();

        responseStructure.setStatusCode(
                HttpStatus.OK.value());

        responseStructure.setMessage(
                "Package Details Found");

        responseStructure.setData(packageDetails);

        return responseStructure;
    }

    
    
    // Get Package Details By Id
    public ResponseStructure<PackageDetails>
    getPackageDetailsById(Integer id) {

        Optional<PackageDetails> optional =
                packageDetailsRepository.findById(id);

        if(optional.isEmpty()) {
            throw new NoRecordFoundException(
                    "Package Details Id Not Found"
            );
        }

        ResponseStructure<PackageDetails>
        responseStructure = new ResponseStructure<>();

        responseStructure.setStatusCode(
                HttpStatus.OK.value());

        responseStructure.setMessage(
                "Package Details Found");

        responseStructure.setData(optional.get());

        return responseStructure;
    }

    
    
    // Get Package Details By Shipment
    public ResponseStructure<PackageDetails>
    getPackageDetailsByShipment(
            Integer shipmentId) {

        Optional<PackageDetails> optional =
                packageDetailsRepository
                .findByShipmentId(shipmentId);

        if(optional.isEmpty()) {
            throw new NoRecordFoundException(
                    "Package Details Not Found"
            );
        }

        ResponseStructure<PackageDetails>
        responseStructure = new ResponseStructure<>();

        responseStructure.setStatusCode(
                HttpStatus.OK.value());

        responseStructure.setMessage(
                "Package Details Found");

        responseStructure.setData(optional.get());

        return responseStructure;
    }

    
    
    // Update Package Details
    public ResponseStructure<PackageDetails>
    updatePackageDetails(
            PackageDetails packageDetails) {

        if(packageDetails.getId() == null) {
            throw new NoRecordFoundException(
                    "Package Details Id Not Found"
            );
        }

        Optional<PackageDetails> optional =
                packageDetailsRepository.findById(
                        packageDetails.getId()
                );

        if(optional.isEmpty()) {
            throw new NoRecordFoundException(
                    "Package Details Id Not Found"
            );
        }

        
        
        PackageDetails existingPackageDetails =
                optional.get();

        packageDetails.setShipment(
                existingPackageDetails.getShipment()
        );

        
        
        PackageDetails updatedPackageDetails =
                packageDetailsRepository.save(
                        packageDetails
                );

        ResponseStructure<PackageDetails>
        responseStructure = new ResponseStructure<>();

        responseStructure.setStatusCode(
                HttpStatus.OK.value());

        responseStructure.setMessage(
                "Package Details Updated Successfully");

        responseStructure.setData(updatedPackageDetails);

        return responseStructure;
    }

}