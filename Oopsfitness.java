
import java.util.Scanner;

class FitnessMembership {

    private String name;
    private int age;
    private String membershipType;
    private int months;
    private double regularPayment;

    FitnessMembership(String name, int age, String membershipType,
                      int months, double regularPayment) {

        this.name = name;
        this.age = age;
        this.membershipType = membershipType;
        this.months = months;
        this.regularPayment = regularPayment;
    }

    double calculateDiscount() {
        if (months > 6) {
            return regularPayment * 10 / 100;
        } else {
            return 0;
        }
    }

    double calculateFinalPayment() {
        return regularPayment - calculateDiscount();
    }

    void displayDetails() {
        System.out.println("\n----- FITNESS MEMBERSHIP DETAILS -----");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Membership Type: " + membershipType);
        System.out.println("Duration: " + months + " months");
        System.out.println("Regular Payment: Rs." + regularPayment);
        System.out.println("Discount: Rs." + calculateDiscount());
        System.out.println("Final Payment: Rs." + calculateFinalPayment());
    }
}

public class Oopsfitness {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("FITNESS MEMBERSHIP MANAGEMENT");

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Membership Type (High/Low): ");
        String membershipType = sc.nextLine();

        System.out.print("Enter Membership Duration (Months): ");
        int months = sc.nextInt();

        System.out.print("Enter Regular Payment: ");
        double regularPayment = sc.nextDouble();

        FitnessMembership user = new FitnessMembership(
            name, age, membershipType, months, regularPayment
        );

        user.displayDetails();

        sc.close();
    }
}
