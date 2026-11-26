public class Program15_InnerClasses 
{
    public static void main(String[] args) {

        Engine e = new Engine("V6");

        // 1. Member Inner Class
        Engine.Cylinder c = e.new Cylinder();
        c.show();

        // 2. Static Nested Class
        Engine.Specs s = new Engine.Specs();
        s.show();

        // 3. Local Inner Class
        e.diagnose();

        // 4. Anonymous Inner Class
        Greetable g1 = new Greetable() {
            public void greet() {
                System.out.println("Hello from Anonymous Class");
            }
        };
        g1.greet();

        // 5. Lambda Expression
        Greetable g2 = () ->
                System.out.println("Hello from Lambda");

        g2.greet();
    }
}
// Functional Interface
interface Greetable {
    void greet();
}


// Outer Class
class Engine {

    String type;

    Engine(String type) {
        this.type = type;
    }

    // Member Inner Class
    class Cylinder {
        void show() {
            System.out.println("Member Inner Class: " + type + " Engine");
        }
    }

    // Static Nested Class
    static class Specs {
        void show() {
            System.out.println("Static Nested Class: Engine Specifications");
        }
    }

    // Local Inner Class
    void diagnose() {

        class Diagnostic {
            void show() {
                System.out.println("Local Inner Class: Engine Diagnostics");
            }
        }

        Diagnostic d = new Diagnostic();
        d.show();
    }
}
