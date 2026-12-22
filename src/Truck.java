public class Truck extends Vehicle{

    double capacity;  // default access: visible within the same package
    private int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles){
        super(brand, year);
        setCapacity(capacity);
        setNumAxles(numAxles);
    }

    public void setCapacity(double capacity){
            this.capacity = (capacity > 0.0) ? capacity : 0;
    }

    public double getCapacity(){
        return capacity;
    }

    public void setNumAxles(int numAxles){
            this.numAxles = (numAxles > 0) ? numAxles : 4;
    }

    public int getNumAxles(){
        return numAxles;
    }

    @Override
    public void startEngine(){
        System.out.println("Truck diesel engine started!");
    }

    @Override
    public void stopEngine(){
            System.out.println("Truck engine stopped.");
    }

    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Capacity: " + capacity + " tons. Axles: " + numAxles);
    }

}