public class Main {

    public static void main(String[] args) {

        Motor motor1 = new Motor("Yamaha", "NMAX", "white", 70, 1000);

        System.out.println("--- Data Motor 1 ---");
        System.out.println("Brand: " + motor1.getBrand());
        System.out.println("Nama: " + motor1.getName());

        System.out.println("\n--- Pakai Method Display ---");
        motor1.display();
    }
}