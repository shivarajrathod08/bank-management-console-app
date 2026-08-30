package util;

public class CustomerIdGenerator {
  private int counter = 1;

    public String generate(){
        String generateId = "CUS000" + String.format("%04d", counter);
        counter++;
        return generateId;
    }
}
