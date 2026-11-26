import java.io.*;
class fio1
   {
    public static void main(String ar[])throws Exception
	{
	 
		 FileInputStream in =new FileInputStream("hai.txt"); 
		 char c;
	               c=(char)in.read();
		 System.out.println(c);
		}
} 