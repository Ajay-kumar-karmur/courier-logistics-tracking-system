package jsp.project.clts.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import jsp.project.clts.entity.PackageDetails;

public interface PackageDetailsRepository
extends JpaRepository<PackageDetails, Integer>{

    Optional<PackageDetails> findByShipmentId(
            Integer shipmentId
    );

}