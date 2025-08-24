public class RestaurantStaff extends Person{

    private String typeOfStuff;
    public RestaurantStaff(int id, String name , String typeOfStuff) {
        super(id, name);
        this.typeOfStuff = typeOfStuff;
    }

    public String getTypeOfStuff() {
        return typeOfStuff;
    }

    public void setTypeOfStuff(String typeOfStuff) {
        this.typeOfStuff = typeOfStuff;
    }
}
