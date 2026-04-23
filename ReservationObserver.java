// Observer Pattern: interface for all observers
public interface ReservationObserver {
    void onReservationEvent(String event, Reservation reservation);
}
