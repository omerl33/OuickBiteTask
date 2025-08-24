public class MenuItem {
    private String name;
    private int price;
    private Restaurant belongToARestaurant;

    public MenuItem(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void setBelongToARestaurant(Restaurant belongToARestaurant) {
        this.belongToARestaurant = belongToARestaurant;
    }
}
