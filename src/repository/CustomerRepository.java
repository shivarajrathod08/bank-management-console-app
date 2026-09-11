package repository;

import model.Customer;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class CustomerRepository {
    private final Map<String, Customer> customers = new HashMap<>();

    public void save(Customer customer){
        customers.put(customer.getCustomerId(), customer);
    }

    public Customer findById(String customerId){
        return customers.get(customerId);
    }

    public Collection<Customer> findAll(){
        return customers.values();
    }
}