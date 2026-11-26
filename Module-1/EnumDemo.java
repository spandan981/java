// Define the enum outside or inside the class
enum Level {
    LOW,
    MEDIUM,
    HIGH
}

class EnumDemo {
    public static void main(String[] args) {
        // Declare an enum variable and assign a value
        Level myVar = Level.MEDIUM;

        // Using Enum in a Switch statement
        switch (myVar) {
            case LOW:
                System.out.println("Low level selected.");
                break;
            case MEDIUM:
                System.out.println("Medium level selected."); // This will print
                break;
            case HIGH:
                System.out.println("High level selected.");
                break;
        }
    }
}
