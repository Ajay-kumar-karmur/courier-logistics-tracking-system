package jsp.project.clts.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import jsp.project.clts.dto.ResponseStructure;
import jsp.project.clts.entity.DeliveryAgent;
import jsp.project.clts.exception.DuplicateValueException;
import jsp.project.clts.exception.IdNotExistsException;
import jsp.project.clts.exception.NoRecordFoundException;
import jsp.project.clts.repository.DeliveryAgentRepository;

@Service
public class DeliveryAgentService {

    @Autowired
    private DeliveryAgentRepository deliveryAgentRepository;

    
    
    // Create Delivery Agent
    public ResponseStructure<DeliveryAgent> saveDeliveryAgent(
            DeliveryAgent deliveryAgent) {

        if(deliveryAgent.getContact().length() != 10) {
            throw new DuplicateValueException(
                    "Contact Number Must Contain Exactly 10 Digits"
            );
        }

        if(deliveryAgentRepository.existsByContact(
                deliveryAgent.getContact())) {

            throw new DuplicateValueException(
                    "Contact Already Exists"
            );
        }

        if(deliveryAgentRepository.existsByVehicleNumber(
                deliveryAgent.getVehicleNumber())) {

            throw new DuplicateValueException(
                    "Vehicle Number Already Exists"
            );
        }

        ResponseStructure<DeliveryAgent> responseStructure =
                new ResponseStructure<DeliveryAgent>();

        responseStructure.setStatusCode(
                HttpStatus.CREATED.value()
        );
        responseStructure.setMessage(
                "Delivery Agent Saved Successfully"
        );
        responseStructure.setData(
                deliveryAgentRepository.save(deliveryAgent)
        );

        return responseStructure;
    }

    
    
    // Create Multiple Delivery Agents
    public ResponseStructure<List<DeliveryAgent>>
    saveAllDeliveryAgents(
            List<DeliveryAgent> deliveryAgents) {

        for(DeliveryAgent deliveryAgent : deliveryAgents) {

            if(deliveryAgent.getContact().length() != 10) {
                throw new DuplicateValueException(
                        "Contact Number Must Contain Exactly 10 Digits"
                );
            }

            if(deliveryAgentRepository.existsByContact(
                    deliveryAgent.getContact())) {

                throw new DuplicateValueException(
                        "Contact Already Exists"
                );
            }

            if(deliveryAgentRepository.existsByVehicleNumber(
                    deliveryAgent.getVehicleNumber())) {

                throw new DuplicateValueException(
                        "Vehicle Number Already Exists"
                );
            }
        }

        ResponseStructure<List<DeliveryAgent>> responseStructure =
                new ResponseStructure<List<DeliveryAgent>>();

        responseStructure.setStatusCode(
                HttpStatus.CREATED.value()
        );
        responseStructure.setMessage(
                "Delivery Agents Saved Successfully"
        );
        responseStructure.setData(
                deliveryAgentRepository.saveAll(deliveryAgents)
        );

        return responseStructure;
    }

    
    
    // Get Delivery Agent By Id
    public ResponseStructure<DeliveryAgent>
    findDeliveryAgentById(Integer id) {

        Optional<DeliveryAgent> optional =
                deliveryAgentRepository.findById(id);

        if(optional.isPresent()) {

            ResponseStructure<DeliveryAgent> responseStructure =
                    new ResponseStructure<DeliveryAgent>();

            responseStructure.setStatusCode(
                    HttpStatus.OK.value()
            );
            responseStructure.setMessage(
                    "Delivery Agent Found Successfully"
            );
            responseStructure.setData(optional.get());

            return responseStructure;
        }
        else {
            throw new NoRecordFoundException(
                    "Delivery Agent Id Not Found"
            );
        }
    }

    
    
    // Get Delivery Agent By Vehicle Number
    public ResponseStructure<DeliveryAgent>
    findDeliveryAgentByVehicleNumber(
            String vehicleNumber) {

        Optional<DeliveryAgent> optional =
                deliveryAgentRepository
                .findDeliveryAgentByVehicleNumber(vehicleNumber);

        if(optional.isPresent()) {

            ResponseStructure<DeliveryAgent> responseStructure =
                    new ResponseStructure<DeliveryAgent>();

            responseStructure.setStatusCode(
                    HttpStatus.OK.value()
            );
            responseStructure.setMessage(
                    "Delivery Agent Found Successfully"
            );
            responseStructure.setData(optional.get());

            return responseStructure;
        }
        else {
            throw new NoRecordFoundException(
                    "Vehicle Number Not Found"
            );
        }
    }

    
    
    // Get Delivery Agent By Contact
    public ResponseStructure<DeliveryAgent>
    findDeliveryAgentByContact(String contact) {

        Optional<DeliveryAgent> optional =
                deliveryAgentRepository
                .findDeliveryAgentByContact(contact);

        if(optional.isPresent()) {

            ResponseStructure<DeliveryAgent> responseStructure =
                    new ResponseStructure<DeliveryAgent>();

            responseStructure.setStatusCode(
                    HttpStatus.OK.value()
            );
            responseStructure.setMessage(
                    "Delivery Agent Found Successfully"
            );
            responseStructure.setData(optional.get());

            return responseStructure;
        }
        else {
            throw new NoRecordFoundException(
                    "Contact Not Found"
            );
        }
    }

    
    
