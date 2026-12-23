
interface SpotAllocator {
    /**
     * Preconditions:
     * Vehicle number must not be empty.
     * Vehicle type must be valid.
     *
     * Postconditions:
     * Returns a parking spot if available.
     * Otherwise returns -1.
     *
     * Invariant:
     * Available spots must never be negative.
     */
    int allocateSpot(String vehicle, String type);

    int getAvailableSpots();
}

class NormalParking implements SpotAllocator {
    private int available = 5;

    public int allocateSpot(String vehicle, String type) {
        if (vehicle == null || vehicle.isEmpty())
            throw new IllegalArgumentException("Invalid vehicle");

        if (available == 0)
            return -1;

        available--;
        return available + 1;
    }

    public int getAvailableSpots() {
        return available;
    }
}

class SmallVehicleParking implements SpotAllocator {
    private int available = 3;

    public int allocateSpot(String vehicle, String type) {
        if (vehicle == null || vehicle.isEmpty())
            throw new IllegalArgumentException("Invalid vehicle");

        if (!type.equalsIgnoreCase("Bike"))
            return -1;

        if (available == 0)
            return -1;

        available--;
        return available + 1;
    }

    public int getAvailableSpots() {
        return available;
    }
}

class SaboteurParking implements SpotAllocator {
    public int allocateSpot(String vehicle, String type) {
        return -10; // Violates the contract
    }

    public int getAvailableSpots() {
        return -1;
    }
}

public class SmartParking {
    static void test(SpotAllocator parking) {
        int result = parking.allocateSpot("AP01", "Car");

        if (parking.getAvailableSpots() < 0)
            System.out.println("Contract violated!");

        if (result == -10)
            System.out.println("Invalid allocation result!");

        System.out.println("Available: "
                + parking.getAvailableSpots());
    }

    public static void main(String[] args) {
        SpotAllocator p1 = new NormalParking();
        SpotAllocator p2 = new SmallVehicleParking();
        SpotAllocator p3 = new SaboteurParking();

        test(p1);
        test(p2);
        test(p3);
    }
}