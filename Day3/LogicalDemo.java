package Day3;

public class LogicalDemo {
    public static void main(String[] args) {

        int age = 22;
        boolean hasID = true;

        System.out.println("Eligible to enter: " + (age >= 18 && hasID));
        System.out.println("Special Access: " + (age < 18 || hasID));
        System.out.println("Not Eligible: " + !(age >= 18));
    }
}

