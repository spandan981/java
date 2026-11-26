import java.util.*;
class stringsplit2 
{
  public static void main(String[] args) 
  {
    String vowels = "ant+egg+fish";
    				// splitting the string at "+"
    String[] result = vowels.split("\\+");
    			// converting array to string and printing it
    System.out.println("result = " + Arrays.toString(result));
  }
}
