
class Patient {
    private String name;

    Patient(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class PatientRegistration {
    public void register(Patient patient) {
        System.out.println("Patient registered: " + patient.getName());
    }
}

// OCP: Billing Strategy
interface BillingStrategy {
    double calculateBill(double amount);
}

class NormalBilling implements BillingStrategy {
    public double calculateBill(double amount) {
        return amount;
    }
}

class DiscountBilling implements BillingStrategy {
    public double calculateBill(double amount) {
        return amount * 0.90;
    }
}

class BillingService {
    private BillingStrategy strategy;

    BillingService(BillingStrategy strategy) {
        this.strategy = strategy;
    }

    public void generateBill(double amount) {
        System.out.println("Bill: Rs."
                + strategy.calculateBill(amount));
    }
}

// ISP: Separate diagnostic interfaces
interface Diagnosis {
    void diagnose();
}

interface ReportGenerator {
    void generateReport();
}

class LabService implements Diagnosis, ReportGenerator {
    public void diagnose() {
        System.out.println("Lab diagnosis completed");
    }

    public void generateReport() {
        System.out.println("Lab report generated");
    }
}

// Factory Pattern
class HospitalServiceFactory {
    public static Diagnosis createService(String type) {
        if (type.equalsIgnoreCase("LAB"))
            return new LabService();

        throw new IllegalArgumentException("Invalid service");
    }
}

// Observer Pattern
interface HospitalObserver {
    void notifyPatient(String message);
}

class PatientNotification implements HospitalObserver {
    public void notifyPatient(String message) {
        System.out.println("Notification: " + message);
    }
}

// DIP: High-level service depends on abstraction
class HospitalManager {
    private Diagnosis diagnosis;

    HospitalManager(Diagnosis diagnosis) {
        this.diagnosis = diagnosis;
    }

    public void provideService() {
        diagnosis.diagnose();
    }
}

public class HospitalManagement {
    public static void main(String[] args) {
        Patient patient = new Patient("Charan");

        PatientRegistration registration = new PatientRegistration();
        registration.register(patient);

        BillingService billing =
                new BillingService(new DiscountBilling());

        billing.generateBill(5000);

        Diagnosis service =
                HospitalServiceFactory.createService("LAB");

        HospitalManager manager = new HospitalManager(service);
        manager.provideService();

        LabService lab = new LabService();
        lab.generateReport();

        HospitalObserver observer = new PatientNotification();
        observer.notifyPatient("Appointment confirmed");
    }
}
