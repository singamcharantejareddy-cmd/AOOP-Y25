
import java.time.*;
import java.util.*;

class DateRange {
    private LocalDate checkIn;
    private LocalDate checkOut;

    DateRange(LocalDate checkIn, LocalDate checkOut) {
        if (!checkIn.isBefore(checkOut))
            throw new IllegalArgumentException(
                    "Check-in must be before check-out");

        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    public boolean overlaps(DateRange other) {
        return checkIn.isBefore(other.checkOut) &&
               other.checkIn.isBefore(checkOut);
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    public String toString() {
        return checkIn + " to " + checkOut;
    }
}

enum ReservationStatus {
    REQUESTED, CONFIRMED, CHECKED_IN, COMPLETED, CANCELLED
}

class Guest {
    private String name;

    Guest(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }
}

class Room {
    private int roomNumber;
    private List<Reservation> reservations = new ArrayList<>();

    Room(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    boolean isAvailable(DateRange stay) {
        for (Reservation r : reservations) {
            if (r.getStatus() != ReservationStatus.CANCELLED &&
                r.getStay().overlaps(stay)) {
                return false;
            }
        }
        return true;
    }

    void addReservation(Reservation reservation) {
        if (!isAvailable(reservation.getStay()))
            throw new IllegalStateException("Room not available");

        reservations.add(reservation);
    }

    int getRoomNumber() {
        return roomNumber;
    }
}

class Reservation {
    private String id;
    private Guest guest;
    private Room room;
    private DateRange stay;
    private ReservationStatus status;
    private boolean paymentGuaranteed;

    Reservation(String id, Guest guest, Room room, DateRange stay) {
        this.id = id;
        this.guest = guest;
        this.room = room;
        this.stay = stay;
        this.status = ReservationStatus.REQUESTED;
    }

    void confirm(boolean paymentGuaranteed) {
        if (!paymentGuaranteed)
            throw new IllegalStateException("Payment guarantee required");

        this.paymentGuaranteed = true;
        status = ReservationStatus.CONFIRMED;
    }

    void checkIn() {
        if (status != ReservationStatus.CONFIRMED)
            throw new IllegalStateException("Reservation not confirmed");

        status = ReservationStatus.CHECKED_IN;
    }

    void checkOut() {
        if (status != ReservationStatus.CHECKED_IN)
            throw new IllegalStateException("Guest not checked in");

        status = ReservationStatus.COMPLETED;
    }

    double cancel(double amountPaid) {
        if (status != ReservationStatus.REQUESTED &&
            status != ReservationStatus.CONFIRMED)
            throw new IllegalStateException("Cannot cancel now");

        status = ReservationStatus.CANCELLED;

        // Simple example: refund 80 percent.
        return amountPaid * 0.80;
    }

    DateRange getStay() {
        return stay;
    }

    ReservationStatus getStatus() {
        return status;
    }

    void display() {
        System.out.println("Reservation: " + id);
        System.out.println("Guest: " + guest.getName());
        System.out.println("Room: " + room.getRoomNumber());
        System.out.println("Stay: " + stay);
        System.out.println("Status: " + status);
    }
}

public class HotelReservation {
    public static void main(String[] args) {
        Guest guest = new Guest("Charan");

        Room room = new Room(101);

        DateRange stay = new DateRange(
                LocalDate.of(2026, 12, 25),
                LocalDate.of(2026, 12, 28));

        Reservation reservation =
                new Reservation("R101", guest, room, stay);

        room.addReservation(reservation);

        reservation.confirm(true);
        reservation.checkIn();
        reservation.display();

        reservation.checkOut();

        System.out.println("Status: " + reservation.getStatus());

        DateRange anotherStay = new DateRange(
                LocalDate.of(2026, 12, 28),
                LocalDate.of(2026, 12, 30));

        System.out.println("Overlapping: " + stay.overlaps(anotherStay));

        Reservation second =
                new Reservation("R102", guest, room, anotherStay);

        room.addReservation(second);
        second.confirm(true);

        System.out.println("Second reservation successful");
    }
}
