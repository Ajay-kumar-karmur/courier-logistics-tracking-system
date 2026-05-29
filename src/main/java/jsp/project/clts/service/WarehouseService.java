package jsp.project.clts.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import jsp.project.clts.dto.ResponseStructure;
import jsp.project.clts.entity.Warehouse;
import jsp.project.clts.exception.DuplicateValueException;
import jsp.project.clts.exception.IdNotExistsException;
import jsp.project.clts.exception.NoRecordFoundException;
import jsp.project.clts.repository.WarehouseRepository;

@Service
public class WarehouseService {
	
	@Autowired
	private WarehouseRepository warehouseRepository;
	
//Create WareHouse
	public ResponseStructure<Warehouse> saveWarehouse(Warehouse warehouse) {

	    if(warehouse.getContact().length() != 10) {
	        throw new DuplicateValueException(
	                "Contact Number Must Contain Exactly 10 Digits"
	        );
	    }

	    if(warehouseRepository.existsByContact(warehouse.getContact())) {
	        throw new DuplicateValueException(
	                "Warehouse Contact Already Exists"
	        );
	    }

	    ResponseStructure<Warehouse> responseStructure =
	            new ResponseStructure<Warehouse>();

	    responseStructure.setStatusCode(HttpStatus.CREATED.value());
	    responseStructure.setMessage("Warehouse Saved Successfully");
	    responseStructure.setData(warehouseRepository.save(warehouse));

	    return responseStructure;
	}
	

	// Get All Warehouses
	public ResponseStructure<List<Warehouse>> findAllWarehouses() {

	    List<Warehouse> warehouses = warehouseRepository.findAll();

	    if(!warehouses.isEmpty()) {

	        ResponseStructure<List<Warehouse>> responseStructure =
	                new ResponseStructure<List<Warehouse>>();

	        responseStructure.setStatusCode(HttpStatus.OK.value());
	        responseStructure.setMessage("Warehouse Data Fetched Successfully");
	        responseStructure.setData(warehouses);

	        return responseStructure;
	    }
	    else {
	        throw new NoRecordFoundException(
	                "Warehouse Records Not Available"
	        );
	    }
	}

	// Get Warehouse By Id
	public ResponseStructure<Warehouse> findWarehouseById(Integer id) {

	    Optional<Warehouse> optional = warehouseRepository.findById(id);

	    if(optional.isPresent()) {

	        ResponseStructure<Warehouse> responseStructure =
	                new ResponseStructure<Warehouse>();

	        responseStructure.setStatusCode(HttpStatus.OK.value());
	        responseStructure.setMessage("Warehouse Found Successfully");
	        responseStructure.setData(optional.get());

	        return responseStructure;
	    }
	    else {
	        throw new NoRecordFoundException(
	                "Warehouse Id Not Found"
	        );
	    }
	}

	// Get Warehouse By Location
	public ResponseStructure<List<Warehouse>> findWarehouseByLocation(
	        String location) {

	    List<Warehouse> warehouses =
	            warehouseRepository.findWarehouseByLocation(location);

	    if(!warehouses.isEmpty()) {

	        ResponseStructure<List<Warehouse>> responseStructure =
	                new ResponseStructure<List<Warehouse>>();

	        responseStructure.setStatusCode(HttpStatus.OK.value());
	        responseStructure.setMessage("Warehouse Found Successfully");
	        responseStructure.setData(warehouses);

	        return responseStructure;
	    }
	    else {
	        throw new NoRecordFoundException(
	                "Warehouse Location Not Found"
	        );
	    }
	}


	// Get Warehouse By Capacity Greater Than
	public ResponseStructure<List<Warehouse>>
	findWarehouseByCapacityGreaterThan(Integer capacity) {

	    List<Warehouse> warehouses =
	            warehouseRepository
	            .findWarehouseByCapacityGreaterThan(capacity);

	    if(!warehouses.isEmpty()) {

	        ResponseStructure<List<Warehouse>> responseStructure =
	                new ResponseStructure<List<Warehouse>>();

	        responseStructure.setStatusCode(HttpStatus.OK.value());
	        responseStructure.setMessage("Warehouse Found Successfully");
	        responseStructure.setData(warehouses);

	        return responseStructure;
	    }
	    else {
	        throw new NoRecordFoundException(
	                "Warehouse Not Found"
	        );
	    }
	}
	
	// Update Warehouse
	public ResponseStructure<Warehouse> updateWarehouse(
	        Warehouse warehouse) {

	    if(warehouse.getId() == null) {
	        throw new IdNotExistsException(
	                "Warehouse Id Not Found"
	        );
	    }

	    Optional<Warehouse> optional =
	            warehouseRepository.findById(warehouse.getId());

	    if(optional.isPresent()) {

	        if(warehouse.getContact().length() != 10) {
	            throw new DuplicateValueException(
	                    "Contact Number Must Contain Exactly 10 Digits"
	            );
	        }

	        if(warehouseRepository.existsByContact(warehouse.getContact())
	                &&
	                !optional.get().getContact()
	                .equals(warehouse.getContact())) {

	            throw new DuplicateValueException(
	                    "Warehouse Contact Already Exists"
	            );
	        }

	        ResponseStructure<Warehouse> responseStructure =
	                new ResponseStructure<Warehouse>();

	        responseStructure.setStatusCode(HttpStatus.OK.value());
	        responseStructure.setMessage(
	                "Warehouse Updated Successfully"
	        );
	        responseStructure.setData(
	                warehouseRepository.save(warehouse)
	        );

	        return responseStructure;
	    }
	    else {
	        throw new IdNotExistsException(
	                "Warehouse Id Not Found"
	        );
	    }
	}
	// Delete Warehouse By Id
	public ResponseStructure<String> deleteWarehouseById(
	        Integer id) {

	    Optional<Warehouse> optional =
	            warehouseRepository.findById(id);

	    if(optional.isPresent()) {

	        if(warehouseRepository
	                .existsShipmentByWarehouseId(id) > 0) {

	            throw new DuplicateValueException(
	                    "Warehouse Has Shipments. Cannot Delete"
	            );
	        }

	        warehouseRepository.deleteById(id);

	        ResponseStructure<String> responseStructure =
	                new ResponseStructure<String>();

	        responseStructure.setStatusCode(HttpStatus.OK.value());
	        responseStructure.setMessage(
	                "Warehouse Deleted Successfully"
	        );
	        responseStructure.setData("Success");

	        return responseStructure;
	    }
	    else {
	        throw new IdNotExistsException(
	                "Warehouse Id Not Found"
	        );
	    }
	}
}
