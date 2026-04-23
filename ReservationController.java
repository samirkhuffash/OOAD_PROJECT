import java.util.List;
import java.util.UUID;

// GRASP Controller: handles all system operations related to reservations
public class ReservationController {
    private DatabaseManager db;
    private NotificationService notificationService;

    public ReservationController() {
        this.db = DatabaseManager.getInstance();  // Singleton usage
        this.notificationService = new NotificationService();
    }

    public void register(String name, String email, String password) {
        if (db.findCustomerByEmail(email) != null) {
            System.out.println("Email already registered.");
            return;
        }
        String id = "C" + (db.getCustomers().size() + 1);
        Customer customer = new Customer(id, name, email, password);
        db.addCustomer(customer);
        System.out.println("Registration successful! Your ID: " + id);
    }

    public Customer login(String email, String password) {
        Customer customer = db.findCustomerByEmail(email);
        if (customer != null && customer.getPassword().equals(password)) {
            return customer;
        }
        return null;
    }

    public void displayAvailableTables() {
        System.out.println("\n--- Available Tables ---");
        System.out.printf("%-8s %-10s %-12s %-10s%n", "ID", "Capacity", "Location", "Status");
        System.out.println("------------------------------------------");
        for (Table t : db.getTables()) {
            System.out.printf("%-8d %-10d %-12s %-10s%n",
                t.getTableId(), t.getCapacity(), t.getLocation(),
                t.isAvailable() ? "Available" : "Occupied");
        }
    }

    public void makeReservation(Customer customer, int tableId, String date, String time, int guests) {
        Table table = db.findTableById(tableId);
        if (table == null) {
            System.out.println("Table not found.");
            return;
        }
        if (!table.isAvailable()) {
            System.out.println("Table is not available.");
            return;
        }
        if (guests > table.getCapacity()) {
            System.out.println("Number of guests exceeds table capacity (" + table.getCapacity() + ").");
            return;
        }

        String reservationId = "R" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        Reservation reservation = new Reservation(reservationId, customer, table, date, time, guests);
        table.setAvailable(false);
        db.addReservation(reservation);

        // Observer pattern: notify customer
        notificationService.onReservationEvent("CONFIRMED", reservation);
        System.out.println("Reservation created successfully! ID: " + reservationId);
    }

    public void displayCustomerReservations(Customer customer) {
        List<Reservation> reservations = db.getReservationsByCustomer(customer);
        if (reservations.isEmpty()) {
            System.out.println("No reservations found.");
            return;
        }
        System.out.println("\n--- Your Reservations ---");
        for (Reservation r : reservations) {
            System.out.println(r);
        }
    }

    public void cancelReservation(Customer customer, String reservationId) {
        Reservation reservation = db.findReservationById(reservationId);
        if (reservation == null) {
            System.out.println("Reservation not found.");
            return;
        }
        if (!reservation.getCustomer().getCustomerId().equals(customer.getCustomerId())) {
            System.out.println("You are not authorized to cancel this reservation.");
            return;
        }
        if (reservation.getStatus() == ReservationStatus.CANCELLED) {
            System.out.println("Reservation is already cancelled.");
            return;
        }

        reservation.setStatus(ReservationStatus.CANCELLED);
        reservation.getTable().setAvailable(true);

        // Observer pattern: notify customer
        notificationService.onReservationEvent("CANCELLED", reservation);
        System.out.println("Reservation cancelled successfully.");
    }
}
