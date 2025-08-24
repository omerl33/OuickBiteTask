import java.util.ArrayList;

public class Restaurant {
    private String nameOfTheRestaurant;
    private boolean isTheRestaurantOpen = true;
    private ArrayList<MenuItem> items = new ArrayList<MenuItem>();
    private String type;
    private Customer customer;

    public Restaurant(String name, String type) {
        this.nameOfTheRestaurant = name;
        this.type = type;
    }

    public String getNameOfTheRestaurant() {
        return nameOfTheRestaurant;
    }

    public void setNameOfTheRestaurant(String nameOfTheRestaurant) {
        this.nameOfTheRestaurant = nameOfTheRestaurant;
    }

    public boolean isTheRestaurantOpen() {
        return isTheRestaurantOpen;
    }

    public void setTheRestaurantOpen(boolean theRestaurantOpen) {
        isTheRestaurantOpen = theRestaurantOpen;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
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
            items.add(menuItem);
            menuItem.setBelongToARestaurant(this);
        }
    }
    public void PrintRestaurantPage(){
        System.out.println("The name of the restaurant is: " + nameOfTheRestaurant );
        System.out.println("The menu is: ");
        for (MenuItem menuItem : items){
            System.out.println(menuItem.getName());
        }
    }
}
