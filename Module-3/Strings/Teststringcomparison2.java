class Teststringcomparison2
{  
 public static void main(String args[])
 {  
   String s1="Sachin";  
   String s2="SACHIN"; 
   String s3="ant";
   String s4="ant";
   System.out.println(s3.equals(s4));                			//true
   System.out.println(s1.equals(s2));               			//false  
   System.out.println(s1.equalsIgnoreCase(s2));   		//true  
 }  
} 
