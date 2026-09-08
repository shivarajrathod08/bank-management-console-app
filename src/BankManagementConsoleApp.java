import model.Customer;
import repository.CustomerRepository;
import util.CustomerIdGenerator;
import service.CustomerService;

import java.time.LocalDate;
import java.time.Month;

public class BankManagementConsoleApp {
    public static void main(String[] args){
        CustomerIdGenerator customerIdGenerator = new CustomerIdGenerator();
        CustomerRepository customerRepository = new CustomerRepository();
        CustomerService customerService = new CustomerService(customerIdGenerator, customerRepository);
    }
}
