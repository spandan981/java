class stringmodify
{    
	public static void main(String args[])   
	 {    
		String str = "Java";   
		 String result = str.concat("Guides");    
		System.out.println(result);    
		String result1 = str.replace('a', 'o');    
		System.out.println(result1);    
		String result2 = result.substring(4);    
		System.out.println(result2);    
		String result3 = result.substring(4,6);    
		System.out.println(result3);    
		String lower = str.toLowerCase();   
		 System.out.println(lower);    
		String upper = str.toUpperCase();  
	                 System.out.println(upper);    
		String result7 = result.replaceAll("a", "o");    
		System.out.println(result7);       
	 }
}
