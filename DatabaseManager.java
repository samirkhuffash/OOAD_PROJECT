import java.util.ArrayList;
import java.util.List;

// Singleton Pattern: Only one instance of DatabaseManager exists
public class DatabaseManager {
    private static DatabaseManager instance;

    private List<Customer> customers;
    private List<Table> tables;
    private List<Reservation> reservations;

    private DatabaseManager() {
        customers = new ArrayList<>();
        tables = new ArrayList<>();
        reservations = new ArrayList<>();
        seedTables();
    }

    public static DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }

    private void seedTables() {
        tables.add(new Table(1, 2, "Indoor"));
        tables.add(new Table(2, 4, "Indoor"));
        tables.add(new Table(3, 6, "Outdoor"));
        tables.add(new Table(4, 8, "Private Room"));
        tables.add(new Table(5, 4, "Outdoor"));
    }

    // Customer operations
    public void addCustomer(Customer customer) { customers.add(customer); }
    public List<Customer> getCustomers() { return customers; }
    public Customer findCustomerByEmail(String email) {
        for (Customer c : customers) {
            if (c.getEmail().equalsIgnoreCase(email)) return c;
        }
        return null;
    }

    // Table operations
    public List<Table> getTables() { return tables; }
    public Table findTableById(int id) {
        for (Table t : tables) {
            if (t.getTableId() == id) return t;
        }
        return null;
    }

    // Reservation operations
    public void addReservation(Reservation reservation) { reservations.add(reservation); }
    public List<Reservation> getReservations() { return reservations; }
    public List<Reservation> getReservationsByCustomer(Customer customer) {
        List<Reservation> result = new ArrayList<>();
        for (Reservation r : reservations) {
            if (r.getCustomer().getCustomerId().equals(customer.getCustomerId())) {
                result.add(r);
            }
        }
        return result;
    }
    public Reservation findReservationById(String id) {
        for (Reservation r : reservations) {
            if (r.getReservationId().equals(id)) return r;
        }
        return null;
    }
}
