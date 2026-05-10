/**
 * Small driver program to compile and run the Flower lab class.
 * Programmer: Haani — 20 February 2024
 */
public class FlowerDemo {
    public static void main(String[] args) {
        Flower f1 = new Flower();
        System.out.println("Default flower: " + f1);

        Flower f2 = new Flower("Rose", "Red", 12.50, 10);
        System.out.println("Parameterized: " + f2);

        f2.setQuantity(15);
        System.out.println("After setQuantity(15): " + f2);
        System.out.println("getName: " + f2.getName() + ", getColor: " + f2.getColor());
    }
}
