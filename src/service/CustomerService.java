package service;

import util.CustomerIdGenerator;
import repository.CustomerRepository;
import model.Customer;

import java.time.LocalDate;
import java.util.Collection;

public class CustomerService {

    private final CustomerIdGenerator customerIdGenerator;
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerIdGenerator customerIdGenerator,
                           CustomerRepository customerRepository){
        this.customerIdGenerator = customerIdGenerator;
        this.customerRepository = customerRepository;

    }


    public Customer createCustomer(String fullName,
                               LocalDate dateOfBirth,
                               String parentOrGuardianName,
                               String phoneNumber,
                               String address
                                ){

        if(fullName == null || fullName.isBlank()){
            throw new IllegalArgumentException("Full name is required");
        }
            String customerId = customerIdGenerator.generate();
            Customer customer = new Customer(
                    customerId,
                    fullName,
                    dateOfBirth,
                    parentOrGuardianName,
                    phoneNumber,
                    address);

            customerRepository.save(customer);

            return customer;
    }

    public Customer findCustomer(String customerId){
        return customerRepository.findById(customerId);
    }

    public Collection<Customer> findAllCustomers(){
        return customerRepository.findAll();
    }
}
