import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ReservationController controller = new ReservationController();
        System.out.println("=== Restaurant Table Reservation System ===");

        while (true) {
            System.out.println("\n1. Register\n2. Login\n3. Exit");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                System.out.print("Enter name: ");
                String name = scanner.nextLine();
                System.out.print("Enter email: ");
                String email = scanner.nextLine();
                System.out.print("Enter password: ");
                String password = scanner.nextLine();
                controller.register(name, email, password);

            } else if (choice.equals("2")) {
                System.out.print("Enter email: ");
                String email = scanner.nextLine();
                System.out.print("Enter password: ");
                String password = scanner.nextLine();
                Customer customer = controller.login(email, password);
                if (customer != null) {
                    System.out.println("Welcome, " + customer.getName() + "!");
                    customerMenu(scanner, controller, customer);
                } else {
                    System.out.println("Invalid credentials.");
                }

            } else if (choice.equals("3")) {
                System.out.println("Goodbye!");
                break;
            }
        }
        scanner.close();
    }

    private static void customerMenu(Scanner scanner, ReservationController controller, Customer customer) {
        while (true) {
            System.out.println("\n1. View Available Tables\n2. Make Reservation\n3. View My Reservations\n4. Cancel Reservation\n5. Logout");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                controller.displayAvailableTables();

            } else if (choice.equals("2")) {
                controller.displayAvailableTables();
                System.out.print("Enter Table ID: ");
                int tableId = Integer.parseInt(scanner.nextLine().trim());
                System.out.print("Enter date (YYYY-MM-DD): ");
                String date = scanner.nextLine();
                System.out.print("Enter time (e.g. 19:00): ");
                String time = scanner.nextLine();
                System.out.print("Number of guests: ");
                int guests = Integer.parseInt(scanner.nextLine().trim());
                controller.makeReservation(customer, tableId, date, time, guests);

            } else if (choice.equals("3")) {
                controller.displayCustomerReservations(customer);

            } else if (choice.equals("4")) {
                controller.displayCustomerReservations(customer);
                System.out.print("Enter Reservation ID to cancel: ");
                String resId = scanner.nextLine().trim();
                controller.cancelReservation(customer, resId);

            } else if (choice.equals("5")) {
                System.out.println("Logged out.");
                break;
            }
        }
    }
}
