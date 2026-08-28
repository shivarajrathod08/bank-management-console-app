package model;
import enums.CustomerStatus;
import java.time.LocalDate;
public class Customer {
    private String customerId;
    private String fullName;
    private LocalDate dateOfBirth;
    private String parentOrGuardianName;
    private String phoneNumber;
    private String address;
    private String email;
    private String photo;
    private CustomerStatus status;

    public Customer(String fullName,
                    LocalDate dateOfBirth,
                    String parentOrGuardianName,
                    String phoneNumber,
                    String address){
        this.fullName = fullName;
        this.dateOfBirth = dateOfBirth;
        this.parentOrGuardianName = parentOrGuardianName;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.status = CustomerStatus.ACTIVE;
    }
}
