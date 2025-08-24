public class Courier extends Person{
    private String typeOfCar;

    public Courier(int id, String name,String typeOfCar) {
        super(id, name);
        this.typeOfCar = typeOfCar;
    }

    public String getTypeOfCar() {
        return typeOfCar;
    }

    public void setTypeOfCar(String typeOfCar) {
        this.typeOfCar = typeOfCar;
    }
}
