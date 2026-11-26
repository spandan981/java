import java.util.*;
class stringsplit
{   
	 public static void main(String[] args)    
	 {        
		String str = "Java,Guides";       
		 String[] result = str.split(",");        
		System.out.println("result = " + Arrays.toString(result));    
	}
}
