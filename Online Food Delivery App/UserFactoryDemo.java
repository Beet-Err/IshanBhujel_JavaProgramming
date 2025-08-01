public class UserFactoryDemo {
    public static void main(String[] args) {
        User u1 = UserFactory.getUser("customer");
        User u2 = UserFactory.getUser("delivery");
        User u3 = UserFactory.getUser("admin");

        u1.showRole();
        u2.showRole();
        u3.showRole();
    }
}
