public class Pgm15InnerClasses 
{
    public static void main(String[] args) 
    {
        Engine e = new Engine();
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
interface Greetable {
    void greet();
}
class Engine 
{
    // Member Inner Class
    class Cylinder {
        void show() {
            System.out.println("Member Inner Class");
        }
    }
    // Static Nested Class
    static class Specs {
        void show() {
            System.out.println("Static Nested Class");
        }
    }
    // Local Inner Class
    void diagnose() {
        class Diagnostic {
            void show() {
                System.out.println("Local Inner Class");
            }
        }
        Diagnostic d = new Diagnostic();
        d.show();
    }
}