package jsp.project.clts.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import jsp.project.clts.entity.ShipmentStatus;
import jsp.project.clts.entity.TrackingHistory;

public interface TrackingHistoryRepository
extends JpaRepository<TrackingHistory, Integer>{

    List<TrackingHistory>
    findByShipmentTrackingNumber(
            String trackingNumber
    );

    List<TrackingHistory>
    findByShipmentId(
            Integer shipmentId
    );

    List<TrackingHistory>
    findByStatus(
            ShipmentStatus status
    );

}