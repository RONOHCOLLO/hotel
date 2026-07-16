package Hotel;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        Hotel hotel = new Hotel();

        Room room = new Room("101", "Single", 100.0, "Available");
        hotel.addRoom(room);

        Guest guest = new Guest(
                "John Doe",
                "123456789",
                "john@example.com");

        Reservation reservation = new Reservation(
                LocalDate.of(2026, 7, 20),
                LocalDate.of(2026, 7, 23),
                true,
                guest,
                room);

        hotel.addReservation(reservation);

        Invoice invoice = new Invoice();
        invoice.printInvoice(reservation);
    }
}