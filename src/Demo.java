import java.util.ArrayList;

public class Demo {
    public static void main(String[] args) {
        Restaurant triola = new Restaurant("Triola" , "italiano");
        Restaurant japanika = new Restaurant("Japanika" , "jainise");

        MenuItem pasta = new MenuItem("Pasta" , 50);
        triola.addMenuItem(pasta);
        MenuItem pizza = new MenuItem("Pizza"  ,70);
        triola.addMenuItem(pizza);
        MenuItem sushi = new MenuItem("Sushi" , 60);
        japanika.addMenuItem(sushi);
        MenuItem nodels = new MenuItem("Nodels"  ,40);
        japanika.addMenuItem(nodels);

        Customer omer = new Customer("Omer" , 1);
        Customer gal = new Customer("Gal" , 2);

        RestaurantStaff lia = new RestaurantStaff(3 , "Lia" , "Meneger");
        Courier dani = new Courier(4 , "Dani" , "toyota");

        ArrayList<Person> people = new ArrayList<Person>();
        people.add(lia);
        people.add(dani);
        people.add(omer);

        Order galOrder = new Order();
        galOrder.setCustomer(gal);
        galOrder.addMenuItem(pizza);
        galOrder.addMenuItem(pasta);
        galOrder.printOrderPage();


    }
}
