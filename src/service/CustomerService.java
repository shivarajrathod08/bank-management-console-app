package service;

import util.CustomerIdGenerator;
import repository.CustomerRepository;
import model.Customer;

import java.time.LocalDate;

public class CustomerService {

    CustomerIdGenerator customerIdGenerator;
    CustomerRepository customerRepository;
    public CustomerService(CustomerIdGenerator customerIdGenerator,
                           CustomerRepository customerRepository){
        this.customerIdGenerator = customerIdGenerator;
        this.customerRepository = customerRepository;

    }


    public void createCustomer(String fullName,
                               LocalDate dateOfBirth,
                               String parentOrGuardianName,
                               String phoneNumber,
                               String address
                                ){
       String customerId = customerIdGenerator.generate();
       Customer customer = new Customer(
                                        customerId,
                                        fullName,
                                        dateOfBirth,
                                        parentOrGuardianName,
                                        phoneNumber,
                                        address);

       customerRepository.save(customer);
    }
}
