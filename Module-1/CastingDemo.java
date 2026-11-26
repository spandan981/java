class CastingDemo {
    public static void main(String[] args) {
        
        // 1. Widening Casting (Automatic)
        int myInt = 9;
        double myDouble = myInt; // Automatic conversion: int to double

        System.out.println("Int value: " + myInt);       // Prints 9
        System.out.println("Double value: " + myDouble); // Prints 9.0

        // 2. Narrowing Casting (Manual)
        double doublePrice = 9.78;
        int intPrice = (int) doublePrice; // Manual casting: double to int

        System.out.println("Original price: " + doublePrice); // Prints 9.78
        System.out.println("Casted integer: " + intPrice);     // Prints 9 (decimals are chopped off!)
    }
}