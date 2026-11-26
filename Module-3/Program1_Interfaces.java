// 1. Basic Interface
interface Switchable {
    void turnOn();
    void turnOff();
}
// 2. Interface extending another interface
interface Adjustable extends Switchable {
    void setSpeed();
}
// 3. Second Interface with Nested Interface
interface Connectable {
    void connect();
    interface Status {
        boolean check();
    }
}
// 4. Implementing Multiple Interfaces
class SmartFan implements Adjustable, Connectable 
{
    public void turnOn() {
        System.out.println("Fan ON");
    }
    public void turnOff() {
        System.out.println("Fan OFF");
    }
    public void setSpeed() {
        System.out.println("Speed adjusted");
    }
    public void connect() {
        System.out.println("Fan connected");
    }
}
// 5. Implementing Nested Interface
class Status implements Connectable.Status 
{
    public boolean check() {
        return true;
    }
}
// 6. Main Class
public class Program1_Interfaces 
{
    public static void main(String[] args) 
{
        SmartFan fan = new SmartFan();
        Switchable s = fan;
        s.turnOn();
        Adjustable a = fan;
        a.setSpeed();
        Connectable c = fan;
        c.connect();
        Connectable.Status st = new Status();
        System.out.println("Connected: " + st.check());
        s.turnOff();
    }
}