    // Get Delivery Agent By Rating Greater Than
    public ResponseStructure<List<DeliveryAgent>>
    findDeliveryAgentByRatingGreaterThan(
            Double rating) {

        List<DeliveryAgent> deliveryAgents =
                deliveryAgentRepository
                .findDeliveryAgentByRatingGreaterThan(
                        rating
                );

        if(!deliveryAgents.isEmpty()) {

            ResponseStructure<List<DeliveryAgent>>
            responseStructure =
                    new ResponseStructure<List<DeliveryAgent>>();

            responseStructure.setStatusCode(
                    HttpStatus.OK.value()
            );
            responseStructure.setMessage(
                    "Delivery Agents Found Successfully"
            );
            responseStructure.setData(deliveryAgents);

            return responseStructure;
        }
        else {
            throw new NoRecordFoundException(
                    "Delivery Agents Not Found"
            );
        }
    }

    
    
    // Sort Delivery Agent By Rating Descending
    public ResponseStructure<List<DeliveryAgent>>
    sortDeliveryAgentByRatingDescending() {

        List<DeliveryAgent> deliveryAgents =
                deliveryAgentRepository.findAll(
                        Sort.by("rating").descending()
                );

        if(!deliveryAgents.isEmpty()) {

            ResponseStructure<List<DeliveryAgent>>
            responseStructure =
                    new ResponseStructure<List<DeliveryAgent>>();

            responseStructure.setStatusCode(
                    HttpStatus.OK.value()
            );
            responseStructure.setMessage(
                    "Delivery Agents Sorted Successfully"
            );
            responseStructure.setData(deliveryAgents);

            return responseStructure;
        }
        else {
            throw new NoRecordFoundException(
                    "Delivery Agents Not Found"
            );
        }
    }

    
    
    // Update Delivery Agent
    public ResponseStructure<DeliveryAgent>
    updateDeliveryAgent(
            DeliveryAgent deliveryAgent) {

        if(deliveryAgent.getId() == null) {
            throw new IdNotExistsException(
                    "Delivery Agent Id Not Found"
            );
        }

        Optional<DeliveryAgent> optional =
                deliveryAgentRepository
                .findById(deliveryAgent.getId());

        if(optional.isPresent()) {

            if(deliveryAgent.getContact().length() != 10) {
                throw new DuplicateValueException(
                        "Contact Number Must Contain Exactly 10 Digits"
                );
            }

            if(deliveryAgentRepository.existsByContact(
                    deliveryAgent.getContact())
                    &&
                    !optional.get().getContact()
                    .equals(deliveryAgent.getContact())) {

                throw new DuplicateValueException(
                        "Contact Already Exists"
                );
            }

            if(deliveryAgentRepository.existsByVehicleNumber(
                    deliveryAgent.getVehicleNumber())
                    &&
                    !optional.get().getVehicleNumber()
                    .equals(deliveryAgent.getVehicleNumber())) {

                throw new DuplicateValueException(
                        "Vehicle Number Already Exists"
                );
            }

            ResponseStructure<DeliveryAgent>
            responseStructure =
                    new ResponseStructure<DeliveryAgent>();

            responseStructure.setStatusCode(
                    HttpStatus.OK.value()
            );
            responseStructure.setMessage(
                    "Delivery Agent Updated Successfully"
            );
            responseStructure.setData(
                    deliveryAgentRepository.save(deliveryAgent)
            );

            return responseStructure;
        }
        else {
            throw new IdNotExistsException(
                    "Delivery Agent Id Not Found"
            );
        }
    }

    
    
    // Delete Delivery Agent
    public ResponseStructure<String>
    deleteDeliveryAgentById(Integer id) {

        Optional<DeliveryAgent> optional =
                deliveryAgentRepository.findById(id);

        if(optional.isPresent()) {

            if(deliveryAgentRepository
                    .existsShipmentByDeliveryAgentId(id) > 0) {

                throw new DuplicateValueException(
                        "Delivery Agent Has Shipments. Cannot Delete"
                );
            }

            deliveryAgentRepository.deleteById(id);

            ResponseStructure<String> responseStructure =
                    new ResponseStructure<String>();

            responseStructure.setStatusCode(
                    HttpStatus.OK.value()
            );
            responseStructure.setMessage(
                    "Delivery Agent Deleted Successfully"
            );
            responseStructure.setData("Success");

            return responseStructure;
        }
        else {
            throw new IdNotExistsException(
                    "Delivery Agent Id Not Found"
            );
        }
    }

    
    
    // Update Delivery Agent Availability
    public ResponseStructure<DeliveryAgent>
    updateAvailability(Integer id,
            boolean availability) {

        Optional<DeliveryAgent> optional =
                deliveryAgentRepository.findById(id);

        if(optional.isPresent()) {

            DeliveryAgent deliveryAgent = optional.get();

            deliveryAgent.setAvailability(
                    availability
            );

            ResponseStructure<DeliveryAgent>
            responseStructure =
                    new ResponseStructure<DeliveryAgent>();

            responseStructure.setStatusCode(
                    HttpStatus.OK.value()
            );
            responseStructure.setMessage(
                    "Availability Updated Successfully"
            );
            responseStructure.setData(
                    deliveryAgentRepository.save(deliveryAgent)
            );

            return responseStructure;
        }
        else {
            throw new IdNotExistsException(
                    "Delivery Agent Id Not Found"
            );
        }
    }

}