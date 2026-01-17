import java.util.Scanner;

public class GarageServiceApp {
    public static void main(String[] args) {
        GarageService garageService = new GarageService();
        Scanner sc = new Scanner(System.in);

        System.out.println("-----------BITY SERVICE CENTER------------");

        while (true) {
            System.out.println();
            System.out.println("1. Add Customer");
            System.out.println("2. Display Services");
            System.out.println("3. Generate Invoice");
            System.out.println("4. Exit");
            System.out.println();
            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {  // Check if input is NOT an integer
                System.out.println("Invalid input! Please enter a number (1-4).");
                sc.nextLine();  // Consume the invalid input
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine(); // Consume the newline character after number input

            switch (choice) {
                case 1:
                    System.out.print("Enter your name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter your phone number: ");
                    String phone = sc.nextLine();
                    System.out.print("Enter your car number: ");
                    String carNum = sc.nextLine();
                    System.out.print("Enter your car model: ");
                    String model = sc.nextLine();
                    garageService.addCustomer(name, phone, carNum, model);
                    break;

                case 2:
                    garageService.serviceOffering();
                    break;

                case 3:
                    garageService.serviceOffering();
                    System.out.print("Enter car number: ");

                    String carNo = sc.nextLine();
                    garageService.createInvoice(carNo);
                    break;

                case 4:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Enter a valid choice (1-4).");
            }
        }
    }
}
