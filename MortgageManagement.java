import java.util.ArrayList;
import java.util.Scanner;
public class MortgageManagement {
    public static void main(String[] args) {
        int count = 0; //the amount of houses
        ArrayList<House> houses = new ArrayList<>();

        Scanner scanner = new Scanner(System.in);
        while (true) {//asks the user for an action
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
                    houses.add(basicHouse);
                    count = count + 1;
                    System.out.println("Property with address and price added.");
                    break;
                case 2:
                    //code for adding property with full details.
                    System.out.print("Enter house Address: ");
                    address = scanner.nextLine();
                    System.out.print("Enter house price: ");
                    price = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Enter Down Payment: ");
                    double downPayment = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Enter the mortgage rate (%): ");
                    double mortgageRate = scanner.nextDouble();
                    House fullHouse = new House(address, price, downPayment, mortgageRate);
                    houses.add(fullHouse);
                    count = count + 1;
                    System.out.println("Property with all details added.");
                    break;
                case 3:
                    //code for displaying all houses. A loop with int loop
                    int i = 0;
                    while (i < count) {
                        houses.get(i).displayHouse();
                        i = i + 1;
                    }
                    break;
                case 4:
                    //code for updating house details. Week7 has what I need to start it.
                    System.out.print("Enter the address of the house to update: ");
                    String searchName = scanner.nextLine();
                    boolean found = false;
                    for (House house : houses) {
                        if (house.getAddress().equalsIgnoreCase(searchName)) {
                            found = true;
                            System.out.print("Enter new Price: ");
                            double updatePrice = scanner.nextDouble();
                            house.setPrice(updatePrice);
                            scanner.nextLine();
                            System.out.print("Enter new down payment: ");
                            double updateDownPayment = scanner.nextDouble();
                            house.setDownPayment(updateDownPayment);
                            scanner.nextLine();
                            System.out.print("Enter new mortgage rate (%): ");
                            double updateMortgageRate = scanner.nextDouble();
                            house.setMortgageRate(updateMortgageRate);
                            scanner.nextLine();
                            System.out.println("House details updated.");
                            house.displayHouse();
                            break;
                        }
                    }//ends out for loop search
                    if (!found) {
                        System.out.println("Sorry, no address found with that name.");
                    }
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
