public class Motorcycle extends Vehicle{

    private boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar){
        super(brand, year);
        setHasSideCar(hasSidecar);
    }

    public void setHasSideCar(boolean hasSidecar){
        this.hasSidecar = hasSidecar;
    }

    public boolean getHasSideCar(){
        return hasSidecar;
    }

    @Override
    public void startEngine(){
            System.out.println("Motorcycle engine started with a roar!");
    }

    @Override
    public void stopEngine(){
            System.out.println("Motorcycle engine stopped.");
    }

    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Has Sidecar: " + hasSidecar);
    }

}