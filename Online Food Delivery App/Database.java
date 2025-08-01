public class Database {
    private static Database instance;

    private Database() {
        System.out.println("Database Connected!");
    }

    public static Database getInstance() {
        if (instance == null) {
            instance = new Database();
        }
        return instance;
    }

    public void connect() {
        System.out.println("Performing database operations...");
    }
}
