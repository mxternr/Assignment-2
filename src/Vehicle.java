public abstract class Vehicle {

    protected String brand;
    protected int year;
    private Driver driver;

    public Vehicle(String brand, int year){
        setBrand(brand);
        setYear(year);
    }

    public void setBrand(String brand){
        this.brand = (brand != null) ? brand : "Unknown";
    }

    public String getBrand(){
        return brand;
    }

    public void setYear(int year){
        this.year = (year > 0) ? year : 0;
    }

    public int getYear(){
        return year;
    }

    public void setDriver(Driver driver){
        if(driver != null) {
            this.driver = driver;
        }
    }

    public Driver getDriver(){
        return driver;
    }

    public abstract void startEngine();
    public abstract void stopEngine();

    public void displayInfo(){
        System.out.println("Brand: " + brand + ". Year: " + year + ".");
    }

}
