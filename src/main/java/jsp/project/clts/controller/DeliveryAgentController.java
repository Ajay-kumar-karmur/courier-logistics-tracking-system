package jsp.project.clts.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jsp.project.clts.dto.ResponseStructure;
import jsp.project.clts.entity.DeliveryAgent;
import jsp.project.clts.service.DeliveryAgentService;

@RestController
@RequestMapping("/delivery-agents")
public class DeliveryAgentController {

    @Autowired
    private DeliveryAgentService deliveryAgentService;

    
    
    // Create Delivery Agent
    @PostMapping
    public ResponseEntity<ResponseStructure<DeliveryAgent>>
    saveDeliveryAgent(
            @RequestBody DeliveryAgent deliveryAgent) {

        return new ResponseEntity<
                ResponseStructure<DeliveryAgent>>(
                deliveryAgentService
                .saveDeliveryAgent(deliveryAgent),
                HttpStatus.CREATED
        );
    }

    
    
    // Create Multiple Delivery Agents
    @PostMapping("/all")
    public ResponseEntity<
            ResponseStructure<List<DeliveryAgent>>>
    saveAllDeliveryAgents(
            @RequestBody
            List<DeliveryAgent> deliveryAgents) {

        return new ResponseEntity<
                ResponseStructure<List<DeliveryAgent>>>(
                deliveryAgentService
                .saveAllDeliveryAgents(deliveryAgents),
                HttpStatus.CREATED
        );
    }

    
    
    // Get Delivery Agent By Id
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<DeliveryAgent>>
    findDeliveryAgentById(
            @PathVariable Integer id) {

        return new ResponseEntity<
                ResponseStructure<DeliveryAgent>>(
                deliveryAgentService
                .findDeliveryAgentById(id),
                HttpStatus.OK
        );
    }

    
    
    // Get Delivery Agent By Vehicle Number
    @GetMapping("/vehicle/{vehicleNumber}")
    public ResponseEntity<ResponseStructure<DeliveryAgent>>
    findDeliveryAgentByVehicleNumber(
            @PathVariable String vehicleNumber) {

        return new ResponseEntity<
                ResponseStructure<DeliveryAgent>>(
                deliveryAgentService
                .findDeliveryAgentByVehicleNumber(
                        vehicleNumber
                ),
                HttpStatus.OK
        );
    }

    
    
    // Get Delivery Agent By Contact
    @GetMapping("/contact/{contact}")
    public ResponseEntity<ResponseStructure<DeliveryAgent>>
    findDeliveryAgentByContact(
            @PathVariable String contact) {

        return new ResponseEntity<
                ResponseStructure<DeliveryAgent>>(
                deliveryAgentService
                .findDeliveryAgentByContact(contact),
                HttpStatus.OK
        );
    }

    
    
    // Get Delivery Agent By Rating Greater Than
    @GetMapping("/rating/{rating}")
    public ResponseEntity<
            ResponseStructure<List<DeliveryAgent>>>
    findDeliveryAgentByRatingGreaterThan(
            @PathVariable Double rating) {

        return new ResponseEntity<
                ResponseStructure<List<DeliveryAgent>>>(
                deliveryAgentService
                .findDeliveryAgentByRatingGreaterThan(
                        rating
                ),
                HttpStatus.OK
        );
    }

    
    
    // Sort Delivery Agent By Rating Descending
    @GetMapping("/sort/rating")
    public ResponseEntity<
            ResponseStructure<List<DeliveryAgent>>>
    sortDeliveryAgentByRatingDescending() {

        return new ResponseEntity<
                ResponseStructure<List<DeliveryAgent>>>(
                deliveryAgentService
                .sortDeliveryAgentByRatingDescending(),
                HttpStatus.OK
        );
    }

    
    
    // Update Delivery Agent
    @PutMapping
    public ResponseEntity<ResponseStructure<DeliveryAgent>>
    updateDeliveryAgent(
            @RequestBody DeliveryAgent deliveryAgent) {

        return new ResponseEntity<
                ResponseStructure<DeliveryAgent>>(
                deliveryAgentService
                .updateDeliveryAgent(deliveryAgent),
                HttpStatus.OK
        );
    }

    
    
    // Delete Delivery Agent
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure<String>>
    deleteDeliveryAgentById(
            @PathVariable Integer id) {

        return new ResponseEntity<
                ResponseStructure<String>>(
                deliveryAgentService
                .deleteDeliveryAgentById(id),
                HttpStatus.OK
        );
    }

    
    
    // Update Delivery Agent Availability
    @PatchMapping("/{id}/{availability}")
    public ResponseEntity<ResponseStructure<DeliveryAgent>>
    updateAvailability(
            @PathVariable Integer id,
            @PathVariable boolean availability) {

        return new ResponseEntity<
                ResponseStructure<DeliveryAgent>>(
                deliveryAgentService
                .updateAvailability(id, availability),
                HttpStatus.OK
        );
    }

}