public class UserFactory {
    public static User getUser(String type) {
        switch (type.toLowerCase()) {
            case "customer": return new Customer();
            case "delivery": return new DeliveryGuy();
            case "admin": return new Admin();
            default: return null;
        }
    }
}
