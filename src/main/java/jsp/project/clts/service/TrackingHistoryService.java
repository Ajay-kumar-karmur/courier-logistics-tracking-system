package jsp.project.clts.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import jsp.project.clts.dto.ResponseStructure;
import jsp.project.clts.entity.ShipmentStatus;
import jsp.project.clts.entity.TrackingHistory;
import jsp.project.clts.exception.NoRecordFoundException;
import jsp.project.clts.repository.TrackingHistoryRepository;

@Service
public class TrackingHistoryService {

    @Autowired
    private TrackingHistoryRepository
    trackingHistoryRepository;

    
    
    // Get All Tracking History
    public ResponseStructure<List<TrackingHistory>>
    getAllTrackingHistory() {

        List<TrackingHistory> trackingHistories =
                trackingHistoryRepository.findAll();

        if(trackingHistories.isEmpty()) {
            throw new NoRecordFoundException(
                    "No Tracking History Found"
            );
        }

        ResponseStructure<List<TrackingHistory>>
        responseStructure = new ResponseStructure<>();

        responseStructure.setStatusCode(
                HttpStatus.OK.value());

        responseStructure.setMessage(
                "Tracking History Found");

        responseStructure.setData(
                trackingHistories
        );

        return responseStructure;
    }

    
    
    // Get Tracking History By Id
    public ResponseStructure<TrackingHistory>
    getTrackingHistoryById(Integer id) {

        Optional<TrackingHistory> optional =
                trackingHistoryRepository.findById(id);

        if(optional.isEmpty()) {
            throw new NoRecordFoundException(
                    "Tracking History Id Not Found"
            );
        }

        ResponseStructure<TrackingHistory>
        responseStructure = new ResponseStructure<>();

        responseStructure.setStatusCode(
                HttpStatus.OK.value());

        responseStructure.setMessage(
                "Tracking History Found");

        responseStructure.setData(
                optional.get()
        );

        return responseStructure;
    }

    
    
    // Get Tracking History By Tracking Number
    public ResponseStructure<List<TrackingHistory>>
    getTrackingHistoryByTrackingNumber(
            String trackingNumber) {

        List<TrackingHistory> trackingHistories =
                trackingHistoryRepository
                .findByShipmentTrackingNumber(
                        trackingNumber
                );

        if(trackingHistories.isEmpty()) {
            throw new NoRecordFoundException(
                    "Tracking Number Not Found"
            );
        }

        ResponseStructure<List<TrackingHistory>>
        responseStructure = new ResponseStructure<>();

        responseStructure.setStatusCode(
                HttpStatus.OK.value());

        responseStructure.setMessage(
                "Tracking History Found");

        responseStructure.setData(
                trackingHistories
        );

        return responseStructure;
    }

    
    
    // Get Tracking History By Shipment
    public ResponseStructure<List<TrackingHistory>>
    getTrackingHistoryByShipment(
            Integer shipmentId) {

        List<TrackingHistory> trackingHistories =
                trackingHistoryRepository
                .findByShipmentId(shipmentId);

        if(trackingHistories.isEmpty()) {
            throw new NoRecordFoundException(
                    "Tracking History Not Found"
            );
        }

        ResponseStructure<List<TrackingHistory>>
        responseStructure = new ResponseStructure<>();

        responseStructure.setStatusCode(
                HttpStatus.OK.value());

        responseStructure.setMessage(
                "Tracking History Found");

        responseStructure.setData(
                trackingHistories
        );

        return responseStructure;
    }

    
    
    // Get Tracking History By Status
    public ResponseStructure<List<TrackingHistory>>
    getTrackingHistoryByStatus(
            ShipmentStatus status) {

        List<TrackingHistory> trackingHistories =
                trackingHistoryRepository
                .findByStatus(status);

        if(trackingHistories.isEmpty()) {
            throw new NoRecordFoundException(
                    "Tracking History Not Found"
            );
        }

        ResponseStructure<List<TrackingHistory>>
        responseStructure = new ResponseStructure<>();

        responseStructure.setStatusCode(
                HttpStatus.OK.value());

        responseStructure.setMessage(
                "Tracking History Found");

        responseStructure.setData(
                trackingHistories
        );

        return responseStructure;
    }

    
    
    // Update Tracking History
    public ResponseStructure<TrackingHistory>
    updateTrackingHistory(
            TrackingHistory trackingHistory) {

        if(trackingHistory.getId() == null) {
            throw new NoRecordFoundException(
                    "Tracking History Id Not Found"
            );
        }

        Optional<TrackingHistory> optional =
                trackingHistoryRepository.findById(
                        trackingHistory.getId()
                );

        if(optional.isEmpty()) {
            throw new NoRecordFoundException(
                    "Tracking History Id Not Found"
            );
        }
        
        TrackingHistory existingTrackingHistory =
                optional.get();

        trackingHistory.setShipment(
                existingTrackingHistory.getShipment()
        );

        
        
        TrackingHistory updatedTrackingHistory =
                trackingHistoryRepository.save(
                        trackingHistory
                );

        ResponseStructure<TrackingHistory>
        responseStructure = new ResponseStructure<>();

        responseStructure.setStatusCode(
                HttpStatus.OK.value());

        responseStructure.setMessage(
                "Tracking History Updated Successfully");

        responseStructure.setData(
                updatedTrackingHistory
        );

        return responseStructure;
    }

}