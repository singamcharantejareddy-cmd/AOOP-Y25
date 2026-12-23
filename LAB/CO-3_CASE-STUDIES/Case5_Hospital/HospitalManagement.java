
import java.util.*;
import java.lang.annotation.*;
import java.lang.reflect.*;

// Custom Annotation
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface DomainService {
}

// Facility Component
interface Facility {
    void showDetails();
}

// Leaf
class HospitalRoom implements Facility {
    private String name;

    HospitalRoom(String name) {
        this.name = name;
    }

    public void showDetails() {
        System.out.println("Hospital Room: " + name);
    }
}

// Composite
class FacilityGroup implements Facility {
    private List<Facility> facilities = new ArrayList<>();

    void add(Facility facility) {
        facilities.add(facility);
    }

    public void showDetails() {
        for (Facility facility : facilities) {
            facility.showDetails();
        }
    }
}

// Adapter
interface MedicalGateway {
    void sendRequest(String request);
}

class ExternalGateway {
    void transmit(String data) {
        System.out.println("External Gateway: " + data);
    }
}

class GatewayAdapter implements MedicalGateway {
    private ExternalGateway gateway;

    GatewayAdapter(ExternalGateway gateway) {
        this.gateway = gateway;
    }

    public void sendRequest(String request) {
        gateway.transmit(request);
    }
}

// Decorator
interface HospitalService {
    void perform();
}

class BasicService implements HospitalService {
    public void perform() {
        System.out.println("Hospital Service Performed");
    }
}

class LoggingServiceDecorator implements HospitalService {
    private HospitalService service;

    LoggingServiceDecorator(HospitalService service) {
        this.service = service;
    }

    public void perform() {
        System.out.println("Logging service");
        service.perform();
    }
}

// Proxy
class HospitalServiceProxy implements HospitalService {
    private HospitalService service;

    HospitalServiceProxy(HospitalService service) {
        this.service = service;
    }

    public void perform() {
        System.out.println("Checking access permissions");
        service.perform();
    }
}

// Domain Service
@DomainService
class MaintenanceService {
    public void requestMaintenance() {
        System.out.println("Maintenance request submitted");
    }
}

class PatientService {
    public void registerPatient() {
        System.out.println("Patient registered");
    }
}

// Reflection Design Validation
class DesignValidator {
    static void validate(Class<?> clazz) {
        if (clazz.isAnnotationPresent(DomainService.class)) {
            System.out.println(
                    clazz.getSimpleName() + " follows DomainService rule");
        } else {
            System.out.println(
                    clazz.getSimpleName() + " is not annotated");
        }
    }
}

public class HospitalManagement {
    public static void main(String[] args) {
        // Composite
        FacilityGroup hospital = new FacilityGroup();
        hospital.add(new HospitalRoom("Emergency"));
        hospital.add(new HospitalRoom("ICU"));
        hospital.add(new HospitalRoom("General Ward"));

        hospital.showDetails();

        // Adapter
        MedicalGateway gateway =
                new GatewayAdapter(new ExternalGateway());

        gateway.sendRequest("Diagnostic Service");

        // Decorator and Proxy
        HospitalService service =
                new HospitalServiceProxy(
                    new LoggingServiceDecorator(
                        new BasicService()));

        service.perform();

        // Refactored Services
        PatientService patientService = new PatientService();
        MaintenanceService maintenanceService =
                new MaintenanceService();

        patientService.registerPatient();
        maintenanceService.requestMaintenance();

        // Reflection
        DesignValidator.validate(MaintenanceService.class);
        DesignValidator.validate(PatientService.class);
    }
}
