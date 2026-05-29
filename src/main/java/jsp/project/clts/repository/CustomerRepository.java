package jsp.project.clts.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import jsp.project.clts.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
	boolean existsByContact(String contact);
	
	@Query("select c from Customer c where c.email = ?1")
	Optional<Customer> findCustomerByEmail(String email);
	
	@Query("select count(s) from Shipment s where s.customer.id = ?1 and s.status != 'DELIVERED'")
	long existsActiveShipmentByCustomerId(Integer customerId);
	
	@Query("select c from Customer c where c.contact = ?1")
	Optional<Customer> findCustomerByContact(String contact);
}