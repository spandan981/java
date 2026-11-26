// Write a Java program to design a multilevel Employee hierarchy 
// (Employee → Manager → SeniorManager) that demonstrates member access control under inheritance, 
// constructor execution order, the super and final keywords, method overriding, 
// abstract classes, and the use of a superclass reference to hold a subclass object.
abstract class Employee
{
    protected String name;
    private double salary;
    Employee(String name, double salary)
    {
        this.name = name;
        this.salary = salary;
        System.out.println("Employee constructor executed");
    }
    public double getSalary()
    {
        return salary;
    }
    abstract void displayRole();
    final void companyPolicy()
    {
        System.out.println("All employees must follow company policy.");
    }
}
class Manager extends Employee
{
    protected String department;

    Manager(String name, double salary, String department)
    {
        super(name, salary);
        this.department = department;
        System.out.println("Manager constructor executed");
    }
    @Override
    void displayRole()
    {
        System.out.println(name + " is a Manager of " + department);
    }
}
class SeniorManager extends Manager
{
    private int teamSize;
    SeniorManager(String name, double salary,String department, int teamSize)
    {
        super(name, salary, department);
        this.teamSize = teamSize;
        System.out.println("SeniorManager constructor executed");
    }

    @Override
    void displayRole()
    {
        System.out.println(name + " is a Senior Manager of "+ department);
        System.out.println("Team Size: " + teamSize);
        System.out.println("Salary: " + getSalary());
    }
}
public class EmployeeDemo
{
    public static void main(String[] args)
    {
        Employee e = new SeniorManager("Anil", 85000, "Software Development", 20);
        System.out.println("\nEmployee Details:");
        e.displayRole();
        e.companyPolicy();
    }
}

