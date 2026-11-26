import java.io.*;
import java.util.*;
class ArrayList1
{
  public static void main(String[] args) 
  {
     ArrayList<String> cars = new ArrayList<String>();
      cars.add("Volvo");
      cars.add("BMW");
      cars.add("Ford");
      cars.add("Mazda");
      System.out.println("CARS are" +cars); 
      System.out.println(cars.size());
      System.out.println(cars.get(1));
      System.out.println(cars.remove(2));
       System.out.println("After removal" +cars); 
       System.out.println(cars.set(2,"Renault"));
       System.out.println("After set" +cars);
       cars.clear();
       System.out.println("After clear" +cars);          
   }
}
