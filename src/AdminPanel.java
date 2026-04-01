import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AdminPanel {
    UserService user = new UserService();
    Scanner scanner = new Scanner(System.in);
    public void userManagementOptions() {
       System.out.println("Welcome to E-Ryder Admininstrator Panel.\r\n" + //
                      "What doyouwant to do?\r\n" + //
                      "1.Add New Users\r\n"+
                      "2.View Registered Users\r\n" +
                      "3.Remove Registered Users\r\n" +
                      "4.Update Registered Users\r\n" +
                      "5.EXIT\r\n"+
                      "6. Demo the Bike Rental System."
                    );
                      
        while (true) {
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); 
            switch (choice) {
                case 1:
                    user.addNewUsers();
                    break;
                case 2:
                    user.viewRegisteredUsers();
                    break;
                case 3:
                    user.removeRegisteredUsers();
                    break;
                case 4:
                    user.updateRegisteredUsers();
                    break;
                case 5:
                    System.out.println("Exiting");
                    return;
                case 6:
                    BikeRental bikeRental =new BikeRental();
                    bikeRental.simulateApplication();
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}