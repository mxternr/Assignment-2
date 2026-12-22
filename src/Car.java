public class Car extends Vehicle{

    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        setDoors(doors);
        setFuelType(fuelType);
    }

    public void setDoors(int doors){
            this.doors = (doors > 0) ? doors : 4;
    }

    public int getDoors(){
        return doors;
    }

    public void setFuelType(String fuelType){
            this.fuelType = (fuelType != null) ? fuelType : "Unknown";
    }

    public String getFuelType(){
        return fuelType;
    }

    @Override
    public void startEngine(){
            System.out.println("Car engine started!");
    }

    @Override
    public void stopEngine(){
            System.out.println("Car engine stopped.");
    }

    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Doors: " + doors + ". Fuel Type: " + fuelType);
    }

}