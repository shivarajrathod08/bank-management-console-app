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
    private String email;    // optional
    private String photo;    // optional
    private CustomerStatus status;

    public Customer(String customerId,
                    String fullName,
                    LocalDate dateOfBirth,
                    String parentOrGuardianName,
                    String phoneNumber,
                    String address){
        this.customerId = customerId;
        this.fullName = fullName;
        this.dateOfBirth = dateOfBirth;
        this.parentOrGuardianName = parentOrGuardianName;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.status = CustomerStatus.ACTIVE;
    }

    // getter
    public String getCustomerId(){
        return customerId;
    }

    public String getFullName(){
        return fullName;
    }

    public LocalDate getDateOfBirth(){
        return dateOfBirth;
    }

    public String getParentOrGuardianName(){
        return parentOrGuardianName;
    }

    public String getPhoneNumber(){
        return phoneNumber;
    }

    public String getAddress(){
        return address;
    }

    public String getEmail(){
        return email;
    }

    public String getPhoto(){
        return photo;
    }

    public CustomerStatus getStatus(){
        return status;
    }
}
