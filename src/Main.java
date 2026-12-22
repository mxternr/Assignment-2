public class Main{

    public static void main(String[] args){

        Car car1 = new Car("Mercedes-AMG", 2021, 4, "Petrol");
        Car car2 = new Car("Toyota Camry", 2018, 4, "Gas");
        Motorcycle motorcycle = new Motorcycle("Harley-Davidson", 2023, false);
        Truck truck = new Truck("Hyundai Porter", 2022, 1.2, 2);

        Driver driver1 = new Driver("Aibek Kasymov", "KZ-102938");
        Driver driver2 = new Driver("Yerzhan Zhaksylykov", "KZ-485769");
        Driver driver3 = new Driver("Gulnur Zheksenova", "KZ-371982");

        car1.setDriver(driver3);
        motorcycle.setDriver(driver1);
        truck.setDriver(driver2);
        car2.setDriver(driver1);   // driver1 is shared by two vehicles (aggregation)

        Vehicle[] vehicles = {car1, motorcycle, truck, car2};

        for(Vehicle v : vehicles){
            if(v != null){
                System.out.println("--------------------------------");
                v.startEngine();
                v.displayInfo();
                v.stopEngine();

                if(v.getDriver() != null){
                    System.out.println(v.getDriver().displayDriverInfo());
                }
                else{
                    System.out.println("Driver: Not assigned");
                }
            }
        }
        System.out.println("--------------------------------");
    }
}