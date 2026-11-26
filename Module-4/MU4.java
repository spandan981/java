interface Name
{
    String first_name="John",middle_name="Herbert",Last_name="Henry";
    void displayName();
}
interface Dob
{
    int day=20,month=5,year=1974;
    void displayDob();
}
class Student implements Name,Dob
{
    public void displayName()
    {
        System.out.println("Student Name:"+first_name+" "+middle_name+" "+Last_name);
    }
    public void displayDob()
    {
        System.out.println("Date of birth is: "+day+"/"+month+"/"+year);
    }
}
class Mu4
{
    public static void main(String ar[])
    {
        Student s=new Student();
        s.displayName();
        s.displayDob();
    }
}
