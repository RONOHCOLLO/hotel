package Hotel;

import java.time.temporal.ChronoUnit;

public class Invoice {

    public double calculateTotal(Reservation reservation) {
        long nights = ChronoUnit.DAYS.between(
                reservation.getCheckInDate(),
                reservation.getCheckOutDate());

        double total = nights * reservation.getRoom().getPricePerNight();

        if (reservation.isBreakfastIncluded()) {
            total += nights * 15.0; 
        }

        return total;
    }

    public void printInvoice(Reservation reservation) {
        System.out.println("===== HOTEL INVOICE =====");
        System.out.println("Guest: " + reservation.getGuest().getName());
        System.out.println("Room: " + reservation.getRoom().getRoomNumber());
        System.out.println("Total: €" + calculateTotal(reservation));
    }
}