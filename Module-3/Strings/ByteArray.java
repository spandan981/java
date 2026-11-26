class ByteArray 
  { 
    public static void main(String[] args) 
    { 
         byte b[] = { 97, 98, 99, 100 }; 		// Range of bytes: -128 to 127. These byte values will be converted 					   into corresponding characters. 
        String s = new String(b); 
        System.out.println(s); 
    } 
}
