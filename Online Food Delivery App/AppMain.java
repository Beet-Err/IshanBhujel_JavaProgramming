public class AppMain {
    public static void main(String[] args) {
        Database db1 = Database.getInstance();
        Database db2 = Database.getInstance();

        db1.connect();
        System.out.println("Same instance? " + (db1 == db2)); 
    }
}
