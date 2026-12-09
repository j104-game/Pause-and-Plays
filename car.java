public class car {

    String brand;
    int year;

    // Constructor
    public car(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    // Function to describe the car
    public void describeCar() {
        System.out.println("This is a " + year + " " + brand + ".");
    }
}