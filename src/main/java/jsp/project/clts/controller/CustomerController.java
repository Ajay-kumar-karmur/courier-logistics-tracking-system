package jsp.project.clts.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jsp.project.clts.dto.ResponseStructure;
import jsp.project.clts.entity.Customer;
import jsp.project.clts.service.CustomerService;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;
    
    
//create customer
    @PostMapping
    public ResponseEntity<ResponseStructure<Customer>> saveCustomer(@RequestBody Customer customer) {
        return new ResponseEntity<>(
                customerService.saveCustomer(customer),HttpStatus.CREATED
        );
    }
  

//multiple customer create
    @PostMapping("/all")
    public ResponseEntity<ResponseStructure<List<Customer>>> saveAllCustomers(@RequestBody List<Customer> customers) {
        return new ResponseEntity<ResponseStructure<List<Customer>>>(
                customerService.saveAllCustomers(customers),
                HttpStatus.CREATED
        );
    }


//Get BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Customer>> findCustomerById(@PathVariable Integer id) {
        return new ResponseEntity<ResponseStructure<Customer>>(
                customerService.findCustomerById(id),
                HttpStatus.OK
        );
    }
    

//Get BY Email
    @GetMapping("/email/{email}")
    public ResponseEntity<ResponseStructure<Customer>> findCustomerByEmail(@PathVariable String email) {
        return new ResponseEntity<ResponseStructure<Customer>>(
                customerService.findCustomerByEmail(email),
                HttpStatus.OK
        );
    }

    
//Update Customer
    @PutMapping
    public ResponseEntity<ResponseStructure<Customer>> updateCustomer(
            @RequestBody Customer customer) {

        return new ResponseEntity<ResponseStructure<Customer>>(
                customerService.updateCustomer(customer),
                HttpStatus.OK
        );
    }
    

//Delete Customer
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure<String>> deleteCustomerById(
            @PathVariable Integer id) {

        return new ResponseEntity<ResponseStructure<String>>(
                customerService.deleteCustomerById(id),
                HttpStatus.OK
        );
    }


//Get by Contact
    @GetMapping("/contact/{contact}")
    public ResponseEntity<ResponseStructure<Customer>> findCustomerByContact(
            @PathVariable String contact) {

        return new ResponseEntity<ResponseStructure<Customer>>(
                customerService.findCustomerByContact(contact),
                HttpStatus.OK
        );
    }
    
//Get by Pagination and Sorting
    @GetMapping("/pagination")
    public ResponseEntity<ResponseStructure<Page<Customer>>>
    getCustomerByPaginationAndSorting(

            @RequestParam int pageNumber,
            @RequestParam int pageSize,
            @RequestParam String fieldName) {

        return new ResponseEntity<ResponseStructure<Page<Customer>>>(
                customerService.getCustomerByPaginationAndSorting(
                        pageNumber,
                        pageSize,
                        fieldName
                ),
                HttpStatus.OK
        );
    }
    
}