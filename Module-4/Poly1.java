class Vehicle {

    // Common method
    void start() {
        System.out.println("Vehicle starts");
    }

    // Parent-specific method
    void vehicleInfo() {
        System.out.println("This is a vehicle");
    }
}

class ElectricCar extends Vehicle {

    // Overriding start()
    void start() {
        System.out.println("Electric car starts silently");
    }

    // Child-specific method
    void chargeBattery() {
        System.out.println("Electric car battery is charging");
    }
}

class PetrolCar extends Vehicle {

    // Overriding start()
    void start() {
        System.out.println("Petrol car starts with engine sound");
    }

    // Child-specific method
    void fillPetrol() {
        System.out.println("Petrol is being filled");
    }
}

public class Poly1 {

    public static void main(String[] args) {

        // Parent reference pointing to ElectricCar object
        Vehicle v1 = new ElectricCar();

        // Parent reference pointing to PetrolCar object
        Vehicle v2 = new PetrolCar();

        // Runtime polymorphism
        v1.start();
        v2.start();

        // Parent method
        v1.vehicleInfo();
        v2.vehicleInfo();

        // Child-specific methods cannot be called directly
         v1.chargeBattery();  // Error
         v2.fillPetrol();     // Error
    }
}

