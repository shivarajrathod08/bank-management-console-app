import model.Customer;
import repository.CustomerRepository;
import util.CustomerIdGenerator;
import service.CustomerService;


import java.time.LocalDate;
import java.util.Scanner;
public class BankManagementConsoleApp {
    public static void main(String[] args){
        CustomerIdGenerator customerIdGenerator = new CustomerIdGenerator();
        CustomerRepository customerRepository = new CustomerRepository();
        CustomerService customerService = new CustomerService(customerIdGenerator, customerRepository);

        Scanner scanner = new Scanner(System.in);

        String menu = """
                    Bank Management System
                    ------ * ------ * -----
                   
                   1. Register Customer
                   2. Find Customer
                   3. View All Customers
                   4. Exit
                   """;
        int input;
       do{
           System.out.println();
           System.out.println(menu);
           System.out.print("Enter your choice: ");
            input = scanner.nextInt();
            scanner.nextLine();
           switch (input) {
               case 1:
                   System.out.print("Enter customer fullName: ");
                   String fullName = scanner.nextLine();
                   System.out.print("Enter dateOfBirth: ");
                   LocalDate dob = LocalDate.parse(scanner.nextLine());
                   System.out.print("Enter parent/Guardian name: ");
                   String parentOrGuardian = scanner.nextLine();
                   System.out.print("Enter customer phone number: ");
                   String phNumber =  scanner.nextLine();
                   System.out.print("Enter customer address: ");
                   String address = scanner.nextLine();

                   Customer customer = customerService.createCustomer(
                           fullName,
                           dob,
                           parentOrGuardian,
                           phNumber,
                           address);
                   System.out.println();
                   System.out.println("Customer registered successfully!");
                   System.out.println("Customer ID: "+ customer.getCustomerId());
                   break;
               case 2:
                   System.out.println("customer found");
                   break;
               case 3:
                   System.out.println("customer displayed");
                   break;
               case 4:
                   System.out.println("Exiting...");
                   break;
               default:
                   System.out.print("Invalid input try again: ");
           }
       }while(input != 4);
    }
}
