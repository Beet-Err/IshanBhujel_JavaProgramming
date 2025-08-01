import java.util.*;

public class OrderStatus {
    private List<Observer> observers = new ArrayList<>();
    private String status;

    public void attach(Observer o) {
        observers.add(o);
    }

    public void detach(Observer o) {
        observers.remove(o);
    }

    public void changeStatus(String newStatus) {
        this.status = newStatus;
        notifyObservers();
    }

    private void notifyObservers() {
        for (Observer o : observers) {
            o.update(status);
        }
    }
}
