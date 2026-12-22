public class Driver {

    private String name;
    private String licenseNumber;

    public Driver(String name, String licenseNumber){
        setName(name);
        setLicenseNumber(licenseNumber);
    }

    public void setName(String name){
            this.name = (name != null) ? name : "Unknown";
    }

    public String getName(){
        return name;
    }

    public void setLicenseNumber(String licenseNumber){
            this.licenseNumber = (licenseNumber != null) ? licenseNumber : "Unknown";
    }

    public String getLicenseNumber(){
        return licenseNumber;
    }

    public String displayDriverInfo(){
        return "Name: " + name + ". License Number: " + licenseNumber;
    }

}
