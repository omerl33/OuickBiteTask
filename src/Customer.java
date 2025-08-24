import java.util.ArrayList;

public class Customer extends Person{

    private int price;
    private ArrayList<Order> orders = new ArrayList<Order>();

    public Customer(String name , int id) {
        super(id, name);
        this.price = 0;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
    public void addOrder(Order order){
        orders.add(order);
    }
    public void printCustomerPage(){
        for (Order order : orders){
            order.printOrderPage();
        }
    }
}
