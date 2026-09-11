package util;

public class CustomerIdGenerator {
  private int counter = 1;

    public String generate(){
        String generateId = "CUS" + String.format("%04d", counter);
        counter++;
        return generateId;
    }
}
