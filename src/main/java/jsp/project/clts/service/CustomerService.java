package jsp.project.clts.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import jsp.project.clts.dto.ResponseStructure;
import jsp.project.clts.entity.Customer;
import jsp.project.clts.exception.DuplicateValueException;
import jsp.project.clts.exception.IdNotExistsException;
import jsp.project.clts.exception.NoRecordFoundException;
import jsp.project.clts.repository.CustomerRepository;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;
    
    
//create customer
    public ResponseStructure<Customer> saveCustomer(Customer customer) {

        if(customer.getContact().length() != 10) {
            throw new DuplicateValueException(
                    "Contact Number Must Contain Exactly 10 Digits"
            );
        }

        if(customerRepository.existsByContact(customer.getContact())) {
            throw new DuplicateValueException(
                    "Contact Number Already Exists"
            );
        }

        ResponseStructure<Customer> responseStructure = new ResponseStructure<>();

        responseStructure.setStatusCode(HttpStatus.CREATED.value());
        responseStructure.setMessage("Customer Saved Successfully");
        responseStructure.setData(customerRepository.save(customer));

        return responseStructure;
    }
    
//save multiple customer
    public ResponseStructure<List<Customer>> saveAllCustomers(List<Customer> customers) {

        for(Customer customer : customers) {

            if(customer.getContact().length() != 10) {
                throw new DuplicateValueException(
                        "Contact Number Must Contain Exactly 10 Digits"
                );
            }

            if(customerRepository.existsByContact(customer.getContact())) {
                throw new DuplicateValueException(
                        "Contact Number Already Exists : " + customer.getContact()
                );
            }
        }

        ResponseStructure<List<Customer>> responseStructure = new ResponseStructure<>();

        responseStructure.setStatusCode(HttpStatus.CREATED.value());
        responseStructure.setMessage("All Customers Saved Successfully");
        responseStructure.setData(customerRepository.saveAll(customers));

        return responseStructure;
    }

//Get by ID
    public ResponseStructure<Customer> findCustomerById(Integer id) {

        Optional<Customer> optional = customerRepository.findById(id);

        if(optional.isEmpty()) {
            throw new NoRecordFoundException("Customer Id Not Found");
        }

        ResponseStructure<Customer> responseStructure = new ResponseStructure<>();

        responseStructure.setStatusCode(HttpStatus.OK.value());
        responseStructure.setMessage("Customer Found Successfully");
        responseStructure.setData(optional.get());

        return responseStructure;
    }
    

//Get By Email
    public ResponseStructure<Customer> findCustomerByEmail(String email) {

        Optional<Customer> optional = customerRepository.findCustomerByEmail(email);

        if(optional.isEmpty()) {
            throw new NoRecordFoundException("Customer Email Not Found");
        }

        ResponseStructure<Customer> responseStructure = new ResponseStructure<>();

        responseStructure.setStatusCode(HttpStatus.OK.value());
        responseStructure.setMessage("Customer Found Successfully");
        responseStructure.setData(optional.get());

        return responseStructure;
    }

//update customer
    public ResponseStructure<Customer> updateCustomer(Customer customer) {

        if(customer.getId() == null) {
            throw new IdNotExistsException("Customer Id Not Found");
        }

        Optional<Customer> optional = customerRepository.findById(customer.getId());

        if(optional.isPresent()) {

            if(customer.getContact().length() != 10) {
                throw new DuplicateValueException(
                        "Contact Number Must Contain Exactly 10 Digits"
                );
            }

            Optional<Customer> existingCustomer =customerRepository.findCustomerByEmail(customer.getEmail());

            if(existingCustomer.isPresent()
                    && existingCustomer.get().getId() != customer.getId()) {

                throw new DuplicateValueException(
                        "Email Already Exists"
                );
            }

            if(customerRepository.existsByContact(customer.getContact())
                    && !optional.get().getContact().equals(customer.getContact())) {

                throw new DuplicateValueException(
                        "Contact Number Already Exists"
                );
            }

            ResponseStructure<Customer> responseStructure =
                    new ResponseStructure<Customer>();

            responseStructure.setStatusCode(HttpStatus.OK.value());
            responseStructure.setMessage("Customer Updated Successfully");
            responseStructure.setData(customerRepository.save(customer));

            return responseStructure;
        }
        else {
            throw new IdNotExistsException("Customer Id Not Found");
        }
    }
    

//Delete Customer
    public ResponseStructure<String> deleteCustomerById(Integer id) {

        Optional<Customer> optional = customerRepository.findById(id);

        if(optional.isPresent()) {

            if(customerRepository.existsActiveShipmentByCustomerId(id) > 0) {
                throw new DuplicateValueException(
                        "Customer Has Active Shipments. Cannot Delete"
                );
            }

            customerRepository.deleteById(id);

            ResponseStructure<String> responseStructure =
                    new ResponseStructure<String>();

            responseStructure.setStatusCode(HttpStatus.OK.value());
            responseStructure.setMessage("Customer Deleted Successfully");
            responseStructure.setData("Success");

            return responseStructure;
        }
        else {
            throw new IdNotExistsException("Customer Id Not Found");
        }
    }


//Get By Contact
    public ResponseStructure<Customer> findCustomerByContact(String contact) {

        Optional<Customer> optional =
                customerRepository.findCustomerByContact(contact);

        if(optional.isPresent()) {

            ResponseStructure<Customer> responseStructure =
                    new ResponseStructure<Customer>();

            responseStructure.setStatusCode(HttpStatus.OK.value());
            responseStructure.setMessage("Customer Found Successfully");
            responseStructure.setData(optional.get());

            return responseStructure;
        }
        else {
            throw new NoRecordFoundException(
                    "Customer Contact Not Found"
            );
        }
    }

    
//Get by Sorting and pagination
    public ResponseStructure<Page<Customer>> getCustomerByPaginationAndSorting(
            int pageNumber,
            int pageSize,
            String fieldName) {

        Page<Customer> pages = customerRepository.findAll(
                PageRequest.of(
                        pageNumber,
                        pageSize,
                        Sort.by(fieldName).ascending()
                )
        );

        if(!pages.isEmpty()) {

            ResponseStructure<Page<Customer>> responseStructure =
                    new ResponseStructure<Page<Customer>>();

            responseStructure.setStatusCode(HttpStatus.OK.value());
            responseStructure.setMessage("Customer Data Fetched Successfully");
            responseStructure.setData(pages);

            return responseStructure;
        }
        else {
            throw new NoRecordFoundException(
                    "Customer Records Not Available"
            );
        }
    }
}