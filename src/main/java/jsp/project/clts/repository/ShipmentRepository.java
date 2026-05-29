package jsp.project.clts.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import jsp.project.clts.entity.Shipment;

public interface ShipmentRepository
extends JpaRepository<Shipment, Integer>{

    Optional<Shipment> findByTrackingNumber(
            String trackingNumber
    );

    List<Shipment> findByCustomerId(
            Integer customerId
    );

    List<Shipment> findByWarehouseId(
            Integer warehouseId
    );

    List<Shipment> findByDeliveryAgentId(
            Integer agentId
    );

    List<Shipment> findBySourceAndDestination(
            String source,
            String destination
    );

    List<Shipment> findByDeliveryDate(
            LocalDate deliveryDate
    );

    Page<Shipment> findAll(Pageable pageable);

}