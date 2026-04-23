public class Table {
    private int tableId;
    private int capacity;
    private String location; // e.g., "Indoor", "Outdoor", "Private"
    private boolean available;

    public Table(int tableId, int capacity, String location) {
        this.tableId = tableId;
        this.capacity = capacity;
        this.location = location;
        this.available = true;
    }

    public int getTableId() { return tableId; }
    public int getCapacity() { return capacity; }
    public String getLocation() { return location; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public String toString() {
        return "Table[id=" + tableId + ", capacity=" + capacity + ", location=" + location + ", available=" + available + "]";
    }
}
