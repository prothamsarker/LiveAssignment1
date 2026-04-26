class Vehicle {
    // Private data members
    private String brand;
    private String color;

    // Public constructor
    public Vehicle(String b, String c) {
        brand = b;
        color = c;
    }

    // Public method
    public void start() {
        System.out.println("Vehicle Brand: " + brand);
        System.out.println("Vehicle Color: " + color);
        System.out.println("Vehicle is starting...");
    }
}
public class IT23027 {
    public static void main(String[] args) {

        // Loop through arguments in pairs (brand, color)
        for (int i=0; i<args.length; i+=2) {
            
            String brand = args[i];
            String color = args[i+1];

            // Create object
            Vehicle v = new Vehicle(brand,color);

            // Call method
            v.start();
        }
    }
}
