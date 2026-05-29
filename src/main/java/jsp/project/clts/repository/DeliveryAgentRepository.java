package jsp.project.clts.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import jsp.project.clts.entity.DeliveryAgent;

public interface DeliveryAgentRepository
        extends JpaRepository<DeliveryAgent, Integer> {

    boolean existsByContact(String contact);

    boolean existsByVehicleNumber(String vehicleNumber);

    @Query("select d from DeliveryAgent d where d.contact = ?1")
    Optional<DeliveryAgent> findDeliveryAgentByContact(
            String contact
    );

    @Query("select d from DeliveryAgent d where d.vehicleNumber = ?1")
    Optional<DeliveryAgent> findDeliveryAgentByVehicleNumber(
            String vehicleNumber
    );

    @Query("select d from DeliveryAgent d where d.rating > ?1")
    List<DeliveryAgent> findDeliveryAgentByRatingGreaterThan(
            Double rating
    );

    @Query("select count(s) from Shipment s where s.deliveryAgent.id = ?1")
    long existsShipmentByDeliveryAgentId(Integer id);

}