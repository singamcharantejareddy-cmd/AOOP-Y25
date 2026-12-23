
interface GPSProvider {
    String getLocation();
}

interface RouteRepository {
    void saveRoute(String route);
}

// Infrastructure adapter
class MockGPS implements GPSProvider {
    public String getLocation() {
        return "Hyderabad";
    }
}

class MemoryRouteRepository implements RouteRepository {
    public void saveRoute(String route) {
        System.out.println("Route saved: " + route);
    }
}

// Domain service
class NavigationService {
    private GPSProvider gps;
    private RouteRepository repository;

    NavigationService(GPSProvider gps, RouteRepository repository) {
        this.gps = gps;
        this.repository = repository;
    }

    public void navigate() {
        String location = gps.getLocation();
        String route = "Route from " + location + " to Vijayawada";
        System.out.println(route);
        repository.saveRoute(route);
    }
}

// Law of Demeter example
class Delivery {
    private String address;

    Delivery(String address) {
        this.address = address;
    }

    public String getAddress() {
        return address;
    }
}

class Customer {
    private Delivery delivery;

    Customer(Delivery delivery) {
        this.delivery = delivery;
    }

    public String getDeliveryAddress() {
        return delivery.getAddress();
    }
}

// Composition Root
public class SmartNavigation {
    public static void main(String[] args) {
        GPSProvider gps = new MockGPS();
        RouteRepository repository = new MemoryRouteRepository();

        NavigationService service =
                new NavigationService(gps, repository);

        service.navigate();

        Customer customer =
                new Customer(new Delivery("Hyderabad"));

        System.out.println("Customer address: "
                + customer.getDeliveryAddress());
    }
}
