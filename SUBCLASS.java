// Subclass
class Car extends Vehicle {
    String fuelType;

    // Constructor
    public Car(String brand, String model, int year, String fuelType) {
        super(brand, model, year);  // Call parent constructor
        this.fuelType = fuelType;
    }

    // Override displayDetails method
    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Fuel Type: " + fuelType);
    }
}