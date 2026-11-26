class Bike 
{

    // Final method cannot be overridden
    void run() {
        System.out.println("Running");
    }
}

class Honda extends Bike {

    // Trying to override the final method
    void run() {
        System.out.println("Running safely with 100 kmph");
    }

    public static void main(String[] args) {

        Honda honda = new Honda();

        honda.run();
    }
}