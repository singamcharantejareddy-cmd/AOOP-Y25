
import java.time.*;
import java.util.*;

class EmailAddress {
    private String value;

    EmailAddress(String value) {
        if (value == null ||
            !value.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"))
            throw new IllegalArgumentException("Invalid email");

        this.value = value.toLowerCase();
    }

    String getValue() {
        return value;
    }
}

class PhoneNumber {
    private String value;

    PhoneNumber(String value) {
        String cleaned = value.replaceAll("[\\s-]", "");

        if (!cleaned.matches("\\+?[0-9]{10,15}"))
            throw new IllegalArgumentException("Invalid phone number");

        this.value = cleaned;
    }

    String getValue() {
        return value;
    }
}

class PostalAddress {
    private String street;
    private String city;
    private String postalCode;
    private String country;

    PostalAddress(String street, String city,
                  String postalCode, String country) {
        if (street == null || street.isEmpty() ||
            city == null || city.isEmpty() ||
            postalCode == null || postalCode.isEmpty() ||
            country == null || country.isEmpty()) {
            throw new IllegalArgumentException("Incomplete address");
        }

        this.street = street;
        this.city = city;
        this.postalCode = postalCode;
        this.country = country;
    }

    void display() {
        System.out.println(street + ", " + city +
                ", " + postalCode + ", " + country);
    }
}

enum AccountStatus {
    ACTIVE, SUSPENDED, DELETED
}

class VerificationToken {
    private String token;
    private LocalDateTime expiry;

    VerificationToken() {
        token = UUID.randomUUID().toString();
        expiry = LocalDateTime.now().plusMinutes(15);
    }

    boolean isValid(String input) {
        return token.equals(input) &&
                LocalDateTime.now().isBefore(expiry);
    }

    String getToken() {
        return token;
    }
}

class UserAccount {
    private String id;
    private EmailAddress email;
    private PhoneNumber phone;
    private PostalAddress address;
    private VerificationToken token;
    private LocalDateTime verifiedAt;
    private AccountStatus status;

    UserAccount(String id, EmailAddress email,
                PhoneNumber phone, PostalAddress address) {
        this.id = id;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.token = new VerificationToken();
        this.status = AccountStatus.ACTIVE;
    }

    boolean verifyEmail(String input) {
        if (token.isValid(input)) {
            verifiedAt = LocalDateTime.now();
            token = null;
            System.out.println("Email verified");
            return true;
        }

        System.out.println("Invalid or expired token");
        return false;
    }

    void suspend() {
        status = AccountStatus.SUSPENDED;
    }

    void activate() {
        status = AccountStatus.ACTIVE;
    }

    void delete() {
        status = AccountStatus.DELETED;
    }

    boolean canLogin() {
        return status == AccountStatus.ACTIVE &&
                verifiedAt != null;
    }

    void changeEmail(EmailAddress newEmail) {
        email = newEmail;
        verifiedAt = null;
        token = new VerificationToken();
    }

    String getTokenForTesting() {
        return token == null ? null : token.getToken();
    }

    void display() {
        System.out.println("User ID: " + id);
        System.out.println("Email: " + email.getValue());
        System.out.println("Status: " + status);
        System.out.println("Verified: " + (verifiedAt != null));

        if (phone != null)
            System.out.println("Phone: " + phone.getValue());

        if (address != null)
            address.display();
    }
}

public class UserAccountSystem {
    public static void main(String[] args) {
        EmailAddress email =
                new EmailAddress("Charan@example.com");

        PhoneNumber phone =
                new PhoneNumber("+919876543210");

        PostalAddress address =
                new PostalAddress("Main Road", "Hyderabad",
                        "500001", "India");

        UserAccount user =
                new UserAccount("U101", email, phone, address);

        user.display();

        String token = user.getTokenForTesting();

        user.verifyEmail(token);

        System.out.println("Can login: " + user.canLogin());

        user.suspend();

        System.out.println("After suspension: " + user.canLogin());

        user.activate();

        user.changeEmail(new EmailAddress("newmail@example.com"));

        System.out.println("After email change: " + user.canLogin());

        user.delete();

        System.out.println("After deletion: " + user.canLogin());
    }
}
