import java.util.ArrayList;
import java.util.Scanner;
public class MortgageManagement {
    public static void main(String[] args) {
        ArrayList<House> house = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\nReal Estate Listings Management System");
            System.out.println("1. Add Property with Address and Price");
            System.out.println("2. Add Property with Full Details");
            System.out.println("3. Display All Houses");
            System.out.println("4. Update House Details (except Address)");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    //adds house with address and price only
                    System.out.print("Enter house Address: ");
                    String address = scanner.nextLine();
                    System.out.print("Enter house price: ");
                    double price = scanner.nextDouble();
                    House basicHouse = new House(address, price);
                    house.add(basicHouse);
                    System.out.println("Property with address and price added.");
                    break;
                case 2:
                    //code for adding property with full details.
                    break;
                case 3:
                    //code for displaying all houses.
                    break;
                case 4:
                    //code for updating house details
                    break;
                case 5:
                    //exit the program
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }//ends switch
        }//ends while(true)
    }//ends our main method/driver
}//ends our MortgageManagement class
