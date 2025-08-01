public class ObserverDemo {
    public static void main(String[] args) {
        OrderStatus order = new OrderStatus();

        CustomerObserver c1 = new CustomerObserver("Prajjwol");
        CustomerObserver c2 = new CustomerObserver("Bishal");

        order.attach(c1);
        order.attach(c2);

        order.changeStatus("Cooking");
        order.changeStatus("Out for Delivery");
        order.changeStatus("Delivered");
    }
}
