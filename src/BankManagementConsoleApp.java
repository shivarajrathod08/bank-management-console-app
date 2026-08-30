import util.CustomerIdGenerator;

public class BankManagementConsoleApp {
    public static void main(String[] args){
        CustomerIdGenerator generator = new CustomerIdGenerator();
        System.out.println(generator.generate());
        System.out.println(generator.generate());
        System.out.println(generator.generate());

    }
}
