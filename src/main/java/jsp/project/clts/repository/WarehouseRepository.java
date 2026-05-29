package jsp.project.clts.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import jsp.project.clts.entity.Warehouse;

public interface WarehouseRepository extends JpaRepository<Warehouse, Integer> {
	
	boolean existsByContact(String contact);
	// Get Warehouse By Location
	@Query("select w from Warehouse w where w.location = ?1")
	List<Warehouse> findWarehouseByLocation(String location);
	
	// Get Warehouse By Capacity Greater Than
	@Query("select w from Warehouse w where w.capacity > ?1")
	List<Warehouse> findWarehouseByCapacityGreaterThan(Integer capacity);
	
	// Check Shipment Exists In Warehouse
	@Query("select count(s) from Shipment s where s.warehouse.id = ?1")
	long existsShipmentByWarehouseId(Integer warehouseId);
}
