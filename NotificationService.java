// Observer Pattern: Concrete Observer
public class NotificationService implements ReservationObserver {

    @Override
    public void onReservationEvent(String event, Reservation reservation) {
        String customerEmail = reservation.getCustomer().getEmail();
        String message;

        switch (event) {
            case "CONFIRMED":
                message = "Your reservation (ID: " + reservation.getReservationId() +
                          ") for Table " + reservation.getTable().getTableId() +
                          " on " + reservation.getDate() + " at " + reservation.getTime() + " is CONFIRMED.";
                break;
            case "CANCELLED":
                message = "Your reservation (ID: " + reservation.getReservationId() + ") has been CANCELLED.";
                break;
            default:
                message = "Your reservation status has been updated to: " + event;
        }

        Notification notification = new Notification(customerEmail, message);
        notification.send();
    }
}
