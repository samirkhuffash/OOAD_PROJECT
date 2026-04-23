public class Reservation {
    private String reservationId;
    private Customer customer;
    private Table table;
    private String date;
    private String time;
    private int numberOfGuests;
    private ReservationStatus status;

    public Reservation(String reservationId, Customer customer, Table table,
                       String date, String time, int numberOfGuests) {
        this.reservationId = reservationId;
        this.customer = customer;
        this.table = table;
        this.date = date;
        this.time = time;
        this.numberOfGuests = numberOfGuests;
        this.status = ReservationStatus.CONFIRMED;
    }

    public String getReservationId() { return reservationId; }
    public Customer getCustomer() { return customer; }
    public Table getTable() { return table; }
    public String getDate() { return date; }
    public String getTime() { return time; }
    public int getNumberOfGuests() { return numberOfGuests; }
    public ReservationStatus getStatus() { return status; }
    public void setStatus(ReservationStatus status) { this.status = status; }

    @Override
    public String toString() {
        return "Reservation[id=" + reservationId +
               ", table=" + table.getTableId() +
               ", date=" + date +
               ", time=" + time +
               ", guests=" + numberOfGuests +
               ", status=" + status + "]";
    }
}
