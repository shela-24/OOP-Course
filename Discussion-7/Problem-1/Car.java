class Car {

    // Attributes
    String owner;
    String brandName;
    String serialNumber;
    double fuel;

    // Constructor
    Car(String owner, String brandName,
        String serialNumber, double fuel) {

        this.owner = owner;
        this.brandName = brandName;
        this.serialNumber = serialNumber;
        this.fuel = fuel;
    }

    // Method to start the car
    void start() {
        System.out.println(brandName + " car is starting.");
    }

    // Method to stop the car
    void stop() {
        System.out.println(brandName + " car is stopping.");
    }

    // Method to check fuel
    void checkFuel() {
        System.out.println("Available fuel: " + fuel + " liters");
    }

    // Display car information
    void displayInfo() {
        System.out.println("Owner: " + owner);
        System.out.println("Brand: " + brandName);
        System.out.println("Serial Number: " + serialNumber);
    }

    public static void main(String[] args) {

        Car c1 = new Car("Rahim", "Toyota",
                "T12345", 40.5);

        c1.displayInfo();
        c1.start();
        c1.checkFuel();
        c1.stop();
    }
}