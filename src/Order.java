import java.util.ArrayList;

public class Order {
    private int priceAll = 0;
    private Customer customer;
    private ArrayList<MenuItem> items = new ArrayList<MenuItem>();
    private int amountOfMenuItem = 0;

    public int getPriceAll() {
        return priceAll;
    }

    public void setPriceAll(int priceAll) {
        this.priceAll = priceAll;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public ArrayList<MenuItem> getItems() {
        return items;
    }

    public void setItems(ArrayList<MenuItem> items) {
        this.items = items;
    }

    public void addMenuItem(MenuItem menuItem){
        if (menuItem != null){
            priceAll += menuItem.getPrice();
            items.add(menuItem);
            amountOfMenuItem++;
        }
    }
    public void printOrderPage(){
            System.out.println("The name of the customer: " + customer.getName() + " the all price is: " + priceAll);
            System.out.println("The food you order are: ");
            for (MenuItem menuItem : items){
                System.out.println(menuItem.getName());
            }
    }
}
