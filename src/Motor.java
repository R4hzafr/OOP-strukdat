public class Motor {
    private String brand;
    private String name;
    private String color;
    private int speed;    
    private int mileage;  

    // 1. Constructor Kosong 
    public Motor() {
    } 

    // 2. Constructor dengan Parameter
    public Motor(String brand, String name, String color, int speed, int mileage) {
        this.brand = brand;
        this.name = name;
        this.color = color;
        this.speed = speed;
        this.mileage = mileage;
    }

    // 3. Method Accelerate 
    public void accelerate(int speedIncrease) {
        this.speed += speedIncrease; 
        System.out.println("Ngebut! Kecepatan sekarang: " + this.speed + " km/jam");
    }

    // 4. Method Brake
    public void brake() {
        this.speed = 0;
        System.out.println("Rem pakem! Motor berhenti.");
    }

    // 5. Getter (Agar data bisa diambil di class Main)
    public String getBrand() { return brand; }
    public String getName() { return name; }
    public String getColor() { return color; }
    public int getSpeed() { return speed; }
    public int getMileage() { return mileage; }

    // 6. Method Display (Menampilkan semua data sekaligus)
    public void display() {
        System.out.println("===== INFORMASI MOTOR =====");
        System.out.println("Brand   : " + brand);
        System.out.println("Nama    : " + name);
        System.out.println("Warna   : " + color);
        System.out.println("Speed   : " + speed + " km/jam");
        System.out.println("Mileage : " + mileage + " km");
        System.out.println("===========================");
    }
}