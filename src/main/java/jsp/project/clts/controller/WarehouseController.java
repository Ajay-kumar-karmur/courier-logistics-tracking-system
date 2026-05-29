package jsp.project.clts.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jsp.project.clts.dto.ResponseStructure;
import jsp.project.clts.entity.Warehouse;
import jsp.project.clts.service.WarehouseService;

@RestController
@RequestMapping("/warehouses")
public class WarehouseController {

    @Autowired
    private WarehouseService warehouseService;
    

//Create ware house
    @PostMapping
    public ResponseEntity<ResponseStructure<Warehouse>> saveWarehouse(
            @RequestBody Warehouse warehouse) {

        return new ResponseEntity<ResponseStructure<Warehouse>>(
                warehouseService.saveWarehouse(warehouse),
                HttpStatus.CREATED
        );
    }
 

 // Get All Warehouses
    @GetMapping
    public ResponseEntity<ResponseStructure<List<Warehouse>>> findAllWarehouses() {

        return new ResponseEntity<ResponseStructure<List<Warehouse>>>(
                warehouseService.findAllWarehouses(),
                HttpStatus.OK
        );
    }
  

 // Get Warehouse By Id
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Warehouse>> findWarehouseById(
            @PathVariable Integer id) {

        return new ResponseEntity<ResponseStructure<Warehouse>>(
                warehouseService.findWarehouseById(id),
                HttpStatus.OK
        );
    }


 // Get Warehouse By Location
    @GetMapping("/location/{location}")
    public ResponseEntity<ResponseStructure<List<Warehouse>>> findWarehouseByLocation(
            @PathVariable String location) {

        return new ResponseEntity<ResponseStructure<List<Warehouse>>>(
                warehouseService.findWarehouseByLocation(location),
                HttpStatus.OK
        );
    } 
    

 // Get Warehouse By Capacity Greater Than
    @GetMapping("/capacity/{capacity}")
    public ResponseEntity<ResponseStructure<List<Warehouse>>>
    findWarehouseByCapacityGreaterThan(
            @PathVariable Integer capacity) {

        return new ResponseEntity<ResponseStructure<List<Warehouse>>>(
                warehouseService.findWarehouseByCapacityGreaterThan(capacity),
                HttpStatus.OK
        );
    }
 // Update Warehouse
    @PutMapping
    public ResponseEntity<ResponseStructure<Warehouse>> updateWarehouse(
            @RequestBody Warehouse warehouse) {

        return new ResponseEntity<ResponseStructure<Warehouse>>(
                warehouseService.updateWarehouse(warehouse),
                HttpStatus.OK
        );
    }
 // Delete Warehouse By Id
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure<String>> deleteWarehouseById(
            @PathVariable Integer id) {

        return new ResponseEntity<ResponseStructure<String>>(
                warehouseService.deleteWarehouseById(id),
                HttpStatus.OK
        );
    }

}