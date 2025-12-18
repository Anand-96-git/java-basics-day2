import java.util.Scanner;

public class TrafficLightSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Traffic Light System");
        System.out.println("1. RED");
        System.out.println("2. GREEN");
        System.out.println("3. YELLOW");
        System.out.print("Enter your choice: ");

        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.println("RED Light - STOP");
        } else if (choice == 2) {
            System.out.println("GREEN Light - GO");
        } else if (choice == 3) {
            System.out.println("YELLOW Light - READY");
        } else {
            System.out.println("Invalid choice");
        }

        sc.close();
    }
}
